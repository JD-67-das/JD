package com.example.data

import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.ShortNote
import com.example.model.StudyTopic
import com.example.model.StudyUnit
import com.example.model.Subject
import com.example.model.TopicPriority
import com.example.model.TopicSection

object SubjectBp505tData {
    val subject = Subject(
        code = "BP505T",
        title = "Pharmaceutical Jurisprudence",
        shortTitle = "Jurisprudence",
        subtitle = "D&C Act 1940, Pharmacy Act 1948, NDPS, M&TP, Magic Remedies, DPCO & IPR",
        accentColorHex = 0xFFF59E0B,
        units = listOf(unit1(), unit2(), unit3(), unit4(), unit5())
    )

    private fun unit1() = StudyUnit(
        subjectCode = "BP505T",
        unitNumber = 1,
        title = "Drugs and Cosmetics Act, 1940 & Rules 1945 (Import & Manufacture)",
        hoursAllotted = 10,
        syllabusSummary = "Objectives, definitions (Drug, Cosmetic, Misbranded, Adulterated, Spurious), Schedules C, C1, G, H, H1, J, M, N, P, X, Y; DTAB, DCC, CDL; Import, Manufacture (Form 25/28/Loan/Repacking) & Offenses.",
        topics = listOf(
            StudyTopic(
                id = "bp505t_u1_t1",
                subjectCode = "BP505T",
                unitNumber = 1,
                title = "Schedules to D&C Rules 1945 & Statutory Bodies (DTAB, DCC, CDL)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 10x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Schedules & Administration",
                sections = listOf(
                    TopicSection("High-Yield Schedules", listOf(
                        "Schedule C & C1: Biological/special parenteral & non-parenteral products.",
                        "Schedule G: Drugs taken under medical supervision (label warning). Schedule H & H1: Prescription drugs (Rx warning; H1 separate register for 3 years).",
                        "Schedule J: Diseases/ailments drugs may not claim to cure (AIDS, cancer, diabetes).",
                        "Schedule M: Good Manufacturing Practices (GMP). Schedule N: Minimum equipment for retail pharmacy.",
                        "Schedule P: Life period (shelf-life) of drugs. Schedule X: Narcotic/psychotropic habit-forming drugs (Form 20F/21F, duplicate Rx). Schedule Y: Clinical trials."
                    )),
                    TopicSection("Advisory & Analytical Bodies", listOf(
                        "DTAB (Drugs Technical Advisory Board — 18 members, Chairman: DGHS), DCC (Drugs Consultative Committee — central-state uniformity), CDL (Central Drugs Laboratory, Kolkata)."
                    ))
                ),
                examTip = "Schedules C, H, H1, J, M, N, P, X, Y and DTAB constitution are asked in almost every RGUHS exam!"
            ),
            StudyTopic(
                id = "bp505t_u1_t2",
                subjectCode = "BP505T",
                unitNumber = 1,
                title = "Import & Manufacture of Drugs (Forms, Loan License, Repacking, Offenses)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Import & Manufacture",
                sections = listOf(
                    TopicSection("Import & Manufacturing Licenses", listOf(
                        "Import: Form 10 (C/C1/X drugs), Form 11 (Test & analysis license). Prohibited: misbranded, spurious, adulterated, expired, Schedule J drugs.",
                        "Manufacture: Form 25 (non-C/C1/X), Form 28 (Schedule C/C1), Form 25A/28A (Loan License — using another manufacturer's spare capacity), Form 25B (Repacking license).",
                        "Spurious drug: Imitation, false manufacturer name, or substituted wholly/partly. Adulterated: Filthy/putrid/decomposed or insanitary conditions."
                    ))
                ),
                examTip = "Clearly distinguish Misbranded vs Adulterated vs Spurious drugs + Loan License (25A/28A)."
            ),
            StudyTopic(
                id = "bp505t_u1_t3",
                subjectCode = "BP505T",
                unitNumber = 1,
                title = "Drugs Inspector & Government Analyst: Qualifications, Powers & Sampling Procedure",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit I • Enforcement Officers",
                sections = listOf(
                    TopicSection("Powers & 4-Part Sampling", listOf(
                        "Drugs Inspector (Sec 21–23): Inspect premises, take samples (fair price + Form 17 receipt), search & seize (Form 16), prosecute.",
                        "Sampling Division: 4 portions (1 to seller, 1 to Govt Analyst in Form 18, 1 to Court, 1 retained by DI); 3 portions if taken from manufacturer."
                    ))
                ),
                examTip = "Remember the 4-portion sample rule and Form 16/17/18 numbers."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp505t_u1_10m1", "BP505T", 1, 10, "Give the constitution and functions of DTAB and CDL. Explain the general conditions and procedure for the Manufacture of drugs (including Loan & Repacking licenses) under the D&C Act 1940.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "DTAB (18 members: ex-officio, nominated, elected) + CDL Kolkata + Form 25/28/25A/25B conditions."
            )),
            ExamQuestion("bp505t_u1_10m2", "BP505T", 1, 10, "Write the powers, duties, and sampling procedure of a Drugs Inspector under the D&C Act 1940. Explain Misbranded, Adulterated, and Spurious drugs.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "DI qualifications, Sec 22 powers, 4-part sample division + Form 16/17/18, definitions."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp505t_u1_5m1", "BP505T", 1, 5, "Write a note on Schedules H, H1, J, M, N, P, X, and Y of the D&C Rules 1945.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2024", listOf(
                "Concise definition + example/form requirement for each schedule."
            )),
            ExamQuestion("bp505t_u1_5m2", "BP505T", 1, 5, "Explain Import of Drugs under the D&C Act 1940 (classes allowed, prohibited imports, Form 10 & 11).", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Import licenses Form 10/10A/11 and prohibited import categories."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp505t_u1_2m1", "BP505T", 1, 2, "Define Loan License and Repacking License.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Loan license (Form 25A/28A): Granted to applicant without own manufacturing unit who utilizes another licensee's facility. Repacking (Form 25B): Breaking bulk into smaller retail packs."
            )),
            ExamQuestion("bp505t_u1_2m2", "BP505T", 1, 2, "What is Schedule M and Schedule N?", TopicPriority.VERY_IMPORTANT, "RGUHS 2022, 2024", listOf(
                "Schedule M = GMP requirements for factory premises/plant; Schedule N = Minimum equipment list for running a pharmacy."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp505t_u1_sn1", "Central Drugs Laboratory (CDL)", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Located in Kolkata (statutory appellate testing lab for India); tests imported drug samples & appellate court samples."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp505t_u1_q1", "BP505T", 1, "Good Manufacturing Practices (GMP) requirements under D&C Rules 1945 are specified in:", listOf("Schedule H", "Schedule M", "Schedule N", "Schedule Y"), 1, "Schedule M specifies GMP requirements for pharmaceutical factories."),
            McqQuestion("bp505t_u1_q2", "BP505T", 1, "How many portions does a Drugs Inspector divide a sample taken from a retail chemist?", listOf("2", "3", "4", "5"), 2, "4 portions: Seller, Govt Analyst, Court, and Drugs Inspector."),
            McqQuestion("bp505t_u1_q3", "BP505T", 1, "Schedule P of the D&C Rules deals with:", listOf("Clinical trials", "Life period (shelf-life) of drugs", "Prescription warnings", "Incurable diseases"), 1, "Schedule P specifies shelf-life and storage conditions of drugs.")
        ),
        quickRevisionNotes = listOf(
            "Schedules: C/C1 (Biologicals) | G (Medical supervision) | H/H1 (Rx) | J (No cure claims) | M (GMP) | N (Pharmacy eqpt) | P (Shelf-life) | X (Habit-forming) | Y (Clinical trials).",
            "DTAB = 18 members, Chairman DGHS | CDL = Kolkata | 4-part retail sample."
        )
    )

