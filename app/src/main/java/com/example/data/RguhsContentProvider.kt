package com.example.data

import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.PreviousYearPaper
import com.example.model.StudyTopic
import com.example.model.StudyUnit
import com.example.model.Subject
import com.example.model.TopicPriority

object RguhsContentProvider {
    val subjects: List<Subject> = listOf(
        SubjectBp501tData.subject,
        SubjectBp502tData.subject,
        SubjectBp503tData.subject,
        SubjectBp504tData.subject,
        SubjectBp505tData.subject
    )

    val allTopics: List<StudyTopic> by lazy {
        subjects.flatMap { subject -> subject.units.flatMap { it.topics } }
    }

    val allQuestions: List<ExamQuestion> by lazy {
        subjects.flatMap { subject ->
            subject.units.flatMap { unit ->
                unit.tenMarkQuestions + unit.fiveMarkQuestions + unit.twoMarkQuestions
            }
        }
    }

    fun getSubject(code: String): Subject? = subjects.find { it.code == code }

    fun getUnit(subjectCode: String, unitNumber: Int): StudyUnit? =
        getSubject(subjectCode)?.units?.find { it.unitNumber == unitNumber }

    fun getTopic(topicId: String): StudyTopic? = allTopics.find { it.id == topicId }

    fun getMcqsForSubject(subjectCode: String): List<McqQuestion> {
        return if (subjectCode == "ALL") {
            subjects.flatMap { s -> s.units.flatMap { it.mcqs } }.shuffled().take(15)
        } else {
            getSubject(subjectCode)?.units?.flatMap { it.mcqs } ?: emptyList()
        }
    }

