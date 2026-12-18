const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_rguhs_01";
const BOB_UID = "bob_rguhs_02";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any user collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("topicProgress").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      dailyTargetMinutes: 60,
      dailyTopicsGoal: 3,
      currentStreak: 1,
      longestStreak: 1,
      lastStudyDate: "2026-12-18",
      todayMinutesStudied: 0,
      todayTopicsCompleted: 0,
      lastSubjectCode: "BP501T",
      lastUnitNumber: 1,
      lastTopicId: "bp501t_u1_t1",
      createdAt: now,
      updatedAt: now,
    })
  );
});

test("Owner can create and partially update UserStudyProfile; shadow/tampered fields rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Aarav Sharma",
      dailyTargetMinutes: 90,
      dailyTopicsGoal: 4,
      currentStreak: 3,
      longestStreak: 5,
      lastStudyDate: "2026-12-18",
      todayMinutesStudied: 30,
      todayTopicsCompleted: 1,
      lastSubjectCode: "BP501T",
      lastUnitNumber: 1,
      lastTopicId: "bp501t_u1_t1",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update of mutable fields
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyTargetMinutes: 120,
      todayMinutesStudied: 45,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject shadow field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Owner can manage topicProgress, testAttempts, and reminders; invalid payloads fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 2000);

  // Topic progress create & partial update
  const topicRef = aliceDb.collection("users").doc(ALICE_UID).collection("topicProgress").doc("bp501t_u1_t1");
  await assertSucceeds(
    topicRef.set({
      userId: ALICE_UID,
      topicId: "bp501t_u1_t1",
      subjectCode: "BP501T",
      unitNumber: 1,
      completed: true,
      bookmarked: false,
      revisedCount: 1,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    topicRef.update({
      bookmarked: true,
      revisedCount: 2,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject writing @DocumentId "id" key
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("topicProgress").doc("bp501t_u1_t2").set({
      id: "bp501t_u1_t2",
      userId: ALICE_UID,
      topicId: "bp501t_u1_t2",
      subjectCode: "BP501T",
      unitNumber: 1,
      completed: false,
      bookmarked: false,
      revisedCount: 0,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Test attempt create succeeds; update fails (immutable)
  const attemptRef = aliceDb.collection("users").doc(ALICE_UID).collection("testAttempts").doc("attempt_1");
  await assertSucceeds(
    attemptRef.set({
      userId: ALICE_UID,
      testTitle: "BP501T Unit 1 Quiz",
      testType: "UNIT_TEST",
      subjectCode: "BP501T",
      unitNumber: 1,
      score: 4,
      totalQuestions: 5,
      timeSpentSeconds: 185,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(attemptRef.update({ score: 5 }));

  // Score > totalQuestions fails
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("testAttempts").doc("attempt_2").set({
      userId: ALICE_UID,
      testTitle: "Cheated Score",
      testType: "MOCK_TEST",
      subjectCode: "BP503T",
      unitNumber: 0,
      score: 12,
      totalQuestions: 10,
      timeSpentSeconds: 60,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Reminder create & toggle
  const remRef = aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1");
  await assertSucceeds(
    remRef.set({
      userId: ALICE_UID,
      title: "Revise H1 Antihistamines SAR",
      subjectCode: "BP501T",
      scheduleTime: "08:00 PM",
      frequency: "DAILY",
      enabled: true,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(remRef.update({ enabled: false, updatedAt: new Date(Date.now() - 500) }));
});

test("Cross-user isolation: Bob cannot read, list, or write Alice's data", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_alice").set({
      userId: ALICE_UID,
      title: "Pharmacology Bioassay Revision",
      subjectCode: "BP503T",
      scheduleTime: "07:00 AM",
      frequency: "DAILY",
      enabled: true,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("reminders").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("topicProgress").get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_alice").update({
      enabled: false,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});
