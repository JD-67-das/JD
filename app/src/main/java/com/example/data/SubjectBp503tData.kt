package com.example.data

import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.ShortNote
import com.example.model.StudyTopic
import com.example.model.StudyUnit
import com.example.model.Subject
import com.example.model.TopicPriority
import com.example.model.TopicSection

object SubjectBp503tData {
    val subject = Subject(
        code = "BP503T",
        title = "Pharmacology II",
        shortTitle = "Pharmacology II",
        subtitle = "CVS, Blood, Diuretics, Autacoids, Endocrine System & Bioassays",
        accentColorHex = 0xFFEC4899,
        units = listOf(unit1(), unit2(), unit3(), unit4(), unit5())
    )

    private fun unit1() = StudyUnit(
        subjectCode = "BP503T",
        unitNumber = 1,
        title = "Pharmacology of Cardiovascular System I",
        hoursAllotted = 10,
        syllabusSummary = "Hemodynamics & electrophysiology of heart, Congestive Heart Failure (Digoxin), Anti-hypertensives, Anti-anginal, Anti-arrhythmic & Anti-hyperlipidemic drugs.",
        topics = listOf(
            StudyTopic(
                id = "bp503t_u1_t1",
                subjectCode = "BP503T",
                unitNumber = 1,
                title = "Drugs Used in Congestive Heart Failure (CHF): Digoxin & Vasodilators",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • CHF Pharmacology",
                sections = listOf(
                    TopicSection("Cardiac Glycosides (Digoxin)", listOf(
                        "MOA: Inhibits membrane Na+/K+-ATPase -> increases intracellular Na+ -> reduces Na+/Ca2+ exchanger efflux -> increases sarcoplasmic reticulum Ca2+ -> positive inotropy.",
                        "Electrophysiology: Vagomimetic action slows AV node conduction (negative dromotropic, useful in atrial fibrillation).",
                        "Toxicity: Narrow therapeutic index; nausea, xanthopsia (yellow vision), bigeminy/ventricular arrhythmias. Hypokalemia precipitates toxicity. Antidote: Digibind (Fab) + KCl."
                    )),
                    TopicSection("Other CHF Classes", listOf(
                        "ACEIs / ARBs (reduce afterload & cardiac remodeling), Beta blockers (Carvedilol, Metoprolol — improve survival), Loop diuretics (Furosemide), Spironolactone, PDE-3 inhibitors (Milrinone)."
                    ))
                ),
                examTip = "Draw the Na+/K+-ATPase -> NCX -> Ca2+ cascade diagram in CHF 10M answers!"
            ),
            StudyTopic(
                id = "bp503t_u1_t2",
                subjectCode = "BP503T",
                unitNumber = 1,
                title = "Pharmacology of Anti-hypertensive & Anti-anginal Drugs",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Hypertension & Angina",
                sections = listOf(
                    TopicSection("Anti-hypertensive Pharmacology", listOf(
                        "RAAS inhibitors: ACEIs (Enalapril — bradykinin cough, hyperkalemia, teratogenic), ARBs (Losartan), Aliskiren.",
                        "CCBs (Amlodipine), Thiazide diuretics (Chlorthalidone), Beta blockers (Atenolol), Alpha-1 blockers (Prazosin — first-dose hypotension), Central alpha-2 (Methyldopa in pregnancy)."
                    )),
                    TopicSection("Anti-anginal Synergy", listOf(
                        "Nitrates (reduce preload via venodilation) + Beta blockers (reduce HR & contractility, block reflex tachycardia) = synergistic combination in classical angina."
                    ))
                ),
                examTip = "Explain the Nitrates + Beta blocker synergy clearly—it is a classic 5M RGUHS question."
            ),
            StudyTopic(
                id = "bp503t_u1_t3",
                subjectCode = "BP503T",
                unitNumber = 1,
                title = "Anti-arrhythmic & Anti-hyperlipidemic Pharmacology",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit I • Arrhythmias & Dyslipidemia",
                sections = listOf(
                    TopicSection("Action Potential & Anti-arrhythmics", listOf(
                        "Phase 0 (Na+ influx), Phase 1 (K+ efflux), Phase 2 (Ca2+ plateau), Phase 3 (K+ repolarization), Phase 4 (resting).",
                        "Class Ia (Quinidine — cinchonism, torsades), Ib (Lidocaine — post-MI VT), II (Propranolol), III (Amiodarone — thyroid/pulmonary toxicity), IV (Verapamil), Adenosine (PSVT)."
                    )),
                    TopicSection("Lipid-Lowering Drugs", listOf(
                        "Statins (Atorvastatin — upregulate hepatic LDL receptors), Ezetimibe (NPC1L1 blocker), Fibrates (Gemfibrozil), Bile acid resins."
                    ))
                ),
                examTip = "Highlight Amiodarone's unique adverse effects (pulmonary fibrosis, corneal microdeposits, hypo/hyperthyroidism)."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp503t_u1_10m1", "BP503T", 1, 10, "Classify Anti-hypertensive drugs. Discuss the mechanism of action, pharmacological actions, adverse effects, and therapeutic uses of ACE inhibitors and Calcium Channel Blockers.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Complete 6-class hypertension chart, RAAS inhibition + bradykinin, DHP vs non-DHP CCBs."
            )),
            ExamQuestion("bp503t_u1_10m2", "BP503T", 1, 10, "Classify drugs used in Congestive Heart Failure. Explain the mechanism of action, cardiac actions, drug interactions, and toxicity management of Digoxin.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Na+/K+-ATPase inhibition, positive inotropy, negative chronotropy/dromotropy, hypokalemia interaction, Digibind."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp503t_u1_5m1", "BP503T", 1, 5, "Explain the rational basis of combining Organic Nitrates with Beta-blockers in classical angina.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "Beta blockers prevent nitrate-induced reflex tachycardia; nitrates prevent beta-blocker-induced LV end-diastolic volume rise."
            )),
            ExamQuestion("bp503t_u1_5m2", "BP503T", 1, 5, "Discuss pharmacology and adverse effects of HMG-CoA Reductase Inhibitors (Statins).", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "LDL-receptor upregulation, pleiotropic plaque stabilization, myopathy/rhabdomyolysis risk."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp503t_u1_2m1", "BP503T", 1, 2, "Why does Hypokalemia precipitate Digoxin toxicity?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "K+ and Digoxin compete for the same extracellular binding site on Na+/K+-ATPase; low K+ increases Digoxin binding."
            )),
            ExamQuestion("bp503t_u1_2m2", "BP503T", 1, 2, "Name the drug of choice for Paroxysmal Supraventricular Tachycardia (PSVT).", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Intravenous Adenosine (rapid bolus, t1/2 < 10 seconds)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp503t_u1_sn1", "Adverse Effects of ACE Inhibitors", TopicPriority.VERY_IMPORTANT, "RGUHS 2022", listOf(
                "CAPTOPRIL mnemonic: Cough (bradykinin), Angioedema, Proteinuria, Taste loss, Orthostatic hypotension, Pregnancy teratogenicity, Renal artery stenosis contraindication, Increased K+."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp503t_u1_q1", "BP503T", 1, "Which anti-hypertensive drug is safest during pregnancy?", listOf("Enalapril", "Losartan", "Alpha-Methyldopa", "Aliskiren"), 2, "Methyldopa (and labetalol/nifedipine) is safe in pregnancy; ACEIs/ARBs are teratogenic."),
            McqQuestion("bp503t_u1_q2", "BP503T", 1, "Digoxin increases myocardial contractility primarily by inhibiting:", listOf("Adenylate cyclase", "Na+/K+-ATPase", "PDE-3", "L-type Ca2+ channel"), 1, "Na+/K+-ATPase inhibition raises intracellular Na+ and reduces Ca2+ extrusion via NCX."),
            McqQuestion("bp503t_u1_q3", "BP503T", 1, "Which adverse effect is characteristic of Quinidine?", listOf("Blue-gray skin", "Cinchonism", "Gingival hyperplasia", "Dry cough"), 1, "Quinidine causes cinchonism (tinnitus, headache, blurred vision) and torsades de pointes.")
        ),
        quickRevisionNotes = listOf(
            "Digoxin = Na+/K+-ATPase inhibitor; hypokalemia worsens toxicity; Antidote = Digibind.",
            "Nitrates + Beta blockers = Ideal angina combo (mutual cancellation of reflex flaws).",
            "ACEIs = bradykinin cough + hyperkalemia + teratogenic -> switch to ARB (Losartan)."
        )
    )

    private fun unit2() = StudyUnit(
        subjectCode = "BP503T",
        unitNumber = 2,
        title = "Pharmacology of CVS II & Blood",
        hoursAllotted = 10,
        syllabusSummary = "Drugs used in shock, Hematinics (Iron, B12, Folic acid), Coagulants, Anticoagulants (Heparin, LMWH, Warfarin, DOACs), Fibrinolytics, Antiplatelets & Plasma volume expanders.",
        topics = listOf(
            StudyTopic(
                id = "bp503t_u2_t1",
                subjectCode = "BP503T",
                unitNumber = 2,
                title = "Anticoagulants, Fibrinolytics & Antiplatelet Drugs",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Blood Pharmacology",
                sections = listOf(
                    TopicSection("Heparin vs LMWH vs Warfarin", listOf(
                        "UFH (Heparin): Activates Antithrombin III -> inhibits both Factor IIa (thrombin) and Xa; monitored by aPTT; antidote Protamine.",
                        "LMWH (Enoxaparin): Selectively inhibits Factor Xa; predictable SC kinetics, no routine aPTT monitoring.",
                        "Warfarin: Blocks Vit K epoxide reductase (VKOR); inhibits gamma-carboxylation of II, VII, IX, X; monitored by INR (2–3); slow onset (48–72h).",
                        "DOACs: Dabigatran (direct thrombin inhibitor), Rivaroxaban/Apixaban (Factor Xa inhibitors)."
                    )),
                    TopicSection("Fibrinolytics & Antiplatelets", listOf(
                        "Fibrinolytics: Streptokinase, Alteplase (t-PA), Tenecteplase (convert plasminogen -> plasmin; antidote Epsilon-aminocaproic acid / Tranexamic acid).",
                        "Antiplatelets: Low-dose Aspirin (irreversible COX-1/TXA2 block), Clopidogrel/Prasugrel (P2Y12), Abciximab (GP IIb/IIIa)."
                    ))
                ),
                examTip = "Include a crisp comparison table between Heparin and Warfarin—almost always asked for 5M or 10M!"
            ),
            StudyTopic(
                id = "bp503t_u2_t2",
                subjectCode = "BP503T",
                unitNumber = 2,
                title = "Hematinics (Iron, Vitamin B12, Folic Acid) & Drugs in Shock",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit II • Anemia & Shock",
                sections = listOf(
                    TopicSection("Hematinics", listOf(
                        "Oral iron (Ferrous sulfate/fumarate; absorbed in duodenum in Fe2+ state; Vit C enhances absorption); Parenteral iron (Iron sucrose, Iron dextran).",
                        "Megaloblastic anemia: Vitamin B12 + Folic acid (never give folic acid alone in B12 deficiency — masks anemia while neurological degeneration progresses)."
                    )),
                    TopicSection("Drugs in Shock & Plasma Expanders", listOf(
                        "Dopamine (dose-dependent D1/beta-1/alpha-1), Norepinephrine (septic shock), Epinephrine (anaphylactic shock).",
                        "Plasma volume expanders: Human albumin, Dextran 40/70, Hetastarch, Polygeline."
                    ))
                ),
                examTip = "Remember Epinephrine (IM) is first-line in anaphylactic shock, and Norepinephrine in septic shock."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp503t_u2_10m1", "BP503T", 2, 10, "Classify Anticoagulants. Compare and contrast Heparin and Warfarin in detail and write a note on Fibrinolytic and Antiplatelet agents.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Table comparing Heparin vs Warfarin (route, onset, MOA, monitoring aPTT vs INR, pregnancy safety, antidote).",
                "Note on Alteplase/Streptokinase and Aspirin/Clopidogrel."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp503t_u2_5m1", "BP503T", 2, 5, "Discuss the pharmacology of Antiplatelet drugs and Thrombolytics.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "COX-1 (Aspirin), P2Y12 (Clopidogrel), GP IIb/IIIa (Abciximab) + Plasminogen activators."
            )),
            ExamQuestion("bp503t_u2_5m2", "BP503T", 2, 5, "Write a note on Hematinics and Plasma Volume Expanders.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022", listOf(
                "Iron absorption/toxicity (Deferoxamine antidote), B12/Folate trap, Dextran/Albumin."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp503t_u2_2m1", "BP503T", 2, 2, "Why is Low Molecular Weight Heparin (Enoxaparin) preferred over Unfractionated Heparin?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Better SC bioavailability, longer half-life, selective Xa inhibition, lower HIT risk, and no routine aPTT monitoring."
            )),
            ExamQuestion("bp503t_u2_2m2", "BP503T", 2, 2, "Name the antidote for Iron poisoning and Fibrinolytic bleeding.", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Iron -> Deferoxamine; Fibrinolytics -> Tranexamic acid / Epsilon-aminocaproic acid."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp503t_u2_sn1", "Heparin vs Warfarin Quick Contrast", TopicPriority.VERY_IMPORTANT, "RGUHS 2023", listOf(
                "Heparin: In vitro & in vivo, immediate, safe in pregnancy, aPTT, Protamine.",
                "Warfarin: In vivo only, slow (48–72h), teratogenic, INR, Vitamin K1."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp503t_u2_q1", "BP503T", 2, "Which anticoagulant is safe for use during pregnancy because it does not cross the placenta?", listOf("Warfarin", "Dicumarol", "Heparin", "Acenocoumarol"), 2, "Heparin is a large negatively charged polymer and does not cross the placental barrier."),
            McqQuestion("bp503t_u2_q2", "BP503T", 2, "Clopidogrel inhibits platelet aggregation by irreversibly blocking:", listOf("COX-1", "P2Y12 ADP receptor", "GP IIb/IIIa", "Thrombin PAR-1"), 1, "Clopidogrel is a prodrug whose active metabolite irreversibly blocks P2Y12 ADP receptors."),
            McqQuestion("bp503t_u2_q3", "BP503T", 2, "Vitamin C improves oral iron absorption by:", listOf("Chelation", "Reducing Fe3+ to soluble Fe2+", "Alkalinizing the stomach", "Blocking hepcidin"), 1, "Ascorbic acid keeps iron in the ferrous (Fe2+) state which is transported by DMT1.")
        ),
        quickRevisionNotes = listOf(
            "Heparin (aPTT, Antithrombin III, pregnancy safe, Protamine) vs Warfarin (INR, VKOR, teratogenic, Vit K1).",
            "Antiplatelets: Aspirin (TXA2) | Clopidogrel (P2Y12) | Abciximab (GP IIb/IIIa).",
            "Fibrinolytic antidote = Tranexamic acid / EACA; Iron antidote = Deferoxamine."
        )
    )

    private fun unit3() = StudyUnit(
        subjectCode = "BP503T",
        unitNumber = 3,
        title = "Urinary System & Autacoids I",
        hoursAllotted = 10,
        syllabusSummary = "Diuretics & Antidiuretics; Histamine, 5-HT (Serotonin) and their antagonists; Prostaglandins, Leukotrienes, Thromboxanes & PAF.",
        topics = listOf(
            StudyTopic(
                id = "bp503t_u3_t1",
                subjectCode = "BP503T",
                unitNumber = 3,
                title = "Diuretics & Antidiuretics (Loop, Thiazides, K+-Sparing, ADH/Vasopressin)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • Renal Pharmacology",
                sections = listOf(
                    TopicSection("Site-Wise Diuretic Pharmacology", listOf(
                        "PCT: Acetazolamide (CA inhibitor — metabolic acidosis). Loop of Henle: Furosemide (blocks NKCC2 — hypokalemia, ototoxicity, hyperuricemia, hypocalcemia).",
                        "DCT: Hydrochlorothiazide (blocks NCC — hypokalemia, hypercalcemia, hyperglycemia, hyperuricemia).",
                        "Collecting duct: Spironolactone, Amiloride (hyperkalemia). Osmotic: Mannitol (cerebral edema, acute glaucoma)."
                    )),
                    TopicSection("Antidiuretics", listOf(
                        "Vasopressin (ADH), Desmopressin (selective V2 agonist for central diabetes insipidus, nocturnal enuresis, vWD), Tolvaptan (V2 antagonist)."
                    ))
                ),
                examTip = "Draw a nephron diagram marking exact site of action for all 5 diuretic classes!"
            ),
            StudyTopic(
                id = "bp503t_u3_t2",
                subjectCode = "BP503T",
                unitNumber = 3,
                title = "Autacoids I: Histamine, 5-HT (Serotonin) & Eicosanoids (PGs, LTs, PAF)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit III • Autacoids",
                sections = listOf(
                    TopicSection("Histamine & 5-HT", listOf(
                        "Triple response of Lewis (Red spot, Flare, Wheal). H1 blockers (Cetirizine, Diphenhydramine); H2 blockers (Ranitidine).",
                        "5-HT receptors: 5-HT1B/1D agonist (Sumatriptan for acute migraine), 5-HT3 antagonist (Ondansetron for chemotherapy emesis), 5-HT2 antagonist (Cyproheptadine)."
                    )),
                    TopicSection("Prostaglandins & Leukotrienes", listOf(
                        "Arachidonic acid -> COX (PGs: Misoprostol peptic ulcer, Dinoprostone labor, Latanoprost glaucoma, Alprostadil PDA).",
                        "Arachidonic acid -> 5-LOX (Leukotrienes: Zileuton blocks 5-LOX; Montelukast blocks CysLT1 receptor in asthma)."
                    ))
                ),
                examTip = "Memorize clinical PG analogues (Misoprostol, Latanoprost, Carboprost) and 5-HT drugs (Sumatriptan, Ondansetron)."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp503t_u3_10m1", "BP503T", 3, 10, "Classify Diuretics according to site and mechanism of action. Discuss the pharmacology, adverse effects, and therapeutic uses of Loop Diuretics and Thiazides.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Nephron diagram, NKCC2 vs NCC blockade, Ca2+ handling difference, electrolyte imbalances, and uses."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp503t_u3_5m1", "BP503T", 3, 5, "Discuss the therapeutic applications of Prostaglandins and Leukotriene antagonists.", TopicPriority.IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "PG analogues (Misoprostol, Latanoprost, Dinoprostone, Alprostadil) and Montelukast/Zileuton."
            )),
            ExamQuestion("bp503t_u3_5m2", "BP503T", 3, 5, "Write a note on 5-HT (Serotonin) agonists and antagonists with clinical uses.", TopicPriority.IMPORTANT, "RGUHS 2020, 2024", listOf(
                "Sumatriptan (migraine), Ondansetron (emesis), Buspirone (anxiety), Cyproheptadine."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp503t_u3_2m1", "BP503T", 3, 2, "What is the Triple Response of Lewis?", TopicPriority.IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Intradermal histamine causes: (1) Red spot (capillary dilation), (2) Flare (axon reflex arteriolar dilation), (3) Wheal (edema)."
            )),
            ExamQuestion("bp503t_u3_2m2", "BP503T", 3, 2, "Mention two clinical uses of Desmopressin.", TopicPriority.MODERATE, "RGUHS 2022", listOf(
                "Central diabetes insipidus and primary nocturnal enuresis (also mild Hemophilia A / vWD)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp503t_u3_sn1", "Calcium Handling: Loop vs Thiazide Diuretics", TopicPriority.VERY_IMPORTANT, "RGUHS 2023", listOf(
                "Loop diuretics abolish lumen-positive potential -> increase Ca2+ excretion (used in hypercalcemia).",
                "Thiazides promote Ca2+ reabsorption in DCT -> decrease urine Ca2+ (used in idiopathic hypercalciuria/renal stones)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp503t_u3_q1", "BP503T", 3, "Which prostaglandin analogue is used to lower intraocular pressure in open-angle glaucoma?", listOf("Misoprostol", "Latanoprost", "Alprostadil", "Dinoprostone"), 1, "Latanoprost (PGF2alpha analogue) increases uveoscleral outflow."),
            McqQuestion("bp503t_u3_q2", "BP503T", 3, "Sumatriptan relieves acute migraine by acting as an agonist at:", listOf("5-HT1B/1D receptors", "5-HT3 receptors", "H1 receptors", "CysLT1 receptors"), 0, "Sumatriptan causes cranial vasoconstriction via 5-HT1B/1D agonism."),
            McqQuestion("bp503t_u3_q3", "BP503T", 3, "Which diuretic is contraindicated in patients with severe hyperkalemia?", listOf("Furosemide", "Hydrochlorothiazide", "Spironolactone", "Acetazolamide"), 2, "Spironolactone spares potassium and can worsen hyperkalemia.")
        ),
        quickRevisionNotes = listOf(
            "Loop = hypercalciuria + ototoxicity | Thiazide = hypocalciuria + hyperglycemia/uricemia.",
            "PGs: Misoprostol (ulcer) | Latanoprost (glaucoma) | Dinoprostone (labor) | Alprostadil (PDA).",
            "5-HT: Sumatriptan (migraine, 5-HT1D) | Ondansetron (emesis, 5-HT3) | Montelukast (CysLT1)."
        )
    )

    private fun unit4() = StudyUnit(
        subjectCode = "BP503T",
        unitNumber = 4,
        title = "Autacoids II & Endocrine Pharmacology I",
        hoursAllotted = 10,
        syllabusSummary = "NSAIDs, Anti-rheumatoid (DMARDs) & Anti-gout drugs; Anterior pituitary hormones, Thyroid/Antithyroid drugs, Insulin & Oral Hypoglycemic agents.",
        topics = listOf(
            StudyTopic(
                id = "bp503t_u4_t1",
                subjectCode = "BP503T",
                unitNumber = 4,
                title = "NSAIDs, Anti-gout Drugs & DMARDs",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Inflammation & Gout",
                sections = listOf(
                    TopicSection("NSAIDs & Selective COX-2 Inhibitors", listOf(
                        "Non-selective COX inhibitors: Aspirin (irreversible acetylator), Ibuprofen, Diclofenac, Indomethacin, Piroxicam.",
                        "Preferential/Selective COX-2: Nimesulide, Meloxicam, Celecoxib, Etoricoxib (gastric sparing, but higher CV thrombosis risk due to PGI2 suppression).",
                        "Paracetamol (Acetaminophen): Central COX-3/peroxidase inhibition, lacks anti-inflammatory action; hepatotoxicity via NAPQI -> Antidote N-acetylcysteine."
                    )),
                    TopicSection("Anti-gout & DMARDs", listOf(
                        "Acute gout: Colchicine (inhibits microtubule polymerization/neutrophil migration), NSAIDs.",
                        "Chronic gout: Allopurinol & Febuxostat (xanthine oxidase inhibitors), Probenecid (uricosuric).",
                        "DMARDs: Methotrexate (1st line), Sulfasalazine, Hydroxychloroquine, TNF-alpha blockers (Etanercept, Infliximab)."
                    ))
                ),
                examTip = "Cover both acute gout (Colchicine) and chronic gout (Allopurinol/Probenecid) mechanisms."
            ),
            StudyTopic(
                id = "bp503t_u4_t2",
                subjectCode = "BP503T",
                unitNumber = 4,
                title = "Insulin & Oral Hypoglycemic Drugs (Pharmacology)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Diabetes Mellitus",
                sections = listOf(
                    TopicSection("Insulin Preparations & Actions", listOf(
                        "Rapid-acting (Lispro, Aspart — 15 min onset), Short (Regular — IV in DKA), Intermediate (NPH), Long peakless (Glargine, Detemir).",
                        "MOA: Tyrosine kinase receptor -> IRS phosphorylation -> PI3K/Akt -> GLUT4 translocation."
                    )),
                    TopicSection("Oral Antidiabetics", listOf(
                        "Insulin secretagogues: Sulfonylureas (Glimepiride), Meglitinides (Repaglinide).",
                        "Sensitizers: Metformin (AMPK, 1st line T2DM, rare lactic acidosis), Pioglitazone (PPAR-gamma).",
                        "Incretin-based: Sitagliptin (DPP-4 inhibitor), Liraglutide (GLP-1 agonist); SGLT2 inhibitors: Dapagliflozin."
                    ))
                ),
                examTip = "Draw Insulin receptor tyrosine kinase -> GLUT4 diagram and list peakless basal insulins."
            ),
            StudyTopic(
                id = "bp503t_u4_t3",
                subjectCode = "BP503T",
                unitNumber = 4,
                title = "Anterior Pituitary, Thyroid Hormones & Antithyroid Drugs",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit IV • Pituitary & Thyroid",
                sections = listOf(
                    TopicSection("Thyroid Pharmacology", listOf(
                        "Steps inhibited by Antithyroids: Perchlorate/Thiocyanate (iodide trapping), PTU/Methimazole (organification & coupling via TPO), Lugol's iodine (hormone release — thyroid storm), Propranolol (sympathetic control)."
                    ))
                ),
                examTip = "Highlight why PTU is preferred in thyroid storm and 1st trimester pregnancy over Methimazole."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp503t_u4_10m1", "BP503T", 4, 10, "Classify Oral Hypoglycemic Agents and Insulin preparations. Discuss the mechanism of action, adverse effects, and uses of Sulfonylureas and Metformin.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Insulin pharmacokinetic table + Oral hypoglycemic classes + K_ATP vs AMPK mechanisms."
            )),
            ExamQuestion("bp503t_u4_10m2", "BP503T", 4, 10, "Classify NSAIDs. Explain the mechanism of action, pharmacological actions, and adverse effects of Aspirin and Paracetamol (including overdose management).", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "COX-1 vs COX-2 roles, Salicylism & Reye's syndrome, Paracetamol NAPQI + N-acetylcysteine."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp503t_u4_5m1", "BP503T", 4, 5, "Discuss the pharmacotherapy of Acute and Chronic Gout.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "Colchicine (acute), Allopurinol/Febuxostat (xanthine oxidase), Probenecid (uricosuric)."
            )),
            ExamQuestion("bp503t_u4_5m2", "BP503T", 4, 5, "Classify Antithyroid drugs and explain their mechanisms on thyroid hormone synthesis.", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Iodide trapping, TPO inhibition (PTU/Methimazole), release blockade (Iodides)."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp503t_u4_2m1", "BP503T", 4, 2, "Name the antidote for Paracetamol poisoning and explain its mechanism.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "N-Acetylcysteine; replenishes hepatic glutathione (GSH) to detoxify toxic NAPQI metabolite."
            )),
            ExamQuestion("bp503t_u4_2m2", "BP503T", 4, 2, "Why should Aspirin be avoided in children with viral infections?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Risk of Reye's syndrome (acute encephalopathy and fatty liver degeneration)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp503t_u4_sn1", "DMARDs in Rheumatoid Arthritis", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Methotrexate (weekly), Leflunomide, Hydroxychloroquine, Sulfasalazine, and TNF-alpha biologics."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp503t_u4_q1", "BP503T", 4, "Which insulin preparation is suitable for intravenous administration in diabetic ketoacidosis (DKA)?", listOf("Insulin Glargine", "NPH Insulin", "Regular (soluble) Insulin", "Insulin Detemir"), 2, "Only Regular insulin (and rapid analogues) can be given IV; NPH/Glargine are SC only."),
            McqQuestion("bp503t_u4_q2", "BP503T", 4, "Allopurinol lowers uric acid synthesis by inhibiting:", listOf("Cyclooxygenase", "Xanthine oxidase", "Carbonic anhydrase", "Thymidylate synthase"), 1, "Allopurinol and its metabolite oxypurinol inhibit xanthine oxidase."),
            McqQuestion("bp503t_u4_q3", "BP503T", 4, "Which antidote prevents hepatotoxicity in Acetaminophen (Paracetamol) overdose?", listOf("Naloxone", "N-Acetylcysteine", "Flumazenil", "Atropine"), 1, "NAC restores glutathione to neutralize NAPQI.")
        ),
        quickRevisionNotes = listOf(
            "Aspirin = irreversible COX inhibitor (Reye's syndrome in kids); Paracetamol -> NAPQI -> NAC.",
            "Gout: Acute = Colchicine/NSAIDs | Chronic = Allopurinol (XO inhibitor) or Probenecid.",
            "Insulin: Regular (IV DKA), Lispro (15m), Glargine (24h peakless). Metformin = 1st line T2DM."
        )
    )

    private fun unit5() = StudyUnit(
        subjectCode = "BP503T",
        unitNumber = 5,
        title = "Endocrine Pharmacology II & Bioassay",
        hoursAllotted = 10,
        syllabusSummary = "Corticosteroids, Androgens, Estrogens, Progestins, Oral contraceptives, Oxytocin & Tocolytics; Principles, types & specific Bioassays (Insulin, Oxytocin, Digitalis, d-Tubocurarine).",
        topics = listOf(
            StudyTopic(
                id = "bp503t_u5_t1",
                subjectCode = "BP503T",
                unitNumber = 5,
                title = "Corticosteroids, Oral Contraceptives & Uterine Drugs (Oxytocin, Tocolytics)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Endocrine II",
                sections = listOf(
                    TopicSection("Corticosteroid Pharmacology", listOf(
                        "Glucocorticoids (Prednisolone, Dexamethasone): Intracellular GR -> inhibit PLA2 (via lipocortin-1/annexin) and NF-kappaB -> potent anti-inflammatory & immunosuppressive.",
                        "Adverse effects: Cushing's habitus, hyperglycemia, osteoporosis, HPA axis suppression (taper dose gradually!)."
                    )),
                    TopicSection("Oral Contraceptives & Uterine Drugs", listOf(
                        "Combined pill (Ethinylestradiol + Levonorgestrel): Suppresses LH/FSH surge -> prevents ovulation.",
                        "Uterine stimulants (Oxytocics): Oxytocin (induction of labor, PPH), Ergometrine. Tocolytics: Ritodrine, Nifedipine, MgSO4."
                    ))
                ),
                examTip = "Always mention gradual tapering of chronic corticosteroids to avoid acute adrenal crisis!"
            ),
            StudyTopic(
                id = "bp503t_u5_t2",
                subjectCode = "BP503T",
                unitNumber = 5,
                title = "Principles & Methods of Bioassay (Matched, Interpolation, 3-Point, 4-Point)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Bioassay Principles",
                sections = listOf(
                    TopicSection("Types of Bioassay", listOf(
                        "Quantal (All-or-None): End-point titration (e.g., Digitalis guinea pig cardiac arrest, Insulin mouse convulsion).",
                        "Graded Response Bioassays: (1) Matching/Bracketing, (2) Interpolation (from log-dose response curve), (3) 3-Point (2S+1T), (4) 4-Point (2S+2T, Latin square — most precise)."
                    )),
                    TopicSection("Official Drug Bioassays", listOf(
                        "Insulin: Rabbit blood sugar method / Mouse convulsion method.",
                        "Oxytocin: Isolated rat uterus / Chicken blood pressure depression method.",
                        "Digitalis: Pigeon / Guinea pig lethal dose method.",
                        "d-Tubocurarine: Rabbit head-drop method."
                    ))
                ),
                examTip = "Bioassay of Insulin, Oxytocin, Digitalis, and d-Tubocurarine + 3-point/4-point designs appear in almost every RGUHS paper!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp503t_u5_10m1", "BP503T", 5, 10, "Define Bioassay. Classify different methods of Bioassay and describe in detail the Bioassay of Insulin and Oxytocin (or Digitalis).", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Define bioassay, explain quantal vs graded (matching, interpolation, 3-point, 4-point).",
                "Detail Insulin (Rabbit hypoglycemia) and Oxytocin (Isolated rat uterus) protocols."
            )),
            ExamQuestion("bp503t_u5_10m2", "BP503T", 5, 10, "Discuss the pharmacological actions, mechanism, adverse effects, and therapeutic uses of Corticosteroids.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Genomic lipocortin-1 / NF-kB mechanism, metabolic/immunosuppressive effects, HPA suppression & tapering."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp503t_u5_5m1", "BP503T", 5, 5, "Explain the Bioassay of d-Tubocurarine and Digitalis.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "Rabbit head-drop method for d-TC and Guinea pig/Pigeon end-point assay for Digitalis."
            )),
            ExamQuestion("bp503t_u5_5m2", "BP503T", 5, 5, "Write a note on Oral Contraceptives and Tocolytic agents.", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "MOA of combined/mini-pill/emergency levonorgestrel + Ritodrine/MgSO4 tocolysis."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp503t_u5_2m1", "BP503T", 5, 2, "Which animal preparation is used for the bioassay of d-Tubocurarine?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Rabbit head-drop method (or isolated frog rectus abdominis muscle)."
            )),
            ExamQuestion("bp503t_u5_2m2", "BP503T", 5, 2, "Why should prolonged systemic corticosteroid therapy not be stopped abruptly?", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Sudden withdrawal causes acute adrenal insufficiency (adrenal crisis) due to HPA axis suppression."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp503t_u5_sn1", "4-Point Bioassay Design", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Uses 2 doses of Standard (S1, S2) and 2 doses of Test (T1, T2) in Latin square randomization.",
                "Eliminates tissue sensitivity drift over time and allows statistical potency calculation."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp503t_u5_q1", "BP503T", 5, "The Rabbit Head-Drop method is the official bioassay for:", listOf("Insulin", "Oxytocin", "d-Tubocurarine", "Digitalis"), 2, "d-Tubocurarine is assayed by measuring the dose causing head drop in rabbits."),
            McqQuestion("bp503t_u5_q2", "BP503T", 5, "Isolated rat uterus in De Jalon's solution is used for the bioassay of:", listOf("Insulin", "Oxytocin", "Heparin", "ACTH"), 1, "Estrogen-primed rat uterus in low-Ca2+ De Jalon's solution assays Oxytocin."),
            McqQuestion("bp503t_u5_q3", "BP503T", 5, "Corticosteroids inhibit prostaglandin and leukotriene synthesis together by inducing:", listOf("Cyclooxygenase-2", "Lipocortin-1 (Annexin A1)", "5-Lipoxygenase", "Phosphodiesterase"), 1, "Lipocortin-1 inhibits Phospholipase A2, blocking arachidonic acid release.")
        ),
        quickRevisionNotes = listOf(
            "Bioassays: Insulin (Rabbit blood sugar) | Oxytocin (Rat uterus) | d-TC (Rabbit head-drop) | Digitalis (Guinea pig/Pigeon).",
            "Corticosteroids -> Lipocortin-1 -> block PLA2; always taper chronic therapy.",
            "Tocolytics (inhibit labor): Ritodrine (beta-2 agonist), Nifedipine, MgSO4."
        )
    )
}
