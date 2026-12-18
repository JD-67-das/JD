package com.example.data

import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.ShortNote
import com.example.model.StudyTopic
import com.example.model.StudyUnit
import com.example.model.Subject
import com.example.model.TopicPriority
import com.example.model.TopicSection

object SubjectBp502tData {
    val subject = Subject(
        code = "BP502T",
        title = "Industrial Pharmacy I",
        shortTitle = "Industrial Pharm I",
        subtitle = "Preformulation, Tablets, Capsules, Parenterals, Cosmetics & Packaging",
        accentColorHex = 0xFF0EA5E9,
        units = listOf(unit1(), unit2(), unit3(), unit4(), unit5())
    )

    private fun unit1() = StudyUnit(
        subjectCode = "BP502T",
        unitNumber = 1,
        title = "Preformulation Studies",
        hoursAllotted = 7,
        syllabusSummary = "Goals & objectives, Bulk characterization (crystallinity, polymorphism, hygroscopicity, powder flow), Solubility analysis (pKa, partition coefficient, dissolution) & Stability.",
        topics = listOf(
            StudyTopic(
                id = "bp502t_u1_t1",
                subjectCode = "BP502T",
                unitNumber = 1,
                title = "Bulk Characterization: Polymorphism, Particle Size & Powder Flow Properties",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Bulk Characterization",
                sections = listOf(
                    TopicSection("Polymorphism & Crystallinity", listOf(
                        "Polymorphism: Ability of a drug to exist in multiple crystalline forms with different lattice energies, melting points, solubility, and bioavailability (e.g., Chloramphenicol palmitate Form B is active).",
                        "Enantiotropic (reversible transition at specific temp) vs Monotropic (one form stable at all temps).",
                        "Techniques: DSC, X-Ray Powder Diffraction (XRPD), Hot-stage microscopy, FTIR."
                    )),
                    TopicSection("Powder Flow Parameters", listOf(
                        "Angle of repose (tan θ = h/r): <25° excellent flow; >40° poor flow.",
                        "Carr's Compressibility Index = [(Tapped - Bulk) / Tapped] × 100 (<15% good flow).",
                        "Hausner Ratio = Tapped density / Bulk density (<1.18 good flow; >1.35 poor)."
                    ))
                ),
                examTip = "Include formulas and standard IP/USP flowability ranges for Angle of Repose, Carr's Index, and Hausner Ratio."
            ),
            StudyTopic(
                id = "bp502t_u1_t2",
                subjectCode = "BP502T",
                unitNumber = 1,
                title = "Solubility Analysis: pKa, Partition Coefficient & BCS Classification",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit I • Solubility & Permeability",
                sections = listOf(
                    TopicSection("Physicochemical Solubility Parameters", listOf(
                        "Ionization & pKa: Henderson-Hasselbalch equation predicts pH-solubility profile and salt selection.",
                        "Partition Coefficient (Ko/w = C_oil / C_water): Shake-flask method; optimal log P ~1–3 for oral absorption.",
                        "Intrinsic Dissolution Rate (Woods apparatus) vs Particulate dissolution (Noyes-Whitney equation)."
                    )),
                    TopicSection("BCS Classification", listOf(
                        "Class I (High Sol, High Perm) | Class II (Low Sol, High Perm — dissolution rate-limited) | Class III (High Sol, Low Perm) | Class IV (Low Sol, Low Perm)."
                    ))
                ),
                examTip = "Write the Noyes-Whitney equation and clearly explain each symbol."
            ),
            StudyTopic(
                id = "bp502t_u1_t3",
                subjectCode = "BP502T",
                unitNumber = 1,
                title = "Preformulation Stability Studies & Drug-Excipient Compatibility",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit I • Stability Studies",
                sections = listOf(
                    TopicSection("Chemical & Solid-State Stability", listOf(
                        "Solution stability: Hydrolysis (esters/amides), Oxidation (catecholamines, vitamins), Photolysis.",
                        "Compatibility testing: Binary mixtures (1:1 or 1:5) stressed at 40°C/75% RH and analyzed via DSC and HPLC/TLC."
                    ))
                ),
                examTip = "Mention DSC thermogram peak disappearance or shifting as a rapid indicator of incompatibility."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp502t_u1_10m1", "BP502T", 1, 10, "Define Preformulation. Explain in detail the Bulk characterization and Solubility analysis parameters evaluated during preformulation studies.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Define preformulation and its goals (safe, stable, bioavailable dosage form).",
                "Detail polymorphism, particle size, angle of repose, Carr's index, Hausner ratio.",
                "Detail pKa, partition coefficient, intrinsic dissolution, and BCS classification."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp502t_u1_5m1", "BP502T", 1, 5, "Explain Polymorphism and its pharmaceutical significance with detection methods.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Enantiotropic vs monotropic polymorphs, examples (Chloramphenicol, Ritonavir), XRPD/DSC characterization."
            )),
            ExamQuestion("bp502t_u1_5m2", "BP502T", 1, 5, "Describe drug-excipient compatibility studies and BCS classification.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022", listOf(
                "Isothermal stress testing + DSC/FTIR screening + 4 BCS classes."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp502t_u1_2m1", "BP502T", 1, 2, "Define Carr's Index and write its formula.", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Carr's Index (%) = [(Tapped Density - Bulk Density) / Tapped Density] × 100."
            )),
            ExamQuestion("bp502t_u1_2m2", "BP502T", 1, 2, "What is BCS Class II? Give one example.", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Low solubility, high permeability drugs (e.g., Ibuprofen, Griseofulvin)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp502t_u1_sn1", "Powder Flow Characterization", TopicPriority.VERY_IMPORTANT, "RGUHS 2023", listOf(
                "Angle of repose <25° = excellent; Hausner ratio <1.18 = good; >1.35 = poor flow."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp502t_u1_q1", "BP502T", 1, "Which thermal technique is most widely used to rapidly screen drug-excipient compatibility?", listOf("Karl Fischer titration", "Differential Scanning Calorimetry (DSC)", "Nephelometry", "Pycnometry"), 1, "DSC detects melting peak shifts or disappearances indicating physical/chemical interactions."),
            McqQuestion("bp502t_u1_q2", "BP502T", 1, "A powder with an Angle of Repose of 22° exhibits:", listOf("Very poor flow", "Passable flow", "Excellent flow", "Cohesive sticking"), 2, "Angle of repose below 25° indicates excellent free-flowing powder."),
            McqQuestion("bp502t_u1_q3", "BP502T", 1, "For BCS Class II drugs, the rate-limiting step for absorption is:", listOf("Gastric emptying", "Dissolution in GI fluids", "Intestinal permeability", "First-pass metabolism"), 1, "BCS Class II drugs have low solubility and high permeability, making dissolution rate-limiting.")
        ),
        quickRevisionNotes = listOf(
            "Polymorphism: XRPD + DSC; Form B of Chloramphenicol palmitate = bioavailable.",
            "Flowability: Angle of repose (<25°), Carr's Index (<15%), Hausner (<1.18).",
            "BCS Class I (High/High) | II (Low Sol/High Perm) | III (High Sol/Low Perm) | IV (Low/Low)."
        )
    )