    val previousYearPapers: List<PreviousYearPaper> = listOf(
        PreviousYearPaper(
            id = "pyq_bp501t_2024",
            subjectCode = "BP501T",
            subjectTitle = "Medicinal Chemistry II",
            examSession = "RGUHS May/June 2024 (QP Code: 5018)",
            totalMarks = 75,
            duration = "3 Hours",
            longEssays = listOf(
                "1. Classify H1-receptor antagonists with structures. Discuss the SAR of H1 antihistaminics and write the synthesis of Diphenhydramine & Promethazine.",
                "2. Classify Local Anesthetics with examples. Discuss the SAR of Benzoic acid derivatives and synthesize Benzocaine & Procaine.",
                "3. Classify Diuretics with structures. Discuss Thiazide SAR and write the synthesis of Acetazolamide & Furosemide."
            ),
            shortEssays = listOf(
                "4. Explain the bioactivation and mechanism of Cyclophosphamide. Add a note on Mesna.",
                "5. Write a note on Proton Pump Inhibitors with synthesis of Omeprazole mechanism.",
                "6. Write the synthesis and MOA of Warfarin.",
                "7. Explain the nomenclature and stereochemistry of the steroidal nucleus.",
                "8. Discuss SAR of Corticosteroids from Hydrocortisone to Dexamethasone.",
                "9. Write the synthesis and SAR of Tolbutamide.",
                "10. Classify ACE inhibitors and explain the Zn2+-binding groups.",
                "11. Discuss HMG-CoA reductase inhibitors with structures of Lovastatin & Atorvastatin.",
                "12. Explain 1,4-Dihydropyridine Calcium Channel Blocker SAR."
            ),
            shortAnswers = listOf(
                "13. Why do 2nd gen H1 blockers lack sedation?",
                "14. Draw the structure of 5-Fluorouracil.",
                "15. Why is Cisplatin active while Transplatin is inactive?",
                "16. Write the structure and use of Nitroglycerin.",
                "17. Why is Enalapril formulated as an ethyl ester prodrug?",
                "18. Antidote for Heparin & Warfarin overdose.",
                "19. How many carbons are in Estrane and Pregnane?",
                "20. Significance of 17alpha-ethynyl group in Ethinylestradiol.",
                "21. Why is Benzocaine used only topically?",
                "22. Number of amino acids in human Insulin chains."
            )
        ),
        PreviousYearPaper(
            id = "pyq_bp502t_2024",
            subjectCode = "BP502T",
            subjectTitle = "Industrial Pharmacy I",
            examSession = "RGUHS May/June 2024 (QP Code: 5019)",
            totalMarks = 75,
            duration = "3 Hours",
            longEssays = listOf(
                "1. Discuss IPQC Quality Control tests for tablets. Explain tablet defects (capping, lamination, mottling, sticking) and their remedies.",
                "2. Explain Quality Control tests for Parenteral products (Pyrogen Rabbit/LAL, Sterility, Clarity, Leaker test).",
                "3. Define Aerosols. Discuss propellants, valve assembly diagram, filling methods, and QC tests."
            ),
            shortEssays = listOf(
                "4. Explain Polymorphism and its pharmaceutical significance.",
                "5. Outline the 6 steps of Sugar Coating of tablets.",
                "6. Write a note on Enteric Coating polymers.",
                "7. Describe the Rotary Die process for Soft Gelatin Capsules.",
                "8. Explain Extrusion-Spheronization technique for pellets.",
                "9. Discuss Clean Room grades A–D and HEPA filtration.",
                "10. Classify USP Pharmaceutical Glass types and their QC tests.",
                "11. Compare Wet Granulation, Dry Granulation, and Direct Compression.",
                "12. Formulation and manufacturing of Cold Cream vs Vanishing Cream."
            ),
            shortAnswers = listOf(
                "13. Formula and ideal range for Carr's Compressibility Index.",
                "14. Acceptable weight loss limit in Roche Friabilator.",
                "15. Differentiate Capping and Lamination.",
                "16. Optimal moisture content in hard gelatin capsule shells.",
                "17. Define Base Absorption in softgels.",
                "18. Principle of the LAL endotoxin test.",
                "19. Why is Leaker test not done on vials?",
                "20. Media and incubation temps for Sterility testing.",
                "21. Name two HFA propellants used in MDIs.",
                "22. Which glass undergoes Water Attack Test?"
            )
        ),
        PreviousYearPaper(
            id = "pyq_bp503t_2024",
            subjectCode = "BP503T",
            subjectTitle = "Pharmacology II",
            examSession = "RGUHS May/June 2024 (QP Code: 5020)",
            totalMarks = 75,
            duration = "3 Hours",
            longEssays = listOf(
                "1. Classify drugs used in Congestive Heart Failure. Explain the MOA, cardiac actions, drug interactions, and toxicity of Digoxin.",
                "2. Classify Anticoagulants. Compare Heparin and Warfarin in detail and write a note on Antiplatelets.",
                "3. Define Bioassay. Classify Bioassay methods and describe the Bioassay of Insulin and Oxytocin."
            ),
            shortEssays = listOf(
                "4. Explain the rationale of combining Nitrates with Beta-blockers in angina.",
                "5. Discuss pharmacology and adverse effects of ACE inhibitors.",
                "6. Classify Diuretics and compare Ca2+ excretion in Loop vs Thiazide diuretics.",
                "7. Discuss therapeutic uses of Prostaglandins and Leukotriene blockers.",
                "8. Explain pharmacotherapy of Acute and Chronic Gout.",
                "9. Discuss Paracetamol hepatotoxicity and N-acetylcysteine rescue.",
                "10. Classify Oral Hypoglycemics and explain Metformin & Sulfonylurea MOA.",
                "11. Discuss Corticosteroids: MOA, adverse effects, and tapering.",
                "12. Explain the Bioassay of d-Tubocurarine and Digitalis."
            ),
            shortAnswers = listOf(
                "13. Why does hypokalemia precipitate Digoxin toxicity?",
                "14. Drug of choice for PSVT.",
                "15. Safest anti-hypertensive in pregnancy.",
                "16. Antidote for Iron and Fibrinolytic overdose.",
                "17. Triple response of Lewis.",
                "18. Two uses of Desmopressin.",
                "19. Why is Aspirin avoided in children with viral fever?",
                "20. Which insulin is given IV in DKA?",
                "21. Enzyme inhibited by Allopurinol.",
                "22. Name two Tocolytic agents."
            )
        ),
        PreviousYearPaper(
            id = "pyq_bp504t_2024",
            subjectCode = "BP504T",
            subjectTitle = "Pharmacognosy & Phytochemistry II",
            examSession = "RGUHS May/June 2024 (QP Code: 5021)",
            totalMarks = 75,
            duration = "3 Hours",
            longEssays = listOf(
                "1. Trace the complete Shikimic Acid pathway and explain its role in secondary metabolite biosynthesis.",
                "2. Write the biological source, family, constituents, chemical tests, and uses of Digitalis and Opium.",
                "3. Describe the industrial production, estimation, and utilization of Sennosides and Diosgenin."
            ),
            shortEssays = listOf(
                "4. Explain the Acetate-Mevalonate pathway up to Squalene.",
                "5. Discuss Radioactive Tracer techniques in plant biogenetic studies.",
                "6. Write the pharmacognosy of Vinca and Belladonna.",
                "7. Describe isolation and analysis of Caffeine from tea leaves.",
                "8. Explain isolation and identification of Menthol and Citral.",
                "9. Write the industrial production and semi-synthesis of Taxol.",
                "10. Discuss Supercritical Fluid Extraction (SFE) principle and advantages.",
                "11. Applications of HPTLC and HPLC in herbal standardization.",
                "12. Pharmacognosy of Clove and Guggul."
            ),
            shortAnswers = listOf(
                "13. Two active C5 isoprene units in MVA pathway.",
                "14. Starting substrates of Shikimic acid pathway.",
                "15. What is Keller-Kiliani test positive for?",
                "16. Biological source and active principle of Liquorice.",
                "17. Procedure of Thalleioquin test.",
                "18. Goldbeater's skin test significance.",
                "19. Two semi-synthetic derivatives of Podophyllotoxin.",
                "20. MOA of Forskolin.",
                "21. Critical temp and pressure of CO2 in SFE.",
                "22. Principle of Ultrasound-assisted extraction."
            )
        ),
        PreviousYearPaper(
            id = "pyq_bp505t_2024",
            subjectCode = "BP505T",
            subjectTitle = "Pharmaceutical Jurisprudence",
            examSession = "RGUHS May/June 2024 (QP Code: 5022)",
            totalMarks = 75,
            duration = "3 Hours",
            longEssays = listOf(
                "1. Give the constitution and functions of PCI and State Pharmacy Councils. Explain Registration of Pharmacists under the Pharmacy Act 1948.",
                "2. Write the qualifications, powers, and sampling procedure of a Drugs Inspector under the D&C Act 1940.",
                "3. Compare Bonded and Non-Bonded manufactories under the M&TP (Excise Duties) Act 1955."
            ),
            shortEssays = listOf(
                "4. Write a note on Schedules H, H1, J, M, N, P, X, and Y.",
                "5. Explain Loan License and Repacking License under D&C Rules.",
                "6. Labelling requirements for Schedule G, H, X, and Ophthalmics.",
                "7. Constitution and functions of DTAB and CDL.",
                "8. Offenses and penalties under the NDPS Act 1985.",
                "9. Prohibited and exempted advertisements under Magic Remedies Act 1954.",
                "10. Role of CPCSEA and IAEC in animal experimentation.",
                "11. Code of Pharmaceutical Ethics in relation to Job & Trade.",
                "12. Patents Act 1970: patentability criteria and compulsory licensing."
            ),
            shortAnswers = listOf(
                "13. Define Spurious vs Adulterated drug.",
                "14. How many parts is a retail Drugs Inspector sample divided into?",
                "15. Term of office of PCI.",
                "16. Mandatory red symbol on Schedule X label.",
                "17. Where are Govt Opium factories located in India?",
                "18. Define Magic Remedy.",
                "19. Expand CPCSEA and state the 3Rs.",
                "20. Ceiling price formula under DPCO 2013.",
                "21. Time limit under RTI Act for life/liberty info.",
                "22. Term of an Indian pharmaceutical patent."
            )
        )
    )
}
