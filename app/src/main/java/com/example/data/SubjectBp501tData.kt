package com.example.data

import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.ShortNote
import com.example.model.StudyTopic
import com.example.model.StudyUnit
import com.example.model.Subject
import com.example.model.TopicPriority
import com.example.model.TopicSection

object SubjectBp501tData {
    val subject = Subject(
        code = "BP501T",
        title = "Medicinal Chemistry II",
        shortTitle = "Med Chem II",
        subtitle = "Antihistaminics, Anti-neoplastics, CVS Drugs, Steroids & Antidiabetics",
        accentColorHex = 0xFF6366F1,
        units = listOf(unit1(), unit2(), unit3(), unit4(), unit5())
    )

    private fun unit1() = StudyUnit(
        subjectCode = "BP501T",
        unitNumber = 1,
        title = "Antihistaminic Agents & Anti-neoplastic Agents",
        hoursAllotted = 10,
        syllabusSummary = "Histamine receptors, H1/H2 antagonists, Proton Pump Inhibitors, Alkylating agents, Antimetabolites, Antibiotics, Plant products & Platinum complexes.",
        topics = listOf(
            StudyTopic(
                id = "bp501t_u1_t1",
                subjectCode = "BP501T",
                unitNumber = 1,
                title = "H1-Receptor Antagonists: Classification, SAR & Synthesis (Diphenhydramine, Promethazine)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Antihistaminics",
                sections = listOf(
                    TopicSection("Core Classification (1st & 2nd Generation)", listOf(
                        "Aminoalkyl ethers (Ethanolamines): Diphenhydramine*, Dimenhydrinate, Doxylamine, Clemastine.",
                        "Ethylenediamines: Tripelennamine, Mepyramine. Alkylamines: Chlorpheniramine*, Triprolidine.",
                        "Phenothiazines: Promethazine*, Trimeprazine. Piperazines: Cyclizine, Meclizine, Cetirizine* (2nd Gen).",
                        "2nd Generation non-sedating: Cetirizine, Loratadine, Fexofenadine, Astemizole (minimal CNS penetration due to zwitterionic/polar groups)."
                    )),
                    TopicSection("Structure-Activity Relationship (SAR) of H1 Antagonists", listOf(
                        "General pharmacophore: Ar1(Ar2)CH–X–(CH2)n–N(R1)(R2), where X = O, N, or C.",
                        "Diarylmethyl group (Ar1, Ar2): Essential for receptor affinity; one phenyl + one heteroaryl (e.g., 2-pyridyl) increases potency.",
                        "Spacer (X): O gives aminoalkyl ethers (sedative), N gives ethylenediamines, C gives alkylamines (less sedative, high potency).",
                        "Linker chain: 2-carbon ethylene chain (n = 2) is optimal for distance (4–5 Å) between ring and terminal amine.",
                        "Terminal amine: Tertiary dimethylamine or heterocyclic ring (pyrrolidine/piperidine) required; protonated at physiological pH."
                    )),
                    TopicSection("Synthesis Highlight (*)", listOf(
                        "Diphenhydramine: Diphenylmethane + Br2 -> Benzhydryl bromide + 2-Dimethylaminoethanol -> Diphenhydramine.",
                        "Promethazine: Phenothiazine + 1-chloro-2-dimethylaminopropane (NaNH2) -> Promethazine."
                    ))
                ),
                examTip = "Always draw the general pharmacophore Ar1-Ar2-X-C-C-N(R)2 first in 10M SAR questions, then explain each moiety systematically."
            ),
            StudyTopic(
                id = "bp501t_u1_t2",
                subjectCode = "BP501T",
                unitNumber = 1,
                title = "H2-Antagonists & Gastric Proton Pump Inhibitors (Cimetidine, Ranitidine, Omeprazole)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit I • Gastric Acid Suppressants",
                sections = listOf(
                    TopicSection("H2-Receptor Antagonists", listOf(
                        "Cimetidine (imidazole ring + cyanoguanidine polar tail): Inhibits CYP450 and causes anti-androgenic side effects.",
                        "Ranitidine (furan ring + dimethylaminomethyl + nitroethenediamine tail): 5–10x more potent than cimetidine, fewer drug interactions.",
                        "Famotidine (thiazole ring + guanidino substituent): Most potent classical H2 blocker."
                    )),
                    TopicSection("Proton Pump Inhibitors (PPIs)", listOf(
                        "Irreversible H+/K+-ATPase inhibitors in gastric parietal cells: Omeprazole*, Lansoprazole, Rabeprazole, Pantoprazole.",
                        "Mechanism: Acid-activated prodrugs converting to cyclic sulfenamide, forming covalent disulfide bond with Cys813 of H+/K+-ATPase."
                    ))
                ),
                examTip = "Compare Cimetidine vs Ranitidine ring/polar tail bioisosterism for 5M answers."
            ),
            StudyTopic(
                id = "bp501t_u1_t3",
                subjectCode = "BP501T",
                unitNumber = 1,
                title = "Alkylating Agents in Cancer Chemotherapy (Mechlorethamine, Cyclophosphamide, Chlorambucil)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Anti-neoplastic Agents",
                sections = listOf(
                    TopicSection("Mechanism of Nitrogen Mustards", listOf(
                        "Intramolecular cyclization forms reactive aziridinium ion (immonium ion), which alkylates N-7 of guanine in DNA.",
                        "Bifunctional agents cross-link complementary DNA strands, arresting replication and inducing apoptosis."
                    )),
                    TopicSection("Key Drugs & Prodrugs", listOf(
                        "Mechlorethamine*: Prototype aliphatic mustard (rapid vesicant, IV use).",
                        "Cyclophosphamide*: Prodrug activated by hepatic CYP450 to 4-hydroxycyclophosphamide -> aldophosphamide -> phosphoramide mustard + acrolein (causes hemorrhagic cystitis, prevented by Mesna).",
                        "Chlorambucil, Melphalan, Busulfan (alkyl sulfonate), Carmustine & Lomustine (nitrosoureas, cross BBB)."
                    ))
                ),
                examTip = "Write the complete bioactivation pathway of Cyclophosphamide and mention Mesna for acrolein toxicity."
            ),
            StudyTopic(
                id = "bp501t_u1_t4",
                subjectCode = "BP501T",
                unitNumber = 1,
                title = "Antimetabolites, Cytotoxic Antibiotics, Plant Products & Cisplatin",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit I • Anti-neoplastics",
                sections = listOf(
                    TopicSection("Antimetabolites", listOf(
                        "Folate antagonist: Methotrexate (inhibits DHFR; rescue with Leucovorin).",
                        "Purine antagonists: 6-Mercaptopurine*, Azathioprine, 6-Thioguanine.",
                        "Pyrimidine antagonists: 5-Fluorouracil (inhibits thymidylate synthase), Cytarabine."
                    )),
                    TopicSection("Antibiotics, Plant Products & Miscellaneous", listOf(
                        "Cytotoxic antibiotics: Doxorubicin, Daunorubicin (DNA intercalators), Bleomycin (free radical DNA cleavage), Dactinomycin.",
                        "Plant products: Vincristine & Vinblastine (bind tubulin, inhibit mitotic spindle), Etoposide (Topoisomerase II inhibitor), Paclitaxel.",
                        "Cisplatin: Cis-diamminedichloroplatinum(II) forms intrastrand GG DNA adducts; trans isomer is inactive."
                    ))
                ),
                examTip = "Highlight why Cisplatin works while Transplatin is inactive (geometry for N7-guanine intrastrand cross-linking)."
            ),
            StudyTopic(
                id = "bp501t_u1_t5",
                subjectCode = "BP501T",
                unitNumber = 1,
                title = "Histamine Biosynthesis, Receptors & Prokinetic Antihistaminic Trivia",
                priority = TopicPriority.EXTRA,
                rguhsFrequency = "Asked 2x in RGUHS MCQs/2M",
                syllabusCoverage = "Unit I • Fundamentals",
                sections = listOf(
                    TopicSection("Histamine Chemistry & Receptors", listOf(
                        "Synthesized from L-histidine via histidine decarboxylase; stored in mast cells and basophils.",
                        "H1 (Gq: smooth muscle contraction, allergy), H2 (Gs: gastric acid secretion), H3 (Gi: presynaptic autoreceptor), H4 (immune chemotaxis)."
                    ))
                ),
                examTip = "Great 2-mark backup: remember L-histidine -> Histamine via pyridoxal-5'-phosphate dependent decarboxylase."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp501t_u1_10m1", "BP501T", 1, 10, "Classify H1-receptor antagonists with chemical structures. Discuss the detailed SAR of H1 antihistaminics and write the synthesis of Diphenhydramine and Promethazine.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Define H1 antagonists and classify into 6 chemical classes with 2 drug structures each.",
                "Draw general pharmacophore and explain SAR of aryl rings, X-atom (O/N/C), ethylene linker, and terminal amine.",
                "Write stepwise reaction scheme for Diphenhydramine (from diphenylmethane) and Promethazine."
            )),
            ExamQuestion("bp501t_u1_10m2", "BP501T", 1, 10, "Classify anti-neoplastic agents with examples. Explain the mechanism, SAR, and metabolism of Nitrogen Mustards and write the synthesis of Mechlorethamine and 6-Mercaptopurine.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2022, 2024", listOf(
                "Classify anti-neoplastic drugs (Alkylating agents, Antimetabolites, Antibiotics, Plant alkaloids, Miscellaneous).",
                "Detail aziridinium ion DNA N7-guanine alkylation and Cyclophosphamide bioactivation.",
                "Provide synthesis of Mechlorethamine (diethanolamine + SOCl2) and 6-Mercaptopurine."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp501t_u1_5m1", "BP501T", 1, 5, "Write a note on H2-receptor antagonists and Proton Pump Inhibitors with structures and MOA of Omeprazole.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "Contrast Cimetidine, Ranitidine, Famotidine structures.",
                "Draw Omeprazole structure and acid-catalyzed sulfenamide rearrangement inhibiting H+/K+-ATPase."
            )),
            ExamQuestion("bp501t_u1_5m2", "BP501T", 1, 5, "Discuss Antimetabolites used in cancer therapy with emphasis on Methotrexate and 5-Fluorouracil.", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Explain DHFR inhibition by Methotrexate and thymidylate synthase inhibition by 5-FU (FdUMP).",
                "Mention Leucovorin rescue and synthesis of 6-Mercaptopurine."
            )),
            ExamQuestion("bp501t_u1_5m3", "BP501T", 1, 5, "Explain the chemistry, mechanism of action, and clinical significance of Cisplatin and Vinca alkaloids.", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "Draw Cisplatin vs Transplatin and intrastrand N7-G crosslink.",
                "Summarize Vincristine/Vinblastine tubulin polymerization arrest."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp501t_u1_2m1", "BP501T", 1, 2, "Why do 2nd generation antihistaminics like Cetirizine cause minimal sedation?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Zwitterionic / polar carboxylate group reduces lipophilicity and prevents Blood-Brain Barrier crossing; P-gp efflux."
            )),
            ExamQuestion("bp501t_u1_2m2", "BP501T", 1, 2, "What is the role of Mesna with Cyclophosphamide?", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2024", listOf(
                "Mesna (2-mercaptoethanesulfonate) neutralizes toxic acrolein metabolite in bladder to prevent hemorrhagic cystitis."
            )),
            ExamQuestion("bp501t_u1_2m3", "BP501T", 1, 2, "Draw the structure and write the MOA of 5-Fluorouracil.", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Fluorine at C-5 of uracil; metabolized to FdUMP which irreversibly inhibits thymidylate synthase."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp501t_u1_sn1", "Bioisosterism in Cimetidine to Ranitidine", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Replacing imidazole ring (CYP inhibitor) with furan ring + dimethylaminomethyl chain.",
                "Replacing cyanoguanidine with nitroethenediamine reduces anti-androgenic adverse effects."
            )),
            ShortNote("bp501t_u1_sn2", "Second-Generation H1 Blockers", TopicPriority.MODERATE, "RGUHS 2022", listOf(
                "Cetirizine (active metabolite of hydroxyzine), Loratadine, Fexofenadine (active metabolite of terfenadine).",
                "Selective peripheral H1 antagonism without antimuscarinic or sedative CNS effects."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp501t_u1_q1", "BP501T", 1, "Which reactive intermediate is formed by nitrogen mustards before alkylating DNA?", listOf("Carbonium ion", "Aziridinium ion", "Sulfenamide", "Nitrenium ion"), 1, "Nitrogen mustards undergo intramolecular nucleophilic attack to form a strained 3-membered aziridinium ring."),
            McqQuestion("bp501t_u1_q2", "BP501T", 1, "Omeprazole undergoes acid-catalyzed activation in parietal cells to form:", listOf("Cyclic sulfenamide", "Phosphoramide mustard", "Thiazole dimer", "Quinone imine"), 0, "Acidic pH in canaliculi converts omeprazole into a tetracyclic sulfenamide that binds Cys813."),
            McqQuestion("bp501t_u1_q3", "BP501T", 1, "Which heterocyclic ring is present in Ranitidine?", listOf("Imidazole", "Thiazole", "Furan", "Pyridine"), 2, "Ranitidine contains a 2,5-disubstituted furan ring, whereas cimetidine has imidazole and famotidine has thiazole."),
            McqQuestion("bp501t_u1_q4", "BP501T", 1, "In H1-antagonist SAR, what is the optimal carbon spacer length between X and the terminal nitrogen?", listOf("1 carbon", "2 carbons", "4 carbons", "5 carbons"), 1, "A 2-carbon ethylene bridge provides the 4–5 Å distance required for H1 receptor binding."),
            McqQuestion("bp501t_u1_q5", "BP501T", 1, "Which antineoplastic drug is rescued by Leucovorin (folinic acid)?", listOf("Busulfan", "Methotrexate", "Cisplatin", "Doxorubicin"), 1, "Leucovorin bypasses DHFR inhibition caused by high-dose methotrexate.")
        ),
        quickRevisionNotes = listOf(
            "H1 SAR: Ar1-Ar2-CH-X-CH2-CH2-NR2 -> Diarylmethyl + 2C linker + 3° amine.",
            "Cimetidine (Imidazole, CYP inhibitor) -> Ranitidine (Furan, safer) -> Famotidine (Thiazole, potent).",
            "PPIs (Omeprazole) = Prodrugs -> Sulfenamide -> covalent S-S bond with H+/K+-ATPase.",
            "Cyclophosphamide -> 4-OH-CP -> Phosphoramide mustard (active) + Acrolein (cystitis -> Mesna).",
            "Cisplatin = cis isomer active (N7-G intrastrand crosslink); trans isomer inactive."
        )
    )

    private fun unit2() = StudyUnit(
        subjectCode = "BP501T",
        unitNumber = 2,
        title = "Anti-anginal, Antiarrhythmic, Antihyperlipidemic & Coagulants",
        hoursAllotted = 10,
        syllabusSummary = "Organic nitrates, Calcium channel blockers, Anti-arrhythmic classes, Antihyperlipidemic statins/fibrates, Coagulants & Anticoagulants.",
        topics = listOf(
            StudyTopic(
                id = "bp501t_u2_t1",
                subjectCode = "BP501T",
                unitNumber = 2,
                title = "Anti-anginal Drugs: Organic Nitrates & Calcium Channel Blockers (Isosorbide dinitrate*, Nifedipine)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Anti-anginal Agents",
                sections = listOf(
                    TopicSection("Vasodilators (Organic Nitrates)", listOf(
                        "Amyl nitrite, Nitroglycerin (glyceryl trinitrate), Pentaerythritol tetranitrate, Isosorbide dinitrate*.",
                        "MOA: Denitration releases Nitric Oxide (NO) -> activates guanylyl cyclase -> increases cGMP -> dephosphorylates myosin light chain -> venodilation."
                    )),
                    TopicSection("Calcium Channel Blockers (CCBs) & SAR of 1,4-Dihydropyridines", listOf(
                        "1,4-Dihydropyridines (DHPs): Nifedipine, Amlodipine, Felodipine, Nicardipine.",
                        "Phenylalkylamines: Verapamil. Benzothiazepines: Diltiazem.",
                        "DHP SAR: 1,4-DHP ring with unsubstituted NH is essential; C-4 aryl ring (ortho/meta electron-withdrawing NO2/Cl) maximizes potency; C-3 & C-5 ester groups required."
                    ))
                ),
                examTip = "Draw the numbered 1,4-DHP core for Nifedipine/Amlodipine SAR—RGUHS awards direct marks for position-wise SAR."
            ),
            StudyTopic(
                id = "bp501t_u2_t2",
                subjectCode = "BP501T",
                unitNumber = 2,
                title = "Anti-arrhythmic Agents & Cardiac Glycosides (Quinidine, Procainamide, Lidocaine, Digoxin)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit II • Anti-arrhythmics",
                sections = listOf(
                    TopicSection("Vaughan-Williams Classification", listOf(
                        "Class I (Na+ channel blockers): Ia (Quinidine, Procainamide, Disopyramide), Ib (Lignocaine, Phenytoin, Tocainide), Ic (Flecainide, Lorcainide).",
                        "Class II (Beta blockers): Propranolol, Esmolol. Class III (K+ channel blockers): Amiodarone, Sotalol.",
                        "Class IV (CCBs): Verapamil, Diltiazem. CHF Inotrope: Digoxin (inhibits Na+/K+-ATPase)."
                    ))
                ),
                examTip = "Note why Procainamide (amide) is preferred over Procaine (ester): longer half-life and resistant to plasma esterases."
            ),
            StudyTopic(
                id = "bp501t_u2_t3",
                subjectCode = "BP501T",
                unitNumber = 2,
                title = "Anti-hyperlipidemic Agents (Statins, Fibrates & Bile Acid Sequestrants)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit II • Anti-hyperlipidemics",
                sections = listOf(
                    TopicSection("HMG-CoA Reductase Inhibitors (Statins)", listOf(
                        "Lovastatin, Simvastatin (lactone prodrugs), Atorvastatin, Rosuvastatin (active dihydroxyheptanoic acid moiety).",
                        "3,5-Dihydroxyheptanoic acid chain mimics HMG-CoA intermediate."
                    )),
                    TopicSection("Fibrates & Others", listOf(
                        "Clofibrate, Gemfibrozil, Fenofibrate (PPAR-alpha agonists -> activate lipoprotein lipase -> lower triglycerides).",
                        "Cholestyramine & Colestipol (bile acid sequestrants), Niacin."
                    ))
                ),
                examTip = "Remember the HMG-CoA-like pharmacophore in statins (beta-hydroxy-delta-lactone)."
            ),
            StudyTopic(
                id = "bp501t_u2_t4",
                subjectCode = "BP501T",
                unitNumber = 2,
                title = "Coagulants & Anticoagulants (Warfarin*, Heparin, Menadione, Clopidogrel)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Hematological Drugs",
                sections = listOf(
                    TopicSection("Anticoagulants", listOf(
                        "Parenteral: Heparin (sulfated mucopolysaccharide activating Antithrombin III).",
                        "Oral (Vitamin K epoxide reductase inhibitors): Warfarin*, Dicumarol, Anisindione. S-warfarin is 3–5x more potent than R-warfarin.",
                        "Antiplatelets: Aspirin, Clopidogrel (P2Y12 ADP receptor blocker)."
                    )),
                    TopicSection("Coagulants & Synthesis of Warfarin*", listOf(
                        "Menadione (Vit K3), Acetomenadione, Protamine sulfate (heparin antidote).",
                        "Warfarin synthesis: 4-Hydroxycoumarin + Benzylideneacetone (Michael addition) -> Warfarin."
                    ))
                ),
                examTip = "Synthesis of Warfarin by Michael addition of 4-hydroxycoumarin to benzylideneacetone is a classic 5M question."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp501t_u2_10m1", "BP501T", 2, 10, "Classify Anti-anginal drugs with examples and structures. Discuss the SAR of 1,4-Dihydropyridines and write the synthesis of Isosorbide dinitrate.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2024", listOf(
                "Classify vasodilators (organic nitrates) and CCBs (DHPs, phenylalkylamines, benzothiazepines).",
                "Explain NO/cGMP vasodilation and detailed 1,4-DHP SAR.",
                "Write synthesis of Isosorbide dinitrate from D-sorbitol -> isosorbide + HNO3/H2SO4."
            )),
            ExamQuestion("bp501t_u2_10m2", "BP501T", 2, 10, "Classify Anti-arrhythmic agents with chemical structures. Discuss the chemistry and MOA of Class I agents and Anti-hyperlipidemic Statins.", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "List Classes I–IV with representative structures.",
                "Explain statin lactone ring opening to active beta-hydroxy acid inhibiting HMG-CoA reductase."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp501t_u2_5m1", "BP501T", 2, 5, "Classify Anticoagulants with examples and write the synthesis and mechanism of action of Warfarin.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "4-Hydroxycoumarin + Benzylideneacetone -> Warfarin.",
                "Inhibition of Vitamin K epoxide reductase blocking factors II, VII, IX, X."
            )),
            ExamQuestion("bp501t_u2_5m2", "BP501T", 2, 5, "Write a note on Anti-hyperlipidemic drugs focusing on Statins and Fibrates.", TopicPriority.IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Draw Lovastatin & Clofibrate structures and explain their distinct lipid-lowering targets."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp501t_u2_2m1", "BP501T", 2, 2, "Write the structure and use of Nitroglycerin (Glyceryl trinitrate).", TopicPriority.VERY_IMPORTANT, "RGUHS 2022, 2024", listOf(
                "Propane-1,2,3-triyl trinitrate; acute angina relief via rapid NO release."
            )),
            ExamQuestion("bp501t_u2_2m2", "BP501T", 2, 2, "Name the antidote for Heparin and Warfarin toxicity.", TopicPriority.IMPORTANT, "RGUHS 2020", listOf(
                "Heparin -> Protamine sulfate; Warfarin -> Vitamin K1 (Phytonadione)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp501t_u2_sn1", "SAR of 1,4-Dihydropyridine CCBs", TopicPriority.VERY_IMPORTANT, "RGUHS 2022", listOf(
                "Unsubstituted N-1 and C-4 aryl ring (ortho/meta EWG) essential.",
                "C-3 and C-5 alkyl esters (asymmetric esters like Amlodipine give longer half-life)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp501t_u2_q1", "BP501T", 2, "Warfarin is synthesized by Michael addition between benzylideneacetone and:", listOf("Salicylic acid", "4-Hydroxycoumarin", "Phthalic anhydride", "Resorcinol"), 1, "4-Hydroxycoumarin undergoes nucleophilic Michael addition to benzylideneacetone."),
            McqQuestion("bp501t_u2_q2", "BP501T", 2, "Which statin is administered as an active open-chain hydroxy acid rather than a lactone prodrug?", listOf("Lovastatin", "Simvastatin", "Atorvastatin", "Mevastatin"), 2, "Atorvastatin and Rosuvastatin are already in their active dihydroxyheptanoic acid form."),
            McqQuestion("bp501t_u2_q3", "BP501T", 2, "Amiodarone belongs to which class of anti-arrhythmic drugs?", listOf("Class Ia", "Class Ib", "Class III", "Class IV"), 2, "Amiodarone prolongs repolarization via potassium channel blockade (Class III).")
        ),
        quickRevisionNotes = listOf(
            "Organic nitrates -> NO -> cGMP -> venodilation (preload reduction).",
            "1,4-DHP CCBs: Nifedipine (short), Amlodipine (long acting, basic aminoethoxy side chain).",
            "Warfarin = 4-hydroxycoumarin + benzylideneacetone; S-isomer more potent.",
            "Fibrates (Clofibrate, Gemfibrozil) = PPAR-alpha agonists for hypertriglyceridemia."
        )
    )

    private fun unit3() = StudyUnit(
        subjectCode = "BP501T",
        unitNumber = 3,
        title = "Anti-hypertensive Agents & Diuretics",
        hoursAllotted = 10,
        syllabusSummary = "ACE inhibitors, ARBs, Vasodilators, Central sympatholytics, Carbonic anhydrase inhibitors, Thiazides, Loop & K+-sparing diuretics.",
        topics = listOf(
            StudyTopic(
                id = "bp501t_u3_t1",
                subjectCode = "BP501T",
                unitNumber = 3,
                title = "ACE Inhibitors & Angiotensin Receptor Blockers (Captopril, Enalapril, Losartan)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • Anti-hypertensives",
                sections = listOf(
                    TopicSection("Chemistry & SAR of ACE Inhibitors", listOf(
                        "Zinc-binding group is crucial: Sulfhydryl (Captopril — causes skin rash & dysgeusia), Carboxylate (Enalaprilat, Lisinopril), Phosphinate (Fosinopril).",
                        "Enalapril is an ethyl ester prodrug converted by hepatic esterases to active Enalaprilat.",
                        "L-Proline (or bicyclic mimic in Ramipril) C-terminal carboxylate binds positively charged Arg residue of ACE."
                    )),
                    TopicSection("Angiotensin II (AT1) Receptor Antagonists", listOf(
                        "Losartan, Valsartan, Telmisartan: Biphenyl tetrazole scaffold mimics carboxylate without causing bradykinin-induced dry cough."
                    ))
                ),
                examTip = "Highlight the 3 Zn2+-binding groups (SH, COOH, PO2-) and why Enalapril is a prodrug!"
            ),
            StudyTopic(
                id = "bp501t_u3_t2",
                subjectCode = "BP501T",
                unitNumber = 3,
                title = "Central & Peripheral Anti-hypertensives (Methyldopa*, Clonidine, Reserpine, Minoxidil)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit III • Anti-hypertensives",
                sections = listOf(
                    TopicSection("Key Drugs", listOf(
                        "Methyldopa*: Prodrug converted to alpha-methylnorepinephrine (central alpha-2 agonist); safe in pregnancy.",
                        "Clonidine: Imidazoline derivative (central alpha-2 agonist; rebound hypertension on sudden stop).",
                        "Minoxidil & Diazoxide: K+-ATP channel openers; Hydralazine: direct arteriolar vasodilator."
                    ))
                ),
                examTip = "Methyldopa synthesis from vanillin or 4-hydroxy-3-methoxyphenylacetone is occasionally asked."
            ),
            StudyTopic(
                id = "bp501t_u3_t3",
                subjectCode = "BP501T",
                unitNumber = 3,
                title = "Diuretics: Carbonic Anhydrase Inhibitors, Thiazides & Loop Diuretics (Acetazolamide*, Chlorothiazide*, Furosemide*)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • Diuretics",
                sections = listOf(
                    TopicSection("Carbonic Anhydrase Inhibitors (Acetazolamide*)", listOf(
                        "Requires unsubstituted primary sulfonamide (–SO2NH2) group; acts in PCT.",
                        "Synthesis: 2-Amino-5-mercapto-1,3,4-thiadiazole -> acetylation -> Cl2 oxidation -> NH3 -> Acetazolamide."
                    )),
                    TopicSection("Thiazide Diuretics SAR & Synthesis (Chlorothiazide*)", listOf(
                        "Act on DCT (Na+/Cl- symporter): Chlorothiazide*, Hydrochlorothiazide, Chlorthalidone.",
                        "SAR: C-7 sulfamoyl (–SO2NH2) essential; C-6 EWG (Cl or CF3) essential; saturation of 3,4-double bond increases potency 10x (Hydrochlorothiazide)."
                    )),
                    TopicSection("Loop / High-Ceiling Diuretics (Furosemide*, Bumetanide)", listOf(
                        "Inhibit NKCC2 cotransporter in thick ascending Loop of Henle.",
                        "Synthesis of Furosemide*: 2,4-Dichlorobenzoic acid -> chlorosulfonation -> NH3 -> reaction with furfurylamine -> Furosemide."
                    ))
                ),
                examTip = "Furosemide* & Acetazolamide* syntheses + Thiazide SAR are among the highest-scoring questions in BP501T!"
            ),
            StudyTopic(
                id = "bp501t_u3_t4",
                subjectCode = "BP501T",
                unitNumber = 3,
                title = "Potassium-Sparing & Osmotic Diuretics (Spironolactone, Triamterene, Amiloride, Mannitol)",
                priority = TopicPriority.MODERATE,
                rguhsFrequency = "Asked 4x in RGUHS (2020–2023)",
                syllabusCoverage = "Unit III • Diuretics",
                sections = listOf(
                    TopicSection("Types & Mechanism", listOf(
                        "Aldosterone antagonist: Spironolactone (steroidal 17-spirolactone; metabolized to active canrenone).",
                        "ENaC blockers: Amiloride (pyrazine ring), Triamterene (pteridine ring).",
                        "Osmotic diuretic: Mannitol (inert hexahydric alcohol)."
                    ))
                ),
                examTip = "Remember Spironolactone's active metabolite Canrenone and gynecomastia adverse effect."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp501t_u3_10m1", "BP501T", 3, 10, "Classify Diuretics with chemical structures. Discuss the SAR of Thiazide diuretics and write the synthesis of Acetazolamide and Furosemide.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Classify CA inhibitors, Thiazides, Loop, K+-sparing, and Osmotic diuretics with structures.",
                "Detail position-wise SAR of benzothiadiazines (C-6 EWG, C-7 SO2NH2, C-3/C-4 saturation).",
                "Write full synthesis of Acetazolamide and Furosemide."
            )),
            ExamQuestion("bp501t_u3_10m2", "BP501T", 3, 10, "Classify Anti-hypertensive drugs with structures. Explain the chemistry, SAR, and MOA of ACE inhibitors (Captopril, Enalapril) and AT1 blockers.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Classify ACEIs, ARBs, Beta blockers, CCBs, Vasodilators, Central alpha-2 agonists.",
                "Show Zn2+ coordination in ACE active site and Enalapril prodrug activation."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp501t_u3_5m1", "BP501T", 3, 5, "Write the synthesis and SAR of Chlorothiazide and Hydrochlorothiazide.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022", listOf(
                "3-Chloroaniline -> disulfonylation -> amination -> cyclization with formic acid (Chlorothiazide) / formaldehyde (HCTZ)."
            )),
            ExamQuestion("bp501t_u3_5m2", "BP501T", 3, 5, "Write a note on Potassium-sparing diuretics with structures of Spironolactone and Amiloride.", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "Differentiate aldosterone antagonism vs direct ENaC channel blockade."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp501t_u3_2m1", "BP501T", 3, 2, "Why is Enalapril administered as an ethyl ester prodrug?", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Enalaprilat (dicarboxylate) has poor oral bioavailability; esterification improves GI absorption and converts back to Enalaprilat in liver."
            )),
            ExamQuestion("bp501t_u3_2m2", "BP501T", 3, 2, "What is the structural difference between Chlorothiazide and Hydrochlorothiazide?", TopicPriority.IMPORTANT, "RGUHS 2024", listOf(
                "Saturation of the C3–C4 double bond in Hydrochlorothiazide increases diuretic potency 10-fold."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp501t_u3_sn1", "Sulfonamide Requirement in Diuretics", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Primary –SO2NH2 must be unsubstituted for CA inhibition (Acetazolamide) and thiazides.",
                "Loop diuretics (Furosemide) retain –SO2NH2 at C-5 meta to carboxylic acid."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp501t_u3_q1", "BP501T", 3, "Which functional group in Captopril coordinates with the Zn2+ ion of ACE?", listOf("Carboxylate", "Sulfhydryl (–SH)", "Phosphinate", "Amide"), 1, "Captopril uses a thiol (–SH) group to chelate Zn2+, causing side effects like metallic taste and rash."),
            McqQuestion("bp501t_u3_q2", "BP501T", 3, "Furosemide is a derivative of which parent acid?", listOf("Benzoic acid", "Anthranilic acid (5-sulfamoyl)", "Salicylic acid", "Nicotinic acid"), 1, "Furosemide is a 5-sulfamoyl anthranilic acid derivative."),
            McqQuestion("bp501t_u3_q3", "BP501T", 3, "Saturation of which bond increases thiazide potency tenfold?", listOf("C1–C2", "C3–C4", "C5–C6", "C7–C8"), 1, "Reducing the 3,4-imine double bond gives Hydrochlorothiazide with 10x higher potency.")
        ),
        quickRevisionNotes = listOf(
            "ACEIs: Captopril (-SH), Enalapril (prodrug -> Enalaprilat), Lisinopril (active dicarboxylate).",
            "Thiazide SAR: C6-Cl/CF3 + C7-SO2NH2 + saturated C3-C4 = max potency.",
            "Acetazolamide (CA inhibitor, PCT) | Furosemide (Loop, NKCC2) | HCTZ (DCT, Na+/Cl-).",
            "Spironolactone = steroidal aldosterone antagonist -> Canrenone."
        )
    )

    private fun unit4() = StudyUnit(
        subjectCode = "BP501T",
        unitNumber = 4,
        title = "Steroids & Drugs Acting on Endocrine System",
        hoursAllotted = 10,
        syllabusSummary = "Nomenclature & stereochemistry of steroids, Sex hormones (Testosterone, Estrogens, Progestins), Oral contraceptives, Corticosteroids, Thyroid & Antithyroid drugs.",
        topics = listOf(
            StudyTopic(
                id = "bp501t_u4_t1",
                subjectCode = "BP501T",
                unitNumber = 4,
                title = "Stereochemistry & Nomenclature of Steroids (Gonane, Estrane, Androstane, Pregnane)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Steroid Chemistry",
                sections = listOf(
                    TopicSection("Steroid Skeleton & Numbering", listOf(
                        "Cyclopentanoperhydrophenanthrene nucleus (Rings A, B, C, D) numbered C-1 to C-17; angular methyls C-18 (at C-13) and C-19 (at C-10).",
                        "Parent hydrocarbons: Gonane (17C), Estrane (18C, estrogens), Androstane (19C, androgens), Pregnane (21C, progestins/corticoids), Cholestane (27C)."
                    )),
                    TopicSection("Stereochemistry (Alpha vs Beta)", listOf(
                        "Beta (solid wedge): Above plane (same side as C-18 & C-19 methyls). Alpha (dashed): Below plane.",
                        "Natural hormones have trans-anti-trans-anti-trans ring junctions (5alpha-series = A/B trans; bile acids = 5beta, A/B cis)."
                    ))
                ),
                examTip = "Draw the 17-carbon ring numbering clearly—it's almost guaranteed as a 5M question."
            ),
            StudyTopic(
                id = "bp501t_u4_t2",
                subjectCode = "BP501T",
                unitNumber = 4,
                title = "Sex Hormones & Oral Contraceptives (Testosterone, Estradiol, Progesterone, Mifepristone)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit IV • Sex Hormones",
                sections = listOf(
                    TopicSection("Androgens, Estrogens & Progestins", listOf(
                        "Testosterone (4-en-3-one, 17beta-OH); Nandrolone & Oxandrolone (anabolic steroids); Sildenafil (PDE-5 inhibitor for ED).",
                        "Estradiol (aromatic A-ring, 3-phenolic OH); Diethylstilbestrol* (non-steroidal synthetic estrogen); Tamoxifen & Clomiphene (SERMs).",
                        "Progesterone, Norethindrone, Levonorgestrel (17alpha-ethynyl group confers oral activity); Mifepristone (antiprogestin)."
                    ))
                ),
                examTip = "Explain why 17alpha-ethynyl substitution (Ethinylestradiol, Norethindrone) makes steroids orally active (blocks hepatic 17-OH oxidation)."
            ),
            StudyTopic(
                id = "bp501t_u4_t3",
                subjectCode = "BP501T",
                unitNumber = 4,
                title = "Corticosteroids: Glucocorticoids & Mineralocorticoids (Hydrocortisone, Prednisolone, Dexamethasone)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit IV • Corticosteroids",
                sections = listOf(
                    TopicSection("SAR of Corticosteroids", listOf(
                        "Essential for activity: 4-en-3-one in Ring A, 11beta-OH (cortisone is prodrug reduced to cortisol), 17alpha,21-dihydroxy-20-one side chain.",
                        "C1=C2 double bond (Prednisolone): Increases glucocorticoid activity 4x & decreases salt retention.",
                        "9alpha-Fluoro + 16alpha-methyl (Dexamethasone) or 16beta-methyl (Betamethasone): Eliminates mineralocorticoid activity while boosting anti-inflammatory potency 25–30x."
                    ))
                ),
                examTip = "Compare Cortisol -> Prednisolone -> Dexamethasone structural modifications for easy full marks!"
            ),
            StudyTopic(
                id = "bp501t_u4_t4",
                subjectCode = "BP501T",
                unitNumber = 4,
                title = "Thyroid & Antithyroid Drugs (Levothyroxine, Propylthiouracil, Methimazole)",
                priority = TopicPriority.MODERATE,
                rguhsFrequency = "Asked 4x in RGUHS (2020–2023)",
                syllabusCoverage = "Unit IV • Thyroid Agents",
                sections = listOf(
                    TopicSection("Thyroid & Thioamide Antithyroids", listOf(
                        "L-Thyroxine (T4) & Liothyronine (T3): Diphenyl ether iodinated tyrosine derivatives.",
                        "Propylthiouracil & Methimazole / Carbimazole: Thioamide group inhibits thyroid peroxidase (TPO); PTU also inhibits peripheral T4->T3 deiodination."
                    ))
                ),
                examTip = "Note Carbimazole is a prodrug converted to Methimazole."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp501t_u4_10m1", "BP501T", 4, 10, "Discuss the nomenclature, numbering, and stereochemistry of steroids. Classify Corticosteroids and explain their SAR with structures.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Draw cyclopentanoperhydrophenanthrene skeleton with C1–C19 numbering and Gonane/Estrane/Androstane/Pregnane.",
                "Explain alpha/beta configuration and trans-anti-trans stereochemistry.",
                "Explain Corticosteroid SAR (C1=C2, 9alpha-F, 11beta-OH, 16-CH3)."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp501t_u4_5m1", "BP501T", 4, 5, "Write the nomenclature and stereochemistry of steroidal nucleus.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Number C1–C17 + C18/C19/C20/C21 and distinguish 5alpha vs 5beta A/B ring fusion."
            )),
            ExamQuestion("bp501t_u4_5m2", "BP501T", 4, 5, "Write a note on Oral Contraceptives and SERMs (Tamoxifen, Diethylstilbestrol).", TopicPriority.IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Explain estrogen + progestin combinations, 17alpha-ethynyl stabilization, and synthesis of Diethylstilbestrol."
            )),
            ExamQuestion("bp501t_u4_5m3", "BP501T", 4, 5, "Classify Antithyroid agents with structures and mechanism of action.", TopicPriority.MODERATE, "RGUHS 2020, 2022", listOf(
                "Draw Propylthiouracil and Methimazole; explain TPO inhibition."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp501t_u4_2m1", "BP501T", 4, 2, "What is the structural significance of the 17alpha-ethynyl group in Ethinylestradiol?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Prevents rapid hepatic oxidation of 17beta-OH group, enabling effective oral bioavailability."
            )),
            ExamQuestion("bp501t_u4_2m2", "BP501T", 4, 2, "Draw the structure and write the use of Sildenafil.", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "Pyrazolopyrimidinone PDE-5 inhibitor used in erectile dysfunction and pulmonary hypertension."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp501t_u4_sn1", "Cortisol to Dexamethasone SAR Evolution", TopicPriority.VERY_IMPORTANT, "RGUHS 2023", listOf(
                "C1=C2 dehydrogenation -> Prednisolone (4x potency).",
                "9alpha-F + 16alpha-CH3 -> Dexamethasone (30x potency, zero Na+ retention)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp501t_u4_q1", "BP501T", 4, "How many carbons are present in the parent steroid skeleton Androstane?", listOf("17", "18", "19", "21"), 2, "Gonane has 17C, Estrane has 18C, Androstane has 19C, and Pregnane has 21C."),
            McqQuestion("bp501t_u4_q2", "BP501T", 4, "Which steroid ring is aromatic in Estradiol?", listOf("Ring A", "Ring B", "Ring C", "Ring D"), 0, "Estrogens feature a phenolic aromatic Ring A and lack the C-19 angular methyl group."),
            McqQuestion("bp501t_u4_q3", "BP501T", 4, "In Dexamethasone, which substituent eliminates mineralocorticoid salt retention introduced by 9alpha-fluorination?", listOf("6alpha-methyl", "16alpha-methyl", "C1=C2 bond", "21-acetate"), 1, "16alpha-methyl (Dexamethasone) or 16beta-methyl (Betamethasone) abolishes mineralocorticoid activity.")
        ),
        quickRevisionNotes = listOf(
            "Steroid carbons: Gonane 17C | Estrane 18C | Androstane 19C | Pregnane 21C.",
            "Natural steroids: 5alpha = A/B trans; Bile acids = 5beta = A/B cis.",
            "11beta-OH essential for glucocorticoid action; C1=C2 + 9alpha-F + 16-Me = Dexamethasone.",
            "Propylthiouracil blocks TPO + peripheral T4->T3 conversion."
        )
    )

    private fun unit5() = StudyUnit(
        subjectCode = "BP501T",
        unitNumber = 5,
        title = "Antidiabetic Agents & Local Anesthetics",
        hoursAllotted = 10,
        syllabusSummary = "Insulin preparations, Sulfonylureas (Tolbutamide*), Biguanides (Metformin), Thiazolidinediones, Alpha-glucosidase inhibitors; Ester & Amide Local Anesthetics SAR & synthesis.",
        topics = listOf(
            StudyTopic(
                id = "bp501t_u5_t1",
                subjectCode = "BP501T",
                unitNumber = 5,
                title = "Antidiabetic Agents: Insulin, Sulfonylureas (Tolbutamide*), Biguanides & TZDs",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Antidiabetics",
                sections = listOf(
                    TopicSection("Insulin Chemistry & Oral Hypoglycemics", listOf(
                        "Insulin: 51 amino acids (A chain 21 AA, B chain 30 AA) linked by 2 disulfide bonds; Lispro/Aspart (rapid), Glargine (long-acting).",
                        "1st Gen Sulfonylureas: Tolbutamide*, Chlorpropamide. 2nd Gen (more potent): Glibenclamide, Glipizide, Glimepiride.",
                        "MOA of Sulfonylureas: Block ATP-sensitive K+ (K_ATP) channels on pancreatic beta-cells -> depolarization -> Ca2+ influx -> insulin exocytosis.",
                        "Biguanides: Metformin (activates AMPK, suppresses hepatic gluconeogenesis, no hypoglycemia). TZDs: Pioglitazone, Rosiglitazone (PPAR-gamma agonists)."
                    )),
                    TopicSection("SAR of Sulfonylureas & Synthesis of Tolbutamide*", listOf(
                        "General structure: R1–Ph–SO2–NH–CO–NH–R2.",
                        "R1 lipophilic group (CH3 in tolbutamide, larger cycloaliphatic amide in glibenclamide) determines potency & duration.",
                        "R2 lipophilic chain (C3–C6 alkyl or cyclohexyl) essential; <3 or >12 carbons loses activity.",
                        "Synthesis of Tolbutamide*: p-Toluenesulfonamide + Ethyl chloroformate -> carbamate + n-Butylamine -> Tolbutamide (or p-toluenesulfonamide + n-butyl isocyanate)."
                    ))
                ),
                examTip = "Write Tolbutamide* synthesis via p-toluenesulfonamide + n-butyl isocyanate for crisp full marks."
            ),
            StudyTopic(
                id = "bp501t_u5_t2",
                subjectCode = "BP501T",
                unitNumber = 5,
                title = "Local Anesthetics: Classification, SAR & Synthesis (Benzocaine*, Procaine*, Dibucaine*)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Local Anesthetics",
                sections = listOf(
                    TopicSection("Pharmacophore & SAR (Löfgren Model)", listOf(
                        "Three essential domains: Lipophilic Aromatic Ring — Intermediate Linker (Ester or Amide, 6–9 Å) — Hydrophilic Tertiary Amine.",
                        "Lipophilic ring: Electron-donating groups (p-NH2 in procaine, p-NHC4H9 in tetracaine) enhance resonance and potency; ortho-methyls (2,6-dimethyl in lidocaine) sterically protect amide from hydrolysis.",
                        "Linker: Esters (Procaine, Benzocaine, Tetracaine) rapidly hydrolyzed by plasma pseudocholinesterase (shorter duration, PABA allergy risk). Amides (Lignocaine, Bupivacaine, Dibucaine) metabolized by hepatic CYP450 (longer duration).",
                        "Hydrophilic amine: Tertiary amine (pKa 7.5–9.0) needed for receptor binding in protonated cationic form inside voltage-gated Na+ channels."
                    )),
                    TopicSection("Key Syntheses (*)", listOf(
                        "Benzocaine*: p-Nitrotoluene -> oxidation -> p-nitrobenzoic acid -> esterification (EtOH) -> reduction (Sn/HCl) -> Ethyl p-aminobenzoate (Benzocaine).",
                        "Procaine*: p-Nitrobenzoyl chloride + 2-diethylaminoethanol -> reduction (Fe/HCl) -> Procaine.",
                        "Lignocaine (Lidocaine): 2,6-Xylidine + Chloroacetyl chloride -> + Diethylamine -> Lidocaine."
                    ))
                ),
                examTip = "Unit V's #1 10-mark question is Classification + SAR of Local Anesthetics + Synthesis of Benzocaine/Procaine!"
            ),
            StudyTopic(
                id = "bp501t_u5_t3",
                subjectCode = "BP501T",
                unitNumber = 5,
                title = "Meglitinides, Alpha-Glucosidase Inhibitors & DPP-4 Inhibitors",
                priority = TopicPriority.MODERATE,
                rguhsFrequency = "Asked 3x in RGUHS (2021–2024)",
                syllabusCoverage = "Unit V • Newer Antidiabetics",
                sections = listOf(
                    TopicSection("Postprandial Glucose Regulators", listOf(
                        "Meglitinides (Repaglinide, Nateglinide): Non-sulfonylurea K_ATP channel blockers with rapid onset.",
                        "Alpha-glucosidase inhibitors (Acarbose, Voglibose): Delay intestinal carbohydrate absorption."
                    ))
                ),
                examTip = "Contrast Acarbose (GI carbohydrate delay) vs Metformin (hepatic gluconeogenesis suppression)."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp501t_u5_10m1", "BP501T", 5, 10, "Classify Local Anesthetics with chemical structures. Discuss the detailed SAR of Benzoic acid and Anilide derivatives and write the synthesis of Benzocaine and Procaine.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Classify into Benzoic acid esters, Amino-benzoic acid esters, Anilides/Amides, and Miscellaneous.",
                "Draw Löfgren 3-part pharmacophore (Lipophilic ring – Ester/Amide – Tertiary amine) and detail SAR.",
                "Write complete synthesis schemes for Benzocaine and Procaine."
            )),
            ExamQuestion("bp501t_u5_10m2", "BP501T", 5, 10, "Classify Oral Hypoglycemic agents with structures. Discuss the SAR and MOA of Sulfonylureas and write the synthesis of Tolbutamide.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Classify Insulin, Sulfonylureas (1st/2nd gen), Biguanides, TZDs, Meglitinides, Alpha-glucosidase inhibitors.",
                "Explain K_ATP blockade and Sulfonylurea SAR (R1 and R2).",
                "Write synthesis of Tolbutamide."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp501t_u5_5m1", "BP501T", 5, 5, "Write the synthesis and SAR of Lidocaine (Lignocaine) and Dibucaine.", TopicPriority.IMPORTANT, "RGUHS 2019, 2022", listOf(
                "2,6-Xylidine + ClCH2COCl -> + Et2NH -> Lidocaine; highlight steric hindrance of 2,6-dimethyl groups."
            )),
            ExamQuestion("bp501t_u5_5m2", "BP501T", 5, 5, "Discuss Biguanides and Thiazolidinediones as antidiabetic agents with structures of Metformin and Pioglitazone.", TopicPriority.IMPORTANT, "RGUHS 2020, 2024", listOf(
                "Draw Metformin & Pioglitazone; explain AMPK activation vs PPAR-gamma insulin sensitization."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp501t_u5_2m1", "BP501T", 5, 2, "Why does Benzocaine act only as a surface/topical anesthetic?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Lacks a hydrophilic tertiary amine tail, so it is poorly water-soluble and cannot be formulated as injectable salt."
            )),
            ExamQuestion("bp501t_u5_2m2", "BP501T", 5, 2, "Mention the number of amino acids in A and B chains of human Insulin.", TopicPriority.IMPORTANT, "RGUHS 2020", listOf(
                "A chain = 21 amino acids; B chain = 30 amino acids (total 51 amino acids)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp501t_u5_sn1", "Mechanism of Action of Local Anesthetics (pH Effect)", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Unionized base crosses nerve membrane -> re-protonates intracellularly -> blocks inner vestibule of Na+ channel.",
                "Infected acidic tissue reduces unionized fraction, decreasing local anesthetic efficacy."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp501t_u5_q1", "BP501T", 5, "Which intermediate is reacted with 2,6-xylidine in the first step of Lidocaine synthesis?", listOf("Acetyl chloride", "Chloroacetyl chloride", "Benzoyl chloride", "Ethyl chloroformate"), 1, "2,6-Xylidine reacts with chloroacetyl chloride to form alpha-chloro-2,6-dimethylacetanilide."),
            McqQuestion("bp501t_u5_q2", "BP501T", 5, "Second-generation sulfonylureas like Glibenclamide differ from Tolbutamide by having:", listOf("A smaller methyl group", "A larger lipophilic carboxamidoethyl substituent", "No sulfonyl group", "A biguanide core"), 1, "The bulkier para-substituent increases affinity for SUR1 receptors 100-fold."),
            McqQuestion("bp501t_u5_q3", "BP501T", 5, "Which local anesthetic lacks a tertiary amine group and is used topically?", listOf("Procaine", "Lidocaine", "Benzocaine", "Tetracaine"), 2, "Benzocaine is ethyl p-aminobenzoate without a basic amine side chain.")
        ),
        quickRevisionNotes = listOf(
            "Local Anesthetics: Lipophilic ring + Ester/Amide linker + 3° Amine.",
            "2,6-Dimethyl in Lidocaine protects amide from amidases -> longer duration than Procaine.",
            "Benzocaine has no 3° amine -> insoluble -> surface/topical anesthetic only.",
            "Tolbutamide = p-toluenesulfonamide + n-butyl isocyanate; Metformin = AMPK activator."
        )
    )
}