    private fun unit2() = StudyUnit(
        subjectCode = "BP505T",
        unitNumber = 2,
        title = "D&C Act (Sale, Labelling) & Pharmacy Act, 1948",
        hoursAllotted = 10,
        syllabusSummary = "Sale of drugs (Retail, Wholesale, Restricted, Schedule X), Labelling & Packaging rules (H, G, X, Ophthalmic); Pharmacy Act 1948: PCI constitution/functions, Education Regulations, State Pharmacy Council, Registration of Pharmacists.",
        topics = listOf(
            StudyTopic(
                id = "bp505t_u2_t1",
                subjectCode = "BP505T",
                unitNumber = 2,
                title = "Pharmacy Act, 1948: PCI, Education Regulations & State Pharmacy Councils",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Pharmacy Act 1948",
                sections = listOf(
                    TopicSection("Pharmacy Council of India (PCI)", listOf(
                        "Reconstituted every 5 years: Elected (6 teachers, 1 MCI, 1 per State Council), Nominated (6 Central Govt, 1 UGC, 1 AICTE), Ex-officio (DGHS, Drug Controller, Director CDL).",
                        "Functions: Frame Education Regulations (ER), approve B.Pharm/D.Pharm/Pharm.D courses, inspect institutions, maintain Central Register of Pharmacists."
                    )),
                    TopicSection("State Pharmacy Council & Registration", listOf(
                        "First Register (Qualifications Sec 31) vs Subsequent Register (Sec 32: must pass approved diploma/degree course).",
                        "Removal of name: Fraud, professional misconduct, or conviction."
                    ))
                ),
                examTip = "Memorize the 3-category composition of PCI (Elected, Nominated, Ex-officio) and Sec 31 vs 32 registration!"
            ),
            StudyTopic(
                id = "bp505t_u2_t2",
                subjectCode = "BP505T",
                unitNumber = 2,
                title = "Sale of Drugs & Labelling/Packaging Rules under D&C Act",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit II • Sale & Labelling",
                sections = listOf(
                    TopicSection("Sale Licenses & Labelling Warnings", listOf(
                        "Retail sale: Form 20 (non-C/C1/X), Form 21 (C/C1), Form 20F (Schedule X). Wholesale: Form 20B/21B/20G.",
                        "Schedule G: 'Caution: It is dangerous to take this preparation except under medical supervision.'",
                        "Schedule H: 'Rx – Warning: To be sold by retail on the prescription of a Registered Medical Practitioner only.'",
                        "Schedule X: 'NRx' in red + 'Warning: To be sold by retail on prescription of RMP only.' Ophthalmics: 'Use within one month after opening'."
                    ))
                ),
                examTip = "Quote the exact boxed warning statements for Schedule G, H, and X!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp505t_u2_10m1", "BP505T", 2, 10, "Give the constitution and functions of the Pharmacy Council of India (PCI) and State Pharmacy Councils. Explain Education Regulations and Registration of Pharmacists under the Pharmacy Act 1948.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "PCI composition (Elected/Nominated/Ex-officio), ER-1991/2020 scope, First vs Subsequent register."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp505t_u2_5m1", "BP505T", 2, 5, "Explain the Labelling and Packaging requirements for Schedule G, H, X, and Ophthalmic preparations.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Mandatory label particulars + exact red-boxed warnings for G, H, H1, X."
            )),
            ExamQuestion("bp505t_u2_5m2", "BP505T", 2, 5, "Describe Retail and Wholesale drug sale licenses and conditions under the D&C Rules.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022", listOf(
                "Forms 20, 20B, 21, 21B, 20F, 20C (restricted license), qualified person requirement."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp505t_u2_2m1", "BP505T", 2, 2, "What is Education Regulation (ER) under the Pharmacy Act 1948?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Minimum standard of pharmacy education prescribed by PCI (Sec 10) covering curriculum, duration, practical training, and exam standards."
            )),
            ExamQuestion("bp505t_u2_2m2", "BP505T", 2, 2, "Write the mandatory warning symbol on Schedule X drug labels.", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Symbol 'NRx' in red on top left corner + Warning box against sale without RMP prescription."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp505t_u2_sn1", "Joint State Pharmacy Council", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "Two or more State Governments may agree to constitute a Joint State Pharmacy Council to administer registration jointly."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp505t_u2_q1", "BP505T", 2, "How often is the Pharmacy Council of India (PCI) reconstituted?", listOf("Every 3 years", "Every 5 years", "Every 7 years", "Every 10 years"), 1, "Members of PCI hold office for a term of 5 years."),
            McqQuestion("bp505t_u2_q2", "BP505T", 2, "Which symbol is printed in red on the top left corner of Schedule X drugs?", listOf("Rx", "NRx", "XRx", "OTC"), 1, "Schedule X narcotics/psychotropics require the 'NRx' symbol in red."),
            McqQuestion("bp505t_u2_q3", "BP505T", 2, "Form 20B is issued for:", listOf("Retail sale of general drugs", "Wholesale of drugs other than Schedule C, C1 & X", "Manufacturing of Schedule C drugs", "Loan license"), 1, "Form 20B covers wholesale of non-C/C1/X drugs; Form 21B covers wholesale of C/C1.")
        ),
        quickRevisionNotes = listOf(
            "PCI term = 5 years | Education Regulations = Sec 10 | Removal = Fraud/Misconduct.",
            "Retail Forms: 20 (general), 21 (C/C1), 20F (Schedule X) | Wholesale: 20B/21B.",
            "Schedule X = 'NRx' in red + retain duplicate prescription for 2 years."
        )
    )