    private fun unit2() = StudyUnit(
        subjectCode = "BP502T",
        unitNumber = 2,
        title = "Tablets & Liquid Orals",
        hoursAllotted = 11,
        syllabusSummary = "Tablet excipients, Wet/Dry granulation & Direct compression, Compression machines, Tablet defects, Sugar/Film/Enteric coating, IPQC tests; Liquid orals manufacturing.",
        topics = listOf(
            StudyTopic(
                id = "bp502t_u2_t1",
                subjectCode = "BP502T",
                unitNumber = 2,
                title = "Tablet Granulation Methods & Excipients (Diluents, Binders, Disintegrants, Lubricants)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Tablets",
                sections = listOf(
                    TopicSection("Tablet Excipients", listOf(
                        "Diluents: Lactose, Microcrystalline cellulose (MCC/Avicel), DCP. Binders: PVP, HPMC, Starch paste.",
                        "Superdisintegrants: Croscarmellose sodium, Sodium starch glycolate, Crospovidone.",
                        "Lubricants (reduce die-wall friction): Magnesium stearate (hydrophobic — avoid over-blending!), Talc (glidant)."
                    )),
                    TopicSection("Granulation & Compression", listOf(
                        "Wet Granulation: Mixing -> wet massing -> sieving -> drying -> dry screening -> lubrication -> compression.",
                        "Dry Granulation (Slugging / Roller Compaction): For moisture- and heat-sensitive drugs (e.g., Aspirin).",
                        "Direct Compression: Uses spray-dried lactose or Avicel PH102 for free-flowing drugs."
                    ))
                ),
                examTip = "Include a clean flowchart comparing Wet Granulation, Dry Granulation, and Direct Compression."
            ),
            StudyTopic(
                id = "bp502t_u2_t2",
                subjectCode = "BP502T",
                unitNumber = 2,
                title = "Tablet Processing Defects & Quality Control (IPQC) Tests",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Tablet Defects & QC",
                sections = listOf(
                    TopicSection("Manufacturing Defects & Remedies", listOf(
                        "Capping & Lamination: Air entrapment / excessive fines / worn dies -> pre-compression, reduce fines, add binder.",
                        "Picking & Sticking: Moisture or insufficient lubricant -> dry granules, polish punches, add Mg stearate.",
                        "Mottling: Unequal dye distribution -> use lakes instead of water-soluble dyes.",
                        "Chipping & Double Impression (free-rotating punch)."
                    )),
                    TopicSection("Official & Non-Official IPQC Tests", listOf(
                        "Weight Variation (IP/USP limits: <80mg ±10%, 80–250mg ±7.5%, >250mg ±5%).",
                        "Hardness (Monsanto/Pfizer tester: 4–8 kg/cm2), Friability (Roche friabilator: 100 revolutions at 25 rpm, loss <1%).",
                        "Disintegration (uncoated: 15 min, coated: 60 min, enteric: 2h in 0.1N HCl then 1h in pH 6.8 buffer) & Dissolution."
                    ))
                ),
                examTip = "Roche friabilator speed (25 rpm × 4 min = 100 rev, <1% loss) and IP weight variation limits are tested almost every year!"
            ),
            StudyTopic(
                id = "bp502t_u2_t3",
                subjectCode = "BP502T",
                unitNumber = 2,
                title = "Tablet Coating: Sugar Coating, Film Coating & Enteric Coating",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit II • Tablet Coating",
                sections = listOf(
                    TopicSection("Sugar vs Film Coating", listOf(
                        "Sugar Coating 6 steps: Sealing (shellac/CAP) -> Subcoating -> Syruping/Smoothing -> Coloring -> Polishing (carnauba wax) -> Printing.",
                        "Film Coating: HPMC, HPC, EC with plasticizers (PEG 400, propylene glycol); fluid bed (Wurster) or perforated pan (Accela-Cota).",
                        "Enteric Polymers (dissolve at pH >5.5): Cellulose Acetate Phthalate (CAP), Eudragit L100/S100, HPMCP.",
                        "Coating defects: Orange peel, Blistering, Bridging, Twinning, Peeling."
                    ))
                ),
                examTip = "Memorize all 6 steps of sugar coating in exact order and at least 3 enteric polymers."
            ),
            StudyTopic(
                id = "bp502t_u2_t4",
                subjectCode = "BP502T",
                unitNumber = 2,
                title = "Liquid Orals: Formulation, Manufacturing & Filling",
                priority = TopicPriority.MODERATE,
                rguhsFrequency = "Asked 4x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit II • Liquid Orals",
                sections = listOf(
                    TopicSection("Formulation & Equipment", listOf(
                        "Vehicles (Purified water, Syrup, Sorbitol, Glycerin), Co-solvents, Preservatives (Methyl/Propyl paraben), Buffers, Antioxidants.",
                        "Manufacturing: Jacketed SS mixing tanks, colloid mills/homogenizers, vacuum/gravity/piston fillers."
                    ))
                ),
                examTip = "Remember Methylparaben + Propylparaben (10:1) synergistic preservative combination."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp502t_u2_10m1", "BP502T", 2, 10, "Discuss the Quality Control (IPQC) tests for tablets. Explain common Tablet Processing Defects, their causes, and remedies.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Explain Weight variation, Content uniformity, Hardness, Friability (<1%), Disintegration, Dissolution.",
                "Detail Capping, Lamination, Picking, Sticking, Mottling, Chipping, Double impression with remedies."
            )),
            ExamQuestion("bp502t_u2_10m2", "BP502T", 2, 10, "Explain the steps involved in Sugar Coating and Film Coating of tablets. Add a note on coating defects and enteric polymers.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Detail 6 steps of sugar coating and film coating formulation (polymer, plasticizer, solvent, colorant).",
                "Discuss CAP, Eudragit, and defects like Orange peel, Bridging, Blistering."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp502t_u2_5m1", "BP502T", 2, 5, "Compare Wet Granulation, Dry Granulation, and Direct Compression methods.", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Flowchart steps, advantages, disadvantages, and drug suitability for each."
            )),
            ExamQuestion("bp502t_u2_5m2", "BP502T", 2, 5, "Explain the formulation and manufacturing of Liquid Orals.", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "Vehicles, stabilizers, preservatives, and vacuum/piston filling machines."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp502t_u2_2m1", "BP502T", 2, 2, "What is the acceptable friability limit in Roche Friabilator test?", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "Not more than 1.0% weight loss after 100 revolutions (25 rpm for 4 minutes)."
            )),
            ExamQuestion("bp502t_u2_2m2", "BP502T", 2, 2, "Differentiate between Capping and Lamination.", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2023", listOf(
                "Capping: partial/complete separation of top or bottom crown; Lamination: separation into two or more horizontal layers."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp502t_u2_sn1", "Enteric Coating Polymers", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "CAP, HPMCP, PVAP, Eudragit L100 (pH >6) & S100 (pH >7).",
                "Protect acid-labile drugs (Omeprazole) and prevent gastric irritation (Aspirin)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp502t_u2_q1", "BP502T", 2, "Which defect is caused by migration of water-soluble dye to the tablet surface during drying?", listOf("Capping", "Mottling", "Bridging", "Chipping"), 1, "Mottling is unequal color distribution; prevented by using insoluble dye lakes."),
            McqQuestion("bp502t_u2_q2", "BP502T", 2, "In Roche Friabilator, tablets are dropped from a height of 6 inches for how many revolutions?", listOf("50", "100", "200", "250"), 1, "25 rpm for 4 minutes equals 100 revolutions."),
            McqQuestion("bp502t_u2_q3", "BP502T", 2, "Which coating defect obscures the monogram/engraving on a film-coated tablet?", listOf("Orange peel", "Bridging", "Picking", "Blooming"), 1, "Bridging happens when high internal film stress pulls the film out of tablet debossing.")
        ),
        quickRevisionNotes = listOf(
            "Friability: Roche Friabilator, 25 rpm × 4 min = 100 rev, NMT 1% loss.",
            "Sugar coating: Sealing -> Subcoating -> Syruping -> Coloring -> Polishing -> Printing.",
            "Enteric polymers: CAP, Eudragit L/S, HPMCP (2h 0.1N HCl -> intact, <1h pH 6.8 -> disintegrates)."
        )
    )

    private fun unit3() = StudyUnit(
        subjectCode = "BP502T",
        unitNumber = 3,
        title = "Capsules & Pellets",
        hoursAllotted = 11,
        syllabusSummary = "Hard gelatin capsules (shell production, sizes, filling machines, QC), Soft gelatin capsules (rotary die, base absorption, minim per gram), Pelletization (extrusion-spheronization).",
        topics = listOf(
            StudyTopic(
                id = "bp502t_u3_t1",
                subjectCode = "BP502T",
                unitNumber = 3,
                title = "Hard Gelatin Capsules: Shell Manufacture, Sizes & Filling Principles",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • Hard Gelatin Capsules",
                sections = listOf(
                    TopicSection("Gelatin & Shell Production", listOf(
                        "Type A gelatin (acid-treated pork skin, pI 9.0) + Type B gelatin (alkali-treated bone, pI 4.7).",
                        "Bloom strength (150–250 g), Moisture content (12–16%; <10% brittle, >18% sticky).",
                        "Colton dip-pin process: Dipping -> Spinning -> Drying -> Stripping -> Trimming -> Joining.",
                        "8 Sizes: 000 (largest, ~1.37 mL) to 5 (smallest, ~0.13 mL)."
                    )),
                    TopicSection("Filling Machines & QC", listOf(
                        "Auger fill (Semiautomatic), Dosator piston (Zanasi), Dosing disc/tamping pin (Hofliger-Karg).",
                        "QC: Weight variation (20 capsules), Disintegration (30 min), Content uniformity, Moisture permeation."
                    ))
                ),
                examTip = "Include the capsule size table (000 down to 5) and explain why moisture must stay 12–16%."
            ),
            StudyTopic(
                id = "bp502t_u3_t2",
                subjectCode = "BP502T",
                unitNumber = 3,
                title = "Soft Gelatin Capsules: Formulation, Rotary Die Process & Base Absorption",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit III • Softgels",
                sections = listOf(
                    TopicSection("Shell Composition & Manufacturing", listOf(
                        "Higher plasticizer ratio (Glycerin/Sorbitol 0.4–0.8 : 1 dry gelatin) vs hard capsules.",
                        "R.P. Scherer Rotary Die Process: Two continuous gelatin ribbons meet between rotating dies while wedge injects measured fill liquid.",
                        "Base absorption = Grams of base required per gram of solid to form an encapsulable paste; Minim per gram (M/g)."
                    ))
                ),
                examTip = "Always define Base Absorption and Minim per Gram in Softgel 10M/5M questions."
            ),
            StudyTopic(
                id = "bp502t_u3_t3",
                subjectCode = "BP502T",
                unitNumber = 3,
                title = "Pelletization Techniques: Extrusion-Spheronization & Layering",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2020–2024)",
                syllabusCoverage = "Unit III • Pellets",
                sections = listOf(
                    TopicSection("Extrusion-Spheronization", listOf(
                        "Steps: Dry mixing -> Wet massing (MCC/Avicel is key spheronizing aid) -> Extrusion -> Spheronization (marumerizer friction plate) -> Drying -> Screening.",
                        "Advantages: Uniform spherical shape, narrow size distribution, ideal for modified-release capsule filling."
                    ))
                ),
                examTip = "Highlight MCC (Avicel) as the gold-standard extrusion-spheronization aid (acts like a molecular sponge)."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp502t_u3_10m1", "BP502T", 3, 10, "Explain the manufacturing, capsule sizes, filling equipment, and quality control tests for Hard Gelatin Capsules.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Type A/B gelatin, bloom strength, shell dipping cycle, sizes 000–5, dosator/tamping machines, QC tests."
            )),
            ExamQuestion("bp502t_u3_10m2", "BP502T", 3, 10, "Describe the formulation, Rotary Die manufacturing process, Base Absorption, and QC of Soft Gelatin Capsules.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Plasticizer-to-gelatin ratio, Rotary Die schematic, Base absorption/Minim per gram, Leakage & Disintegration QC."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp502t_u3_5m1", "BP502T", 3, 5, "Explain Extrusion-Spheronization technique for pellet preparation with equipment and applications.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022, 2024", listOf(
                "5-step process, role of MCC, marumerizer plate grooves, and sustained-release coating."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp502t_u3_2m1", "BP502T", 3, 2, "What is Bloom strength of gelatin?", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2023", listOf(
                "Weight in grams required to depress a standard plunger 4 mm into a 6.67% w/w gelatin gel matured at 10°C (150–250 g for capsules)."
            )),
            ExamQuestion("bp502t_u3_2m2", "BP502T", 3, 2, "Define Base Absorption in soft gelatin capsules.", TopicPriority.IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Number of grams of liquid base required to produce a capsulatable mixture when mixed with 1 g of solid drug."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp502t_u3_sn1", "Type A vs Type B Gelatin", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Type A: Acid hydrolysis of pork skin, isoelectric point ~9.0 (imparts plasticity).",
                "Type B: Alkaline hydrolysis of bones, isoelectric point ~4.7 (imparts firmness)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp502t_u3_q1", "BP502T", 3, "Which hard gelatin capsule size has the largest capacity for human use?", listOf("Size 5", "Size 0", "Size 000", "Size 1"), 2, "000 is the largest standard capsule (~1.37 mL); 5 is the smallest (~0.13 mL)."),
            McqQuestion("bp502t_u3_q2", "BP502T", 3, "The optimal moisture content of empty hard gelatin capsule shells is:", listOf("2–4%", "12–16%", "25–30%", "40–45%"), 1, "12–16% moisture maintains flexibility; <10% makes shells brittle."),
            McqQuestion("bp502t_u3_q3", "BP502T", 3, "Which excipient is indispensable in extrusion-spheronization for producing spherical pellets?", listOf("Talc", "Microcrystalline cellulose (MCC)", "Magnesium stearate", "Aspartame"), 1, "MCC retains water and imparts plastic-elastic behavior during extrusion and spheronization.")
        ),
        quickRevisionNotes = listOf(
            "Hard Gelatin: 12–16% moisture | Bloom 150–250 g | Sizes 000 (largest) to 5 (smallest).",
            "Softgel: R.P. Scherer Rotary Die | Plasticizer:Gelatin = 0.4–0.8:1 | Base absorption & Minim/g.",
            "Pellets: Extrusion + Spheronization (Marumerizer) with MCC."
        )
    )

    private fun unit4() = StudyUnit(
        subjectCode = "BP502T",
        unitNumber = 4,
        title = "Parenteral Products & Ophthalmic Preparations",
        hoursAllotted = 9,
        syllabusSummary = "Routes, WFI, Pyrogens & LAL test, Isotonicity, Clean room Grade A–D, Sterilization, Ampoules/Vials QC (Leakage, Clarity, Sterility); Ophthalmic formulations.",
        topics = listOf(
            StudyTopic(
                id = "bp502t_u4_t1",
                subjectCode = "BP502T",
                unitNumber = 4,
                title = "Parenteral Formulation, Clean Rooms & Sterilization",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Parenterals",
                sections = listOf(
                    TopicSection("Vehicles & Additives", listOf(
                        "Water for Injection (WFI): Prepared by distillation or RO; pyrogen-free; used within 24h or stored at >80°C.",
                        "Isotonicity adjusters (0.9% NaCl, 5% Dextrose), Buffers, Antimicrobial preservatives (multi-dose only, never in >15 mL or intrathecal)."
                    )),
                    TopicSection("Clean Room Classification & Laminar Air Flow", listOf(
                        "HEPA filters remove 99.97% of particles >=0.3 microns.",
                        "Grade A (ISO 5, Class 100): Aseptic filling zone; Grade B (ISO 5/7): Background; Grade C (Class 10,000); Grade D (Class 100,000)."
                    ))
                ),
                examTip = "Include HEPA filter specification (99.97% at 0.3 µm) and Grade A–D particle limits."
            ),
            StudyTopic(
                id = "bp502t_u4_t2",
                subjectCode = "BP502T",
                unitNumber = 4,
                title = "Quality Control of Parenterals: Pyrogen (Rabbit & LAL), Sterility, Clarity & Leaker Tests",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Parenteral QC",
                sections = listOf(
                    TopicSection("Pyrogen Testing", listOf(
                        "Rabbit Test (in vivo): 3 rabbits; rise >0.6°C in any or sum >1.4°C fails.",
                        "LAL Test (Limulus Amebocyte Lysate, in vitro): Horseshoe crab (Limulus polyphemus) amebocyte lysate forms gel clot with bacterial endotoxin; 10x more sensitive."
                    )),
                    TopicSection("Sterility, Clarity & Leaker Tests", listOf(
                        "Sterility Test: Fluid Thioglycollate Medium (anaerobes/aerobes, 30–35°C, 14 days) & Soybean-Casein Digest Medium (fungi/aerobes, 20–25°C, 14 days).",
                        "Clarity Test: 100% visual inspection against black/white background for particulate matter.",
                        "Leaker Test (Ampoules): 1% Methylene blue dye bath under vacuum (27 in Hg) — blue liquid inside indicates micro-crack."
                    ))
                ),
                examTip = "Sterility media temperatures + 14-day incubation + LAL vs Rabbit test are guaranteed questions!"
            ),
            StudyTopic(
                id = "bp502t_u4_t3",
                subjectCode = "BP502T",
                unitNumber = 4,
                title = "Ophthalmic Preparations: Eye Drops & Eye Ointments",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit IV • Ophthalmics",
                sections = listOf(
                    TopicSection("Essential Requirements", listOf(
                        "Sterility, Clarity, Isotonicity (0.9% NaCl eq, tolerated 0.5–2%), Buffering (pH 7.4 tear fluid), Viscosity enhancers (HPMC, PVA), Preservatives (BAK 0.01%, PMA)."
                    ))
                ),
                examTip = "Highlight Benzalkonium chloride (BAK) incompatibility with salicylates/nitrates and soft contact lenses."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp502t_u4_10m1", "BP502T", 4, 10, "Describe all Quality Control tests for Parenteral products with special emphasis on Sterility testing, Pyrogen (Rabbit & LAL) tests, Clarity, and Leaker test.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Detail Rabbit vs LAL endotoxin test, FTM & SCDM sterility media, 100% clarity check, and 1% Methylene blue leaker test."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp502t_u4_5m1", "BP502T", 4, 5, "Explain Clean Room classification, HEPA filters, and Laminar Air Flow in parenteral manufacturing.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Grade A–D limits, positive pressure cascade, 0.3 µm DOP test for HEPA."
            )),
            ExamQuestion("bp502t_u4_5m2", "BP502T", 4, 5, "Write a note on formulation and evaluation of Ophthalmic preparations.", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Sterility, isotonicity, buffers, viscosity enhancers (MC/PVA), preservatives (BAK)."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp502t_u4_2m1", "BP502T", 4, 2, "What is the principle of the LAL test?", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Gram-negative bacterial endotoxins activate coagulogen in Limulus amebocyte lysate to form a firm gel clot."
            )),
            ExamQuestion("bp502t_u4_2m2", "BP502T", 4, 2, "Why is Leaker test not performed on vials?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Rubber closures on vials are flexible and self-sealing under vacuum, unlike rigidly fused glass ampoules."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp502t_u4_sn1", "Water for Injection (WFI) Preparation & Storage", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Prepared by vapor-compression / multi-effect distillation; stored circulating at >80°C to prevent microbial growth."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp502t_u4_q1", "BP502T", 4, "HEPA filters used in sterile clean rooms remove 99.97% of particles of size:", listOf("0.1 micron", "0.3 micron", "1.0 micron", "5.0 microns"), 1, "HEPA efficiency is rated at >=99.97% for 0.3 µm DOP particles."),
            McqQuestion("bp502t_u4_q2", "BP502T", 4, "Soybean-Casein Digest Medium in sterility testing is incubated at:", listOf("30–35°C for 14 days", "20–25°C for 14 days", "37°C for 48 hours", "55°C for 7 days"), 1, "SCDM supports fungi and aerobic bacteria at 20–25°C for 14 days."),
            McqQuestion("bp502t_u4_q3", "BP502T", 4, "Which dye is used in the parenteral ampoule Leaker test?", listOf("Crystal violet", "1% Methylene blue", "Phenol red", "Eosin Y"), 1, "Ampoules are submerged in 1% methylene blue under vacuum.")
        ),
        quickRevisionNotes = listOf(
            "HEPA = 99.97% at 0.3 µm | Grade A = Class 100 | WFI stored >80°C.",
            "Sterility: FTM (30–35°C, 14d) & SCDM (20–25°C, 14d).",
            "Pyrogens: Rabbit test (sum >1.4°C fails) & LAL test (Horseshoe crab endotoxin gel).",
            "Leaker test: 1% Methylene blue under vacuum (ampoules only)."
        )
    )

    private fun unit5() = StudyUnit(
        subjectCode = "BP502T",
        unitNumber = 5,
        title = "Cosmetics, Aerosols & Packaging Materials",
        hoursAllotted = 7,
        syllabusSummary = "Formulation & preparation of Lipsticks, Shampoos, Cold/Vanishing creams, Toothpastes; Pharmaceutical Aerosols (propellants, valves, filling, QC); Glass, Plastics & Rubber packaging.",
        topics = listOf(
            StudyTopic(
                id = "bp502t_u5_t1",
                subjectCode = "BP502T",
                unitNumber = 5,
                title = "Pharmaceutical Aerosols: Propellants, Valves, Filling & Quality Control",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Aerosols",
                sections = listOf(
                    TopicSection("Components of Aerosols", listOf(
                        "Propellants: Liquefied gases (CFCs phased out -> HFAs 134a, 227ea; Hydrocarbons: propane/butane for topical) & Compressed gases (N2, CO2, N2O).",
                        "Valves: Continuous spray vs Metered dose (MDI); parts: ferrule, valve cup, spring, stem, gasket, dip tube.",
                        "Filling: Cold filling (chilled -30°C) vs Pressure filling (room temp, faster, preferred)."
                    )),
                    TopicSection("Evaluation of Aerosols", listOf(
                        "Flammability (flame projection & flash point), Vapor pressure, Density, Moisture (Karl Fischer), Valve delivery rate, Leak testing (water bath at 54°C), Spray pattern."
                    ))
                ),
                examTip = "Draw a neat labeled diagram of an Aerosol Valve assembly—diagrams carry 2–3 bonus marks!"
            ),
            StudyTopic(
                id = "bp502t_u5_t2",
                subjectCode = "BP502T",
                unitNumber = 5,
                title = "Cosmetics: Cold Cream, Vanishing Cream, Lipstick, Shampoo & Toothpaste",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit V • Cosmetics",
                sections = listOf(
                    TopicSection("Key Cosmetic Formulations", listOf(
                        "Cold Cream (W/O emulsion): Beeswax + borax (forms sodium cerotate emulsifier) + mineral oil + water.",
                        "Vanishing Cream (O/W emulsion): Stearic acid + KOH/TEA (potassium stearate soap) + glycerin + water.",
                        "Lipsticks: Waxes (Carnauba for hardness, Beeswax, Ozokerite) + Oils (Castor oil) + Bromo acids/Lakes.",
                        "Shampoos: SLS/SLES surfactant, foam booster (cocamide DEA), conditioning agent. Toothpastes: CaCO3/dicalcium phosphate abrasive, SLS, sorbitol."
                    ))
                ),
                examTip = "Contrast Cold cream (W/O, beeswax+borax) vs Vanishing cream (O/W, stearic acid+alkali)."
            ),
            StudyTopic(
                id = "bp502t_u5_t3",
                subjectCode = "BP502T",
                unitNumber = 5,
                title = "Packaging Materials Science: Glass Types (I, II, III, NP), Plastics & Rubber",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Packaging",
                sections = listOf(
                    TopicSection("USP Glass Types & QC Tests", listOf(
                        "Type I: Borosilicate glass (most inert, all parenterals, buffered & unbuffered).",
                        "Type II: Treated soda-lime glass (SO2 dealkalized surface; acidic & neutral parenterals).",
                        "Type III: Regular soda-lime glass (dry powders, non-aqueous vehicles).",
                        "Type IV (NP): General-purpose soda-lime (oral & topical only).",
                        "Glass QC: Powdered Glass Test (Type I, III, NP) & Water Attack Test (Type II only)."
                    )),
                    TopicSection("Plastics & Elastomers", listOf(
                        "Plastics: HDPE, LDPE, PP, PVC, PET (leaching, permeation, sorption concerns).",
                        "Rubber closures: Natural, Butyl (low gas permeation), Silicone; QC: Fragmentation, Self-sealability, Extractables."
                    ))
                ),
                examTip = "Remember which glass undergoes Water Attack Test (Type II) vs Powdered Glass Test (I, III, NP)."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp502t_u5_10m1", "BP502T", 5, 10, "Define Pharmaceutical Aerosols. Explain Propellants, Valve assembly, Filling methods, and Quality Control tests of aerosols.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Propellant classification (HFAs, hydrocarbons, compressed gases).",
                "Labeled aerosol valve diagram, Cold vs Pressure filling, and QC tests (flame projection, leak test)."
            )),
            ExamQuestion("bp502t_u5_10m2", "BP502T", 5, 10, "Classify Pharmaceutical Glass types with composition and applications. Explain the Quality Control tests for Glass and Plastic packaging materials.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Types I, II, III, NP; Powdered Glass Test vs Water Attack Test; Plastic & Rubber QC tests."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp502t_u5_5m1", "BP502T", 5, 5, "Write the formulation and preparation of Cold Cream and Vanishing Cream (or Lipstick & Shampoo).", TopicPriority.IMPORTANT, "RGUHS 2019, 2021, 2024", listOf(
                "Beeswax + borax W/O reaction vs Stearic acid + KOH O/W reaction."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp502t_u5_2m1", "BP502T", 5, 2, "What is Type II glass and how is it prepared?", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Soda-lime glass treated with moist SO2 at ~500°C to neutralize surface alkali (dealkalization)."
            )),
            ExamQuestion("bp502t_u5_2m2", "BP502T", 5, 2, "Name two CFC-free propellants used in Metered Dose Inhalers (MDIs).", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Hydrofluoroalkanes: HFA-134a (tetrafluoroethane) and HFA-227ea."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp502t_u5_sn1", "USP Glass Quality Control Tests", TopicPriority.VERY_IMPORTANT, "RGUHS 2022", listOf(
                "Powdered Glass Test: Measures alkali leached from crushed glass (Type I, III, NP).",
                "Water Attack Test: Measures alkali leached from intact internal surface (Type II only)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp502t_u5_q1", "BP502T", 5, "Which USP test is specifically designated for Type II treated soda-lime glass?", listOf("Powdered glass test", "Water attack test", "Thermal shock test", "Light transmission test"), 1, "Because Type II has only a treated inner surface, intact containers are evaluated by the Water Attack Test."),
            McqQuestion("bp502t_u5_q2", "BP502T", 5, "In Cold Cream formulation, borax reacts with free fatty acids of beeswax to form:", listOf("Potassium stearate", "Sodium cerotate", "Magnesium oleate", "Calcium palmitate"), 1, "Borax + cerotic acid of beeswax forms sodium cerotate (in-situ W/O emulsifier)."),
            McqQuestion("bp502t_u5_q3", "BP502T", 5, "Which wax provides hardness and high melting point to a lipstick base?", listOf("Lanolin", "Carnauba wax", "Castor oil", "Mineral oil"), 1, "Carnauba wax raises the melting point (~82–86°C) and prevents lipstick sweating/melting.")
        ),
        quickRevisionNotes = listOf(
            "Glass: Type I (Borosilicate) | Type II (SO2-treated soda-lime, Water Attack Test) | Type III (dry powders) | NP (oral).",
            "Aerosols: HFA-134a/227ea for MDIs | Hydrocarbons for topical | Pressure filling preferred.",
            "Cold Cream = W/O (Beeswax + Borax) | Vanishing Cream = O/W (Stearic acid + KOH)."
        )
    )
}