    private fun unit3() = StudyUnit(
        subjectCode = "BP505T",
        unitNumber = 3,
        title = "M&TP (Excise Duties) Act 1955 & NDPS Act 1985",
        hoursAllotted = 10,
        syllabusSummary = "Medicinal and Toilet Preparations Act 1955: Bonded vs Non-bonded manufactories, Warehousing, Export under bond; Narcotic Drugs & Psychotropic Substances Act 1985: Authorities, Opium/Cannabis cultivation, Offenses & Penalties.",
        topics = listOf(
            StudyTopic(
                id = "bp505t_u3_t1",
                subjectCode = "BP505T",
                unitNumber = 3,
                title = "Medicinal & Toilet Preparations (Excise Duties) Act, 1955: Bonded vs Non-Bonded Labs",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • M&TP Act 1955",
                sections = listOf(
                    TopicSection("Bonded vs Non-Bonded Manufactory", listOf(
                        "Bonded Laboratory: Alcohol received WITHOUT prior payment of excise duty; excise paid only when finished goods leave warehouse; supervised by Excise Officer-in-charge; separate Spirit Store, Lab, Finished Store.",
                        "Non-Bonded Laboratory: Duty-paid alcohol used; no continuous excise officer supervision; manufacturing hours fixed (sunrise to sunset); duty verified before dispatch.",
                        "Restricted vs Unrestricted preparations (prone to misuse as alcoholic beverage)."
                    ))
                ),
                examTip = "Draw the comparative layout/differences between Bonded and Non-Bonded manufactories!"
            ),
            StudyTopic(
                id = "bp505t_u3_t2",
                subjectCode = "BP505T",
                unitNumber = 3,
                title = "Narcotic Drugs & Psychotropic Substances (NDPS) Act, 1985",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • NDPS Act 1985",
                sections = listOf(
                    TopicSection("Key Provisions & Penalties", listOf(
                        "Authorities: Narcotics Commissioner (controls opium poppy cultivation via Madhya Pradesh/Rajasthan/UP licensing), NDPS Consultative Committee.",
                        "Opium poppy cultivation & processing: Strictly Central Govt monopoly (Govt Opium & Alkaloid Factories at Ghazipur & Neemuch).",
                        "Graded Penalties (2001 amendment): Small quantity (up to 1 yr / ₹10,000), Intermediate quantity (up to 10 yrs / ₹1 lakh), Commercial quantity (10–20 yrs rigorous imprisonment + ₹1–2 lakh fine)."
                    ))
                ),
                examTip = "Mention Ghazipur & Neemuch Govt Opium Factories and the 3 penalty tiers (Small, Intermediate, Commercial)!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp505t_u3_10m1", "BP505T", 3, 10, "Compare Bonded and Non-Bonded manufactories under the Medicinal & Toilet Preparations (Excise Duties) Act 1955 with layout, licensing, and storage procedures.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Bonded vs Non-bonded table, spirit store/laboratory/finished goods room, excise officer duties, export under bond."
            )),
            ExamQuestion("bp505t_u3_10m2", "BP505T", 3, 10, "Describe the objectives, authorities, control over cultivation/manufacture, and offenses & penalties under the NDPS Act, 1985.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Define narcotic/psychotropic, Narcotics Commissioner, Ghazipur/Neemuch, small/intermediate/commercial penalties."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp505t_u3_5m1", "BP505T", 3, 5, "Write a note on Offenses and Penalties under the NDPS Act 1985.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Small, intermediate, commercial quantities + repeat offense/death penalty provisions."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp505t_u3_2m1", "BP505T", 3, 2, "Where are the Government Opium and Alkaloid Works located in India?", TopicPriority.IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Ghazipur (Uttar Pradesh) and Neemuch (Madhya Pradesh)."
            )),
            ExamQuestion("bp505t_u3_2m2", "BP505T", 3, 2, "What is a Bonded Warehouse under M&TP Act 1955?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Licensed storage facility where dutiable alcoholic preparations are kept without paying excise duty until cleared for consumption or export."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp505t_u3_sn1", "Restricted vs Unrestricted Preparations (M&TP Act)", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "Restricted preparations are potable/consumable as ordinary alcoholic beverages and carry higher excise duty."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp505t_u3_q1", "BP505T", 3, "In a Bonded Laboratory under the M&TP Act 1955, excise duty on alcohol is paid:", listOf("Before purchasing rectified spirit", "When finished goods are cleared from the bonded store", "At the end of the financial year", "Never"), 1, "Bonded labs receive spirit duty-free and pay duty upon removal of finished products."),
            McqQuestion("bp505t_u3_q2", "BP505T", 3, "Under the NDPS Act 1985, commercial-quantity offenses carry rigorous imprisonment of:", listOf("6 months", "1–3 years", "10–20 years", "2 years"), 2, "Commercial quantity trafficking carries 10 to 20 years RI plus ₹1–2 lakh fine."),
            McqQuestion("bp505t_u3_q3", "BP505T", 3, "Which officer supervises opium poppy cultivation licensing in India?", listOf("Drug Controller General", "Narcotics Commissioner", "Chief Chemist CDL", "PCI President"), 1, "The Central Government appoints the Narcotics Commissioner under the NDPS Act.")
        ),
        quickRevisionNotes = listOf(
            "M&TP: Bonded = duty deferred until clearance (Excise Officer); Non-Bonded = duty pre-paid.",
            "NDPS 1985: Ghazipur & Neemuch factories; Small (1y) / Intermediate (10y) / Commercial (10–20y)."
        )
    )

    private fun unit4() = StudyUnit(
        subjectCode = "BP505T",
        unitNumber = 4,
        title = "Magic Remedies Act 1954 & Prevention of Cruelty to Animals Act 1960",
        hoursAllotted = 8,
        syllabusSummary = "Drugs and Magic Remedies (Objectionable Advertisements) Act 1954 (prohibited & exempted ads, penalties); Prevention of Cruelty to Animals Act 1960 (CPCSEA, IAEC, breeding & experimentation guidelines).",
        topics = listOf(
            StudyTopic(
                id = "bp505t_u4_t1",
                subjectCode = "BP505T",
                unitNumber = 4,
                title = "Drugs & Magic Remedies (Objectionable Advertisements) Act, 1954",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Magic Remedies Act",
                sections = listOf(
                    TopicSection("Prohibited vs Exempted Advertisements", listOf(
                        "Prohibited Ads (Sec 3–6): Drugs claiming to procure miscarriage/prevent conception, improve sexual pleasure, correct menstrual disorders, or cure 54 Schedule diseases (cancer, diabetes, blindness, leprosy, etc.); false/misleading claims; magic remedies (talismans, mantras, kavachas).",
                        "Exempted Ads (Sec 14): Signboards of RMPs, treatises/books on medical science, confidential ads sent directly to RMPs, Government-approved health campaigns."
                    ))
                ),
                examTip = "List all 4 prohibited categories (Sec 3) + 4 exempted categories (Sec 14) + penalties (1st: 6 months; 2nd: 1 year)."
            ),
            StudyTopic(
                id = "bp505t_u4_t2",
                subjectCode = "BP505T",
                unitNumber = 4,
                title = "Prevention of Cruelty to Animals Act, 1960 (CPCSEA & IAEC)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Animal Ethics",
                sections = listOf(
                    TopicSection("CPCSEA & IAEC Guidelines", listOf(
                        "CPCSEA (Committee for the Purpose of Control and Supervision of Experiments on Animals): Regulates breeding, stocking, and animal experimentation; promotes 3Rs (Replacement, Reduction, Refinement).",
                        "IAEC (Institutional Animal Ethics Committee): Reviews and approves small animal research protocols locally (requires CPCSEA nominee); large animal protocols require CPCSEA central approval."
                    ))
                ),
                examTip = "Always mention the 3Rs principle (Replacement, Reduction, Refinement) and IAEC vs CPCSEA roles!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp505t_u4_10m1", "BP505T", 4, 10, "Explain the Drugs and Magic Remedies (Objectionable Advertisements) Act, 1954 with prohibited advertisements, exempted advertisements, and penalties.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Define magic remedy & advertisement, detail Sec 3 prohibitions, Sec 14 exemptions, and Sec 7 penalties."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp505t_u4_5m1", "BP505T", 4, 5, "Write a note on CPCSEA and Institutional Animal Ethics Committee (IAEC) under the Prevention of Cruelty to Animals Act, 1960.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "CPCSEA constitution/power, IAEC approval of protocols, 3Rs, and after-care/rehabilitation."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp505t_u4_2m1", "BP505T", 4, 2, "Define 'Magic Remedy' under the 1954 Act.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2024", listOf(
                "Includes a talisman, mantra, kavacha, or any other charm alleged to possess miraculous powers for diagnosing, curing, or preventing disease."
            )),
            ExamQuestion("bp505t_u4_2m2", "BP505T", 4, 2, "Expand CPCSEA and state the 3Rs of animal research.", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Committee for the Purpose of Control and Supervision of Experiments on Animals; 3Rs = Replacement, Reduction, Refinement."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp505t_u4_sn1", "Savings / Exempted Advertisements (Sec 14)", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "RMP signboards, scientific medical journals/books, confidential trade price lists to RMPs, and Government public health ads."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp505t_u4_q1", "BP505T", 4, "For a first conviction under the Drugs and Magic Remedies Act 1954, maximum imprisonment is:", listOf("1 month", "6 months", "3 years", "10 years"), 1, "First offense carries up to 6 months imprisonment and/or fine; subsequent offense up to 1 year."),
            McqQuestion("bp505t_u4_q2", "BP505T", 4, "Which committee approves small laboratory animal protocols at the college/institution level?", listOf("DTAB", "IAEC", "PCI", "NPPA"), 1, "The Institutional Animal Ethics Committee (IAEC) approves small-animal protocols."),
            McqQuestion("bp505t_u4_q3", "BP505T", 4, "Which of the following advertisements is EXEMPTED under the Magic Remedies Act?", listOf("Cure for cancer via herbal charm", "A confidential circular sent only to Registered Medical Practitioners", "Enhancement of sexual potency", "Procurement of miscarriage"), 1, "Confidential literature sent exclusively to RMPs is exempted under Section 14.")
        ),
        quickRevisionNotes = listOf(
            "Magic Remedies 1954: Blocks abortion, sexual potency, menstrual, and 54 Schedule diseases ads; penalties 6m / 1yr.",
            "PCA Act 1960: CPCSEA + IAEC + 3Rs (Replacement, Reduction, Refinement)."
        )
    )

    private fun unit5() = StudyUnit(
        subjectCode = "BP505T",
        unitNumber = 5,
        title = "DPCO 2013, Pharmaceutical Ethics, MTP Act, RTI & IPR",
        hoursAllotted = 7,
        syllabusSummary = "DPCO 2013 (NPPA, NLEM, Ceiling & Retail price formula), Code of Pharmaceutical Ethics, Medical Termination of Pregnancy (MTP) Act 1971, Right to Information (RTI) Act 2005, Intellectual Property Rights (Patents Act 1970, Trademarks, Copyright).",
        topics = listOf(
            StudyTopic(
                id = "bp505t_u5_t1",
                subjectCode = "BP505T",
                unitNumber = 5,
                title = "Drugs Price Control Order (DPCO) 2013 & NPPA",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Price Control",
                sections = listOf(
                    TopicSection("Ceiling Price Calculation", listOf(
                        "Administered by NPPA (National Pharmaceutical Pricing Authority) under Essential Commodities Act for drugs in NLEM (National List of Essential Medicines).",
                        "Market-Based Pricing formula: P(c) = P(s) × [1 + M/100], where P(s) = simple average PTR of brands having >=1% market share, M = 16% retailer margin.",
                        "Non-scheduled formulations: Annual price increase capped at <=10% per year."
                    ))
                ),
                examTip = "Write the exact DPCO 2013 formula P(c) = P(s) × (1 + 16/100) and explain >=1% market share criterion!"
            ),
            StudyTopic(
                id = "bp505t_u5_t2",
                subjectCode = "BP505T",
                unitNumber = 5,
                title = "Code of Pharmaceutical Ethics & MTP Act 1971",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Ethics & MTP",
                sections = listOf(
                    TopicSection("Code of Pharmaceutical Ethics (PCI)", listOf(
                        "Pharmacist in relation to: (1) His Job (clean premises, accurate compounding, no substitution), (2) His Trade (fair prices, no cut-backs/clandestine arrangements with physicians, honest advertising), (3) Medical Profession (never diagnose/prescribe, report errors tactfully), (4) His Profession (uphold law & dignity)."
                    )),
                    TopicSection("MTP Act, 1971", listOf(
                        "Permits termination by RMP on medical, eugenic, humanitarian (rape), or contraceptive-failure grounds (1 RMP up to 12/20 weeks; 2 RMPs up to 20/24 weeks)."
                    ))
                ),
                examTip = "Structure Code of Ethics cleanly under the 4 standard headings: Job, Trade, Medical Profession, and Profession!"
            ),
            StudyTopic(
                id = "bp505t_u5_t3",
                subjectCode = "BP505T",
                unitNumber = 5,
                title = "RTI Act 2005 & Intellectual Property Rights (Patents Act 1970, Trademarks)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit V • RTI & IPR",
                sections = listOf(
                    TopicSection("IPR & Patents", listOf(
                        "Patents Act 1970 (2005 TRIPS product patent amendment): Term = 20 years; Criteria: Novelty, Inventive step (non-obviousness), Industrial applicability; Compulsory licensing (Sec 84).",
                        "Trademarks (10 years, renewable), Copyright (life + 60 years).",
                        "RTI Act 2005: PIO responds within 30 days (48 hours if life/liberty involved)."
                    ))
                ),
                examTip = "Remember patent term (20 years), 3 patentability criteria, and RTI 30-day / 48-hour deadlines."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp505t_u5_10m1", "BP505T", 5, 10, "Discuss the Code of Pharmaceutical Ethics in relation to Job, Trade, Medical Profession, and Profession. Add a note on DPCO 2013 price fixation.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "4 pillars of Pharmacist Ethics + Pharmacist's Oath + DPCO 2013 NLEM ceiling price formula."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp505t_u5_5m1", "BP505T", 5, 5, "Explain the Patents Act 1970 (criteria, term, compulsory licensing) and Intellectual Property Rights.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Novelty, non-obviousness, utility; 20-year term; Sec 84 compulsory license; Trademarks & Copyright."
            )),
            ExamQuestion("bp505t_u5_5m2", "BP505T", 5, 5, "Write a note on the Medical Termination of Pregnancy (MTP) Act 1971 and RTI Act 2005.", TopicPriority.IMPORTANT, "RGUHS 2020, 2024", listOf(
                "Grounds & gestational limits under MTP; PIO 30-day / 48-hour timelines under RTI."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp505t_u5_2m1", "BP505T", 5, 2, "Write the formula for Ceiling Price calculation under DPCO 2013.", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "P(c) = P(s) × (1 + M/100), where P(s) = simple avg PTR of >=1% market share brands, M = 16% retailer margin."
            )),
            ExamQuestion("bp505t_u5_2m2", "BP505T", 5, 2, "What is the term of a Patent in India and its 3 patentability criteria?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "20 years from filing date; Criteria: Novelty, Inventive step, Industrial applicability."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp505t_u5_sn1", "Compulsory Licensing (Sec 84 Patents Act)", TopicPriority.IMPORTANT, "RGUHS 2023", listOf(
                "Granted after 3 years from patent grant if reasonable public requirement isn't met, price isn't affordable, or patent isn't worked in India."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp505t_u5_q1", "BP505T", 5, "What retailer margin (M) is fixed in the DPCO 2013 ceiling price formula?", listOf("8%", "10%", "16%", "20%"), 2, "DPCO 2013 includes a fixed 16% margin to the retailer in the ceiling price formula."),
            McqQuestion("bp505t_u5_q2", "BP505T", 5, "Under the RTI Act 2005, information concerning life or liberty of a person must be provided within:", listOf("24 hours", "48 hours", "15 days", "30 days"), 1, "Standard RTI limit is 30 days, reduced to 48 hours when life or liberty is at stake."),
            McqQuestion("bp505t_u5_q3", "BP505T", 5, "The term of an Indian pharmaceutical patent from the date of filing is:", listOf("10 years", "14 years", "20 years", "50 years"), 2, "TRIPS-aligned Indian Patents Act grants a uniform 20-year patent term.")
        ),
        quickRevisionNotes = listOf(
            "DPCO 2013: P(c) = P(s) × 1.16 (16% retailer margin) for NLEM drugs; non-scheduled <=10%/yr hike.",
            "Ethics: Job, Trade (no cut-backs), Medical Profession (no diagnosing), Profession.",
            "Patents = 20 yrs | Trademarks = 10 yrs | RTI = 30 days (48h life/liberty)."
        )
    )
}
