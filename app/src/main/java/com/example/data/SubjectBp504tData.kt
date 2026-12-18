package com.example.data

import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.ShortNote
import com.example.model.StudyTopic
import com.example.model.StudyUnit
import com.example.model.Subject
import com.example.model.TopicPriority
import com.example.model.TopicSection

object SubjectBp504tData {
    val subject = Subject(
        code = "BP504T",
        title = "Pharmacognosy & Phytochemistry II",
        shortTitle = "Pharmacognosy II",
        subtitle = "Biogenetic Pathways, Secondary Metabolites, Isolation & Herbal Analysis",
        accentColorHex = 0xFF10B981,
        units = listOf(unit1(), unit2(), unit3(), unit4(), unit5())
    )

    private fun unit1() = StudyUnit(
        subjectCode = "BP504T",
        unitNumber = 1,
        title = "Metabolic Pathways in Higher Plants",
        hoursAllotted = 7,
        syllabusSummary = "Shikimic acid pathway, Acetate-mevalonate pathway, Acetate-malonate (polyketide) pathway & Amino acid pathways; Radioactive tracer techniques in biogenetic studies.",
        topics = listOf(
            StudyTopic(
                id = "bp504t_u1_t1",
                subjectCode = "BP504T",
                unitNumber = 1,
                title = "Shikimic Acid Pathway & Phenylpropanoid Biosynthesis",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Biogenetic Pathways",
                sections = listOf(
                    TopicSection("Key Enzymatic Steps", listOf(
                        "Erythrose-4-phosphate + Phosphoenolpyruvate (PEP) -> DAHP -> 3-Dehydroquinic acid -> 3-Dehydroshikimic acid -> Shikimic acid.",
                        "Shikimic acid -> Shikimate-3-P -> EPSP -> Chorismic acid -> Prephenic acid -> Phenylalanine & Tyrosine (or Anthranilic acid -> Tryptophan).",
                        "Phenylalanine -> Cinnamic acid (via PAL enzyme) -> Lignans, Flavonoids, Coumarins, Tannins, Alkaloids."
                    ))
                ),
                examTip = "Draw the complete Shikimic Acid pathway flowchart with enzymes (DAHP synthase, PAL) — guaranteed 10M/5M!"
            ),
            StudyTopic(
                id = "bp504t_u1_t2",
                subjectCode = "BP504T",
                unitNumber = 1,
                title = "Acetate-Mevalonate & Acetate-Malonate Pathways",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit I • Terpenoid & Polyketide Pathways",
                sections = listOf(
                    TopicSection("Acetate-Mevalonate (MVA) Pathway", listOf(
                        "3 Acetyl-CoA -> HMG-CoA -> Mevalonic acid (via HMG-CoA reductase) -> Isopentenyl pyrophosphate (IPP, C5) <-> DMAPP.",
                        "IPP + DMAPP -> Geranyl PP (C10, monoterpenes) -> Farnesyl PP (C15, sesquiterpenes) -> GGPP (C20, diterpenes) -> Squalene (C30, triterpenes/steroids)."
                    )),
                    TopicSection("Acetate-Malonate (Polyketide) Pathway", listOf(
                        "Acetyl-CoA + Malonyl-CoA -> beta-polyketo chain -> cyclization to Anthraquinones (Senna, Aloe), Fatty acids, Flavonoid A-ring."
                    ))
                ),
                examTip = "Always show the C5 isoprene building blocks (IPP & DMAPP) -> C10 GPP -> C15 FPP -> C30 Squalene."
            ),
            StudyTopic(
                id = "bp504t_u1_t3",
                subjectCode = "BP504T",
                unitNumber = 1,
                title = "Radioactive Tracer Techniques in Biogenetic Investigation",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit I • Tracer Techniques",
                sections = listOf(
                    TopicSection("Methods & Isotopes", listOf(
                        "Common isotopes: 14C, 3H, 15N, 32P, 35S (stable isotopes 13C/2H detected by NMR/MS).",
                        "Methods: Precursor-product feeding (stem-wick, root feeding, floating leaf disc, infiltration), Sequential analysis, Autoradiography, Scintillation counting."
                    ))
                ),
                examTip = "Define precursor-product incorporation (%) and list 3 plant feeding techniques."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp504t_u1_10m1", "BP504T", 1, 10, "Trace the complete Shikimic Acid pathway in higher plants and explain its significance in the biosynthesis of aromatic amino acids and secondary metabolites.", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Erythrose-4-P + PEP -> Shikimic acid -> Chorismic acid -> Prephenic acid -> Phe/Tyr/Trp -> Phenylpropanoids."
            )),
            ExamQuestion("bp504t_u1_10m2", "BP504T", 1, 10, "Explain the Acetate-Mevalonate pathway for terpenoid & steroid biosynthesis and discuss Radioactive Tracer techniques.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Acetyl-CoA -> Mevalonate -> IPP/DMAPP -> GPP -> FPP -> Squalene + tracer feeding methods."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp504t_u1_5m1", "BP504T", 1, 5, "Describe Tracer techniques using radioactive isotopes in the elucidation of biosynthetic pathways.", TopicPriority.IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "Selection of precursor, 14C/3H labelling, plant feeding methods, isolation & counting."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp504t_u1_2m1", "BP504T", 1, 2, "Name the two active C5 isoprene units formed in the Mevalonate pathway.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Isopentenyl pyrophosphate (IPP) and Dimethylallyl pyrophosphate (DMAPP)."
            )),
            ExamQuestion("bp504t_u1_2m2", "BP504T", 1, 2, "Which two starting substrates initiate the Shikimic acid pathway?", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Erythrose-4-phosphate (from HMP shunt) and Phosphoenolpyruvate (from glycolysis)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp504t_u1_sn1", "Acetate-Malonate (Polyketide) Pathway", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Condensation of Acetyl-CoA starter with Malonyl-CoA extenders to yield anthraquinones, chromones, and fatty acids."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp504t_u1_q1", "BP504T", 1, "Shikimic acid pathway begins with condensation of Phosphoenolpyruvate and:", listOf("Acetyl-CoA", "Erythrose-4-phosphate", "Mevalonic acid", "Pyruvate"), 1, "PEP + Erythrose-4-phosphate form DAHP in the first committed step."),
            McqQuestion("bp504t_u1_q2", "BP504T", 1, "Squalene (C30), the precursor of steroids and triterpenoids, is formed by tail-to-tail condensation of two molecules of:", listOf("Geranyl PP (C10)", "Farnesyl PP (C15)", "IPP (C5)", "GGPP (C20)"), 1, "Two C15 Farnesyl pyrophosphate units condense to form C30 squalene."),
            McqQuestion("bp504t_u1_q3", "BP504T", 1, "Which radioisotope is most commonly used in liquid scintillation counting for plant biogenetic studies?", listOf("14C", "131I", "60Co", "99mTc"), 0, "14C (and 3H) are beta-emitters ideal for carbon-skeleton tracing.")
        ),
        quickRevisionNotes = listOf(
            "Shikimic acid: PEP + Erythrose-4-P -> Chorismate -> Phe, Tyr, Trp.",
            "MVA pathway: 3 Acetyl-CoA -> Mevalonate -> IPP/DMAPP -> GPP (C10) -> FPP (C15) -> Squalene (C30).",
            "Polyketide (Acetate-Malonate): Anthraquinones & fatty acids."
        )
    )

    private fun unit2() = StudyUnit(
        subjectCode = "BP504T",
        unitNumber = 2,
        title = "Secondary Metabolites: Alkaloids, Glycosides, Volatile Oils & Resins",
        hoursAllotted = 14,
        syllabusSummary = "Biological source, chemistry, chemical tests & uses of: Alkaloids (Vinca, Rauwolfia, Belladonna, Opium), Flavonoids (Tea, Ruta), Cardiac/Saponin Glycosides (Digitalis, Liquorice, Dioscorea), Volatile Oils (Mentha, Clove, Cinnamon, Fennel, Coriander), Tannins (Catechu) & Resins (Benzoin, Guggul, Ginger, Asafoetida, Myrrh).",
        topics = listOf(
            StudyTopic(
                id = "bp504t_u2_t1",
                subjectCode = "BP504T",
                unitNumber = 2,
                title = "Alkaloids: Vinca, Rauwolfia, Belladonna & Opium",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 9x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Alkaloids",
                sections = listOf(
                    TopicSection("Monograph Essentials", listOf(
                        "Vinca (Catharanthus roseus, Apocynaceae): Indole dimers Vincristine (acute leukemia) & Vinblastine (Hodgkin's lymphoma); Vanillin-HCl test.",
                        "Rauwolfia (Rauwolfia serpentina, Apocynaceae): Reserpine, Ajmaline, Serpentine; antihypertensive & tranquilizer.",
                        "Belladonna (Atropa belladonna, Solanaceae): Tropane alkaloids Atropine, Hyoscyamine; Vitali-Morin test (violet color).",
                        "Opium (Papaver somniferum, Papaveraceae): Morphine, Codeine, Papaverine, Noscapine; Marquis test (purple), Meconic acid + FeCl3 (deep red)."
                    ))
                ),
                examTip = "Always write Biological Source (italics/underlined), Family, Chemical Constituents, Chemical Test, and Uses."
            ),
            StudyTopic(
                id = "bp504t_u2_t2",
                subjectCode = "BP504T",
                unitNumber = 2,
                title = "Cardiac Glycosides, Saponins & Flavonoids (Digitalis, Liquorice, Dioscorea, Tea, Ruta)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit II • Glycosides & Flavonoids",
                sections = listOf(
                    TopicSection("Digitalis, Liquorice & Dioscorea", listOf(
                        "Digitalis (Digitalis purpurea, Scrophulariaceae): Digitoxin, Gitoxin, Purpurea glycoside A/B; Keller-Kiliani test (digitoxose -> reddish-brown ring -> bluish-green), Legal & Baljet tests.",
                        "Liquorice (Glycyrrhiza glabra, Leguminosae): Glycyrrhizin (50x sweeter than sucrose -> glycyrrhetic acid); demulcent, expectorant, peptic ulcer.",
                        "Dioscorea (Dioscorea deltoidea, Dioscoreaceae): Diosgenin (steroid synthesis precursor).",
                        "Tea (Camellia sinensis — Caffeine, EGCG); Ruta (Rutin — capillary fragility)."
                    ))
                ),
                examTip = "Keller-Kiliani test (for digitoxose sugar) + Legal test (for unsaturated lactone ring) are classic 2M/5M questions."
            ),
            StudyTopic(
                id = "bp504t_u2_t3",
                subjectCode = "BP504T",
                unitNumber = 2,
                title = "Volatile Oils: Clove, Mentha, Cinnamon, Fennel & Coriander",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 6x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit II • Volatile Oils",
                sections = listOf(
                    TopicSection("Sources & Constituents", listOf(
                        "Clove (Syzygium aromaticum, Myrtaceae): Eugenol (70–90%), Caryophyllene; dental analgesic, carminative.",
                        "Mentha (Mentha piperita, Labiatae): L-Menthol, Menthone; cooling carminative.",
                        "Cinnamon (Cinnamomum zeylanicum, Lauraceae): Cinnamaldehyde, Eugenol.",
                        "Fennel (Foeniculum vulgare, Umbelliferae): Anethole, Fenchone; Coriander (Coriandrum sativum): D-Linalool."
                    ))
                ),
                examTip = "Distinguish Fennel (sweet anethole) vs Coriander (linalool) — both belong to Umbelliferae!"
            ),
            StudyTopic(
                id = "bp504t_u2_t4",
                subjectCode = "BP504T",
                unitNumber = 2,
                title = "Tannins & Resins (Catechu, Pterocarpus, Benzoin, Guggul, Ginger, Asafoetida, Myrrh)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit II • Tannins & Resins",
                sections = listOf(
                    TopicSection("Tannins & Oleoresins", listOf(
                        "Pale Catechu (Uncaria gambir) & Black Catechu (Acacia catechu): Catechin, Gambir-fluorescein test (green fluorescence).",
                        "Pterocarpus (Pterocarpus marsupium): Pterostilbene (antidiabetic).",
                        "Benzoin (Styrax benzoin — Sumatra/Siam): Coniferyl benzoate, cinnamic acid. Guggul (Commiphora mukul): Guggulsterones E & Z (hypolipidemic).",
                        "Ginger (Zingiber officinale): Gingerol, Shogaol, Zingiberene. Asafoetida (Ferula foetida): Ferulic acid, umbelliferone (Combined umbelliferone test -> blue fluorescence)."
                    ))
                ),
                examTip = "Remember Combined Umbelliferone test for Asafoetida vs Benzoin!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp504t_u2_10m1", "BP504T", 2, 10, "Write the biological source, family, chemical constituents, chemical tests, and therapeutic uses of Digitalis and Opium (or Vinca & Belladonna).", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Complete pharmacognostic scheme + Keller-Kiliani/Legal tests for Digitalis + Marquis/Meconic acid tests for Opium."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp504t_u2_5m1", "BP504T", 2, 5, "Write the pharmacognosy of Clove and Fennel (or Rauwolfia and Liquorice).", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Source, Family, Microscopy/Macroscopy highlights, Major constituents (Eugenol / Anethole), Uses."
            )),
            ExamQuestion("bp504t_u2_5m2", "BP504T", 2, 5, "Discuss the pharmacognosy and chemical tests of Benzoin and Asafoetida (or Catechu).", TopicPriority.IMPORTANT, "RGUHS 2020, 2023", listOf(
                "Sumatra vs Siam benzoin, Combined umbelliferone fluorescence test, Goldbeater's skin test for tannins."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp504t_u2_2m1", "BP504T", 2, 2, "What is the Keller-Kiliani test positive for?", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2022, 2024", listOf(
                "2-Deoxy sugars (digitoxose) present in cardiac glycosides of Digitalis."
            )),
            ExamQuestion("bp504t_u2_2m2", "BP504T", 2, 2, "Write the biological source and active constituent of Guggul.", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "Commiphora mukul (Burseraceae); active constituents: E- and Z-guggulsterones (hypolipidemic)."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp504t_u2_sn1", "Vinca Alkaloids & Anticancer Uses", TopicPriority.VERY_IMPORTANT, "RGUHS 2023", listOf(
                "Catharanthus roseus; Vincristine (acute lymphocytic leukemia) & Vinblastine (Hodgkin's disease)."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp504t_u2_q1", "BP504T", 2, "Vitali-Morin test gives a violet color specifically with:", listOf("Cardiac glycosides", "Tropane alkaloids (Atropine)", "Anthraquinones", "Saponins"), 1, "Tropane alkaloids like atropine and hyoscyamine give purple/violet color in the Vitali-Morin test."),
            McqQuestion("bp504t_u2_q2", "BP504T", 2, "Which major volatile oil constituent is present in Clove?", listOf("Citral", "Eugenol", "Anethole", "Linalool"), 1, "Clove oil contains 70–90% eugenol."),
            McqQuestion("bp504t_u2_q3", "BP504T", 2, "Goldbeater's skin test is a specific confirmatory test for:", listOf("Alkaloids", "True tannins", "Volatile oils", "Cardiac glycosides"), 1, "True tannins tan ox-intestine membrane (goldbeater's skin) turning it brown/black with FeSO4.")
        ),
        quickRevisionNotes = listOf(
            "Vinca = Apocynaceae (Vincristine/Vinblastine) | Belladonna = Vitali-Morin test.",
            "Digitalis = Keller-Kiliani (digitoxose) & Legal/Baljet (lactone).",
            "Clove = Eugenol | Fennel = Anethole | Coriander = Linalool | Guggul = Guggulsterones."
        )
    )

    private fun unit3() = StudyUnit(
        subjectCode = "BP504T",
        unitNumber = 3,
        title = "Isolation, Identification & Analysis of Phytoconstituents",
        hoursAllotted = 6,
        syllabusSummary = "Isolation, chemical identification & TLC/spectroscopic analysis of: Terpenoids (Menthol, Citral, Artemisin), Glycosides (Glycyrrhetinic acid, Rutin), Alkaloids (Atropine, Quinine, Reserpine, Caffeine) & Resins (Podophyllotoxin, Curcumin).",
        topics = listOf(
            StudyTopic(
                id = "bp504t_u3_t1",
                subjectCode = "BP504T",
                unitNumber = 3,
                title = "Isolation & Analysis of Terpenoids (Menthol, Citral, Artemisinin)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • Terpenoid Isolation",
                sections = listOf(
                    TopicSection("Isolation Methods", listOf(
                        "Menthol (from Mentha piperita oil): Steam distillation -> fractional crystallization by chilling to -20°C -> centrifugation of menthol crystals.",
                        "Citral (from Lemongrass oil): Steam distillation -> sodium bisulfite adduct formation (crystalline) -> regeneration with Na2CO3/dilute alkali.",
                        "Artemisinin (from Artemisia annua): Hexane/petroleum ether extraction -> silica gel column chromatography -> recrystallization."
                    )),
                    TopicSection("TLC & Identification", listOf(
                        "Menthol: Anisaldehyde-H2SO4 spray reagent -> blue-violet spot; Citral: 2,4-DNP orange-red hydrazone."
                    ))
                ),
                examTip = "Sodium bisulfite adduct method for Citral and chilling crystallization for Menthol are favorite 5M questions!"
            ),
            StudyTopic(
                id = "bp504t_u3_t2",
                subjectCode = "BP504T",
                unitNumber = 3,
                title = "Isolation & Analysis of Alkaloids (Caffeine, Quinine, Atropine, Reserpine)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit III • Alkaloid Isolation",
                sections = listOf(
                    TopicSection("Isolation & Tests", listOf(
                        "Caffeine (from Tea leaves): Boil with water + Pb(OAc)2/CaCO3 (precipitates tannins) -> chloroform partition -> recrystallization; Murexide test (purple).",
                        "Quinine (from Cinchona bark): Mix with Ca(OH)2/NaOH -> benzene/toluene extraction -> dilute H2SO4 -> quinine sulfate crystallization; Thalleioquin test (emerald green).",
                        "Atropine (Belladonna): Acid-base chloroform extraction; Vitali-Morin test. Reserpine: Column chromatography."
                    ))
                ),
                examTip = "Pair each alkaloid with its iconic identification test: Caffeine->Murexide, Quinine->Thalleioquin, Atropine->Vitali-Morin."
            ),
            StudyTopic(
                id = "bp504t_u3_t3",
                subjectCode = "BP504T",
                unitNumber = 3,
                title = "Isolation of Glycosides & Resins (Rutin, Glycyrrhetinic Acid, Curcumin, Podophyllotoxin)",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2019–2023)",
                syllabusCoverage = "Unit III • Glycoside & Resin Isolation",
                sections = listOf(
                    TopicSection("Key Procedures", listOf(
                        "Curcumin (from Curcuma longa): Hexane defatting -> acetone/ethanol Soxhlet extraction -> crystallization from hot ethanol; Boric acid test (red-brown -> blue with alkali).",
                        "Rutin (Buckwheat / Ruta): Hot ethanol extraction -> cooling/water precipitation; Shinoda test (magenta/pink).",
                        "Glycyrrhetinic acid: Acid hydrolysis of glycyrrhizin -> chloroform extraction."
                    ))
                ),
                examTip = "Mention hexane defatting before polar solvent extraction for Curcumin!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp504t_u3_10m1", "BP504T", 3, 10, "Describe the isolation, identification tests, and TLC analysis of Menthol and Citral (or Caffeine and Quinine).", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Step-by-step extraction, purification, chemical identification tests, and TLC mobile phase/detection."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp504t_u3_5m1", "BP504T", 3, 5, "Write the method of isolation and identification of Caffeine from Tea leaves.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Aqueous decoction, tannin precipitation with Pb acetate/MgO, CHCl3 extraction, Murexide test."
            )),
            ExamQuestion("bp504t_u3_5m2", "BP504T", 3, 5, "Describe isolation and analysis of Curcumin and Rutin.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022", listOf(
                "Defatting with hexane, acetone extraction for curcumin, Shinoda test for rutin."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp504t_u3_2m1", "BP504T", 3, 2, "Write the procedure for the Thalleioquin test.", TopicPriority.VERY_IMPORTANT, "RGUHS 2020, 2024", listOf(
                "Quinine solution + Bromine water + excess Ammonia -> emerald green color."
            )),
            ExamQuestion("bp504t_u3_2m2", "BP504T", 3, 2, "How is Citral separated from Lemongrass oil?", TopicPriority.IMPORTANT, "RGUHS 2021", listOf(
                "By forming a crystalline sodium bisulfite adduct, filtering, and regenerating Citral with dilute Na2CO3."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp504t_u3_sn1", "Murexide Test for Purine Alkaloids", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Caffeine + KClO3 + conc. HCl evaporated to dryness -> red residue turns purple on exposure to NH3 vapor."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp504t_u3_q1", "BP504T", 3, "Thalleioquin test gives an emerald green color with:", listOf("Caffeine", "Quinine", "Atropine", "Curcumin"), 1, "Quinine and quinidine give an emerald green color with bromine water and ammonia."),
            McqQuestion("bp504t_u3_q2", "BP504T", 3, "During isolation of Caffeine from tea, calcium carbonate or lead acetate is added to:", listOf("Hydrolyze caffeine", "Precipitate tannins", "Oxidize chlorophyll", "Decrease boiling point"), 1, "CaCO3 / lead acetate precipitates interfering tannins."),
            McqQuestion("bp504t_u3_q3", "BP504T", 3, "Shinoda test (Mg turnings + conc. HCl) is used to identify:", listOf("Rutin (flavonoid)", "Menthol", "Artemisinin", "Podophyllotoxin"), 0, "Flavonoids like Rutin produce pink/magenta color in the Shinoda test.")
        ),
        quickRevisionNotes = listOf(
            "Menthol = chill at -20°C | Citral = NaHSO3 adduct | Curcumin = hexane defat -> acetone.",
            "Caffeine = Murexide test (purple) | Quinine = Thalleioquin test (emerald green).",
            "Rutin = Shinoda test (pink/magenta) | Atropine = Vitali-Morin (violet)."
        )
    )

    private fun unit4() = StudyUnit(
        subjectCode = "BP504T",
        unitNumber = 4,
        title = "Industrial Production, Estimation & Utilization of Phytoconstituents",
        hoursAllotted = 10,
        syllabusSummary = "Industrial extraction, estimation & therapeutic utilization of: Forskolin, Sennoside, Artemisinin, Diosgenin, Digoxin, Atropine, Podophyllotoxin, Caffeine, Taxol, Vincristine & Vinblastine.",
        topics = listOf(
            StudyTopic(
                id = "bp504t_u4_t1",
                subjectCode = "BP504T",
                unitNumber = 4,
                title = "Industrial Production of Sennosides, Diosgenin & Digoxin",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit IV • Industrial Phytochemicals",
                sections = listOf(
                    TopicSection("Production Flowcharts", listOf(
                        "Sennosides (Cassia angustifolia): Benzene/methanol extraction -> pH adjustment with CaCl2/ammonia -> calcium sennoside precipitation; estimated by fluorimetry/HPLC; laxative.",
                        "Diosgenin (Dioscorea tubers): Acid hydrolysis (2N HCl) of dioscin saponin -> neutralization -> petroleum ether Soxhlet extraction; precursor for progesterone/corticosteroids.",
                        "Digoxin (Digitalis lanata): Alcohol extraction -> lead acetate purification -> chloroform partitioning -> alumina chromatography."
                    ))
                ),
                examTip = "Include step-by-step industrial flowcharts + estimation method (HPLC/UV/Spectrofluorimetry) + utilization!"
            ),
            StudyTopic(
                id = "bp504t_u4_t2",
                subjectCode = "BP504T",
                unitNumber = 4,
                title = "Industrial Production of Taxol, Vincristine/Vinblastine, Artemisinin & Forskolin",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit IV • Anticancer & Antimalarial Leads",
                sections = listOf(
                    TopicSection("High-Value Phytopharmaceuticals", listOf(
                        "Taxol (Paclitaxel from Taxus brevifolia bark): Methanol extraction -> methylene chloride partition -> silica/RP-HPLC; semi-synthesis from 10-DAB (Taxus baccata needles); ovarian/breast cancer.",
                        "Vincristine & Vinblastine (Catharanthus roseus): Acidified methanol extraction -> pH-gradient chloroform extraction (pH 4 & pH 7) -> alumina column.",
                        "Forskolin (Coleus forskohlii): Methanol/toluene extraction; adenylate cyclase activator (glaucoma, CHF). Artemisinin (Artemisia annua): Cerebral malaria."
                    ))
                ),
                examTip = "Highlight semi-synthesis of Taxol from 10-deacetylbaccatin III (renewable needles)!"
            ),
            StudyTopic(
                id = "bp504t_u4_t3",
                subjectCode = "BP504T",
                unitNumber = 4,
                title = "Production & Utilization of Atropine, Podophyllotoxin & Caffeine",
                priority = TopicPriority.IMPORTANT,
                rguhsFrequency = "Asked 5x in RGUHS (2020–2023)",
                syllabusCoverage = "Unit IV • Industrial Alkaloids & Lignans",
                sections = listOf(
                    TopicSection("Industrial Highlights", listOf(
                        "Podophyllotoxin (Podophyllum hexandrum): Ethanol extraction -> water precipitation -> CHCl3 purification; semi-synthetic precursor of Etoposide & Teniposide.",
                        "Atropine (Duboisia / Atropa): Mydriatic & anticholinergic antidote for organophosphate poisoning."
                    ))
                ),
                examTip = "Always connect Diosgenin -> Steroids and Podophyllotoxin -> Etoposide under 'Utilization'."
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp504t_u4_10m1", "BP504T", 4, 10, "Describe the industrial production, estimation, and therapeutic utilization of Sennosides and Diosgenin (or Taxol & Vincristine).", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "Plant source, industrial extraction flowchart, HPTLC/HPLC estimation, and clinical/semi-synthetic uses."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp504t_u4_5m1", "BP504T", 4, 5, "Write the industrial production and utilization of Taxol (Paclitaxel) and Forskolin.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "Extraction + 10-DAB semi-synthesis for Taxol; Coleus forskohlii adenylate cyclase activation."
            )),
            ExamQuestion("bp504t_u4_5m2", "BP504T", 4, 5, "Explain the commercial production and utilization of Podophyllotoxin and Artemisinin.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022", listOf(
                "Etoposide synthesis from Podophyllotoxin; Artemether/Artesunate from Artemisinin."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp504t_u4_2m1", "BP504T", 4, 2, "Name the semi-synthetic anticancer derivatives of Podophyllotoxin.", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Etoposide and Teniposide (Topoisomerase II inhibitors)."
            )),
            ExamQuestion("bp504t_u4_2m2", "BP504T", 4, 2, "What is the pharmacological mechanism of Forskolin?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Directly activates adenylate cyclase, increasing intracellular cAMP."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp504t_u4_sn1", "10-DAB in Taxol Production", TopicPriority.IMPORTANT, "RGUHS 2023", listOf(
                "10-Deacetylbaccatin III isolated from renewable Taxus baccata needles is semi-synthetically converted to Paclitaxel, saving endangered yew trees."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp504t_u4_q1", "BP504T", 4, "Diosgenin is commercially utilized as the starting precursor for synthesizing:", listOf("Cardiac glycosides", "Steroidal hormones & oral contraceptives", "Tropane alkaloids", "Beta-lactam antibiotics"), 1, "Diosgenin is converted via Marker degradation to 16-dehydropregnenolone acetate (16-DPA) for steroids."),
            McqQuestion("bp504t_u4_q2", "BP504T", 4, "Forskolin is obtained from the roots of:", listOf("Digitalis lanata", "Coleus forskohlii", "Taxus brevifolia", "Podophyllum hexandrum"), 1, "Forskolin is a labdane diterpene from Coleus forskohlii."),
            McqQuestion("bp504t_u4_q3", "BP504T", 4, "Which compound is the parent precursor for Etoposide?", listOf("Artemisinin", "Podophyllotoxin", "Sennoside A", "Taxol"), 1, "Etoposide is a semi-synthetic glycoside of podophyllotoxin.")
        ),
        quickRevisionNotes = listOf(
            "Diosgenin -> 16-DPA -> Progesterone/Corticoids | Podophyllotoxin -> Etoposide.",
            "Taxol <- 10-DAB (Taxus baccata needles) | Forskolin = Coleus forskohlii (cAMP).",
            "Sennosides = Calcium sennoside salt | Artemisinin = Artemisia annua (malaria)."
        )
    )

    private fun unit5() = StudyUnit(
        subjectCode = "BP504T",
        unitNumber = 5,
        title = "Basics of Phytochemistry",
        hoursAllotted = 8,
        syllabusSummary = "Modern methods of extraction (Soxhlet, Supercritical Fluid, Microwave, Ultrasound); Application of Chromatography (HPLC, HPTLC, GC-MS) & Spectroscopy (UV, IR, NMR, MS) in herbal characterization.",
        topics = listOf(
            StudyTopic(
                id = "bp504t_u5_t1",
                subjectCode = "BP504T",
                unitNumber = 5,
                title = "Modern Extraction Techniques: Supercritical Fluid (SFE), Microwave (MAE) & Ultrasound (UAE)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 8x in RGUHS (2018–2024)",
                syllabusCoverage = "Unit V • Extraction Methods",
                sections = listOf(
                    TopicSection("Supercritical Fluid Extraction (SFE)", listOf(
                        "Uses supercritical CO2 (Tc = 31.1°C, Pc = 73.8 bar): gas-like diffusivity + liquid-like solvating power.",
                        "Advantages: Low temp (thermolabile actives intact), non-toxic, zero solvent residue, ideal for volatile oils & decaffeination."
                    )),
                    TopicSection("MAE, UAE & Soxhlet", listOf(
                        "MAE (Microwave-Assisted): Dipole rotation & ionic conduction heats intracellular moisture -> rapid cell wall rupture.",
                        "UAE (Ultrasound-Assisted / Sonication): Acoustic cavitation bubbles disrupt plant matrix at room temp.",
                        "Soxhlet Extraction: Continuous hot percolation with minimal solvent recycling."
                    ))
                ),
                examTip = "Always cite supercritical CO2 critical values (31.1°C, 73.8 bar) and explain acoustic cavitation in UAE."
            ),
            StudyTopic(
                id = "bp504t_u5_t2",
                subjectCode = "BP504T",
                unitNumber = 5,
                title = "Chromatographic & Spectroscopic Characterization (HPTLC, HPLC, GC-MS, UV/IR/NMR/MS)",
                priority = TopicPriority.VERY_IMPORTANT,
                rguhsFrequency = "Asked 7x in RGUHS (2019–2024)",
                syllabusCoverage = "Unit V • Phytochemical Analysis",
                sections = listOf(
                    TopicSection("Chromatography in Herbal Standardization", listOf(
                        "HPTLC: High-resolution fingerprinting of polyherbal extracts, simultaneous multi-sample Rf & densitometric quantification.",
                        "HPLC: Non-volatile & thermolabile markers (e.g., Sennosides, Curcuminoids, Taxol) using C18 RP columns.",
                        "GC-MS: Volatile oils & terpenes (Menthol, Eugenol) — separation + mass fragmentation identification."
                    )),
                    TopicSection("Spectroscopy Applications", listOf(
                        "UV-Vis (conjugated chromophores, flavonoids), IR (functional groups), 1H/13C-NMR (carbon-proton connectivity), MS (molecular weight & fragmentation)."
                    ))
                ),
                examTip = "Compare HPTLC vs HPLC for herbal marker standardization!"
            )
        ),
        tenMarkQuestions = listOf(
            ExamQuestion("bp504t_u5_10m1", "BP504T", 5, 10, "Explain the principle, instrumentation, advantages, and applications of Supercritical Fluid Extraction (SFE) and Microwave-Assisted Extraction (MAE).", TopicPriority.VERY_IMPORTANT, "RGUHS 2018, 2020, 2022, 2024", listOf(
                "CO2 phase diagram (31.1°C, 73.8 bar), co-solvent modifier (methanol), MAE dipole heating vs UAE cavitation."
            ))
        ),
        fiveMarkQuestions = listOf(
            ExamQuestion("bp504t_u5_5m1", "BP504T", 5, 5, "Discuss the applications of HPTLC and HPLC in standardization of herbal drugs.", TopicPriority.VERY_IMPORTANT, "RGUHS 2019, 2021, 2023", listOf(
                "HPTLC fingerprinting, densitometry, RP-HPLC marker quantification."
            )),
            ExamQuestion("bp504t_u5_5m2", "BP504T", 5, 5, "Write a note on Ultrasound-Assisted Extraction (UAE) and Soxhlet extraction.", TopicPriority.IMPORTANT, "RGUHS 2020, 2022", listOf(
                "Cavitation mechanism, Soxhlet siphon cycle, pros & cons."
            ))
        ),
        twoMarkQuestions = listOf(
            ExamQuestion("bp504t_u5_2m1", "BP504T", 5, 2, "Give the critical temperature and pressure of CO2 used in SFE.", TopicPriority.VERY_IMPORTANT, "RGUHS 2021, 2024", listOf(
                "Critical temperature (Tc) = 31.1°C; Critical pressure (Pc) = 73.8 bar (7.38 MPa)."
            )),
            ExamQuestion("bp504t_u5_2m2", "BP504T", 5, 2, "Why is GC-MS preferred over HPLC for volatile oil analysis?", TopicPriority.IMPORTANT, "RGUHS 2022", listOf(
                "Volatile oils vaporize readily without decomposition, allowing high-resolution capillary GC separation and instant MS library matching."
            ))
        ),
        shortNotes = listOf(
            ShortNote("bp504t_u5_sn1", "Application of Spectroscopy in Structure Elucidation", TopicPriority.MODERATE, "RGUHS 2021", listOf(
                "UV -> conjugation; IR -> functional groups (OH, C=O); NMR -> stereochemistry & skeleton; MS -> exact mass."
            ))
        ),
        mcqs = listOf(
            McqQuestion("bp504t_u5_q1", "BP504T", 5, "Which solvent is most commonly used in Supercritical Fluid Extraction of herbal thermolabile compounds?", listOf("Water", "Carbon dioxide (CO2)", "Diethyl ether", "Acetone"), 1, "Supercritical CO2 operates near room temperature (31.1°C) and leaves no toxic residue."),
            McqQuestion("bp504t_u5_q2", "BP504T", 5, "Ultrasound-assisted extraction (UAE) enhances phytoconstituent release primarily via:", listOf("Acoustic cavitation", "Magnetic resonance", "Sublimation", "Ion exchange"), 0, "Ultrasonic waves create microbubbles that implode (cavitation), disrupting plant cell walls."),
            McqQuestion("bp504t_u5_q3", "BP504T", 5, "Which hyphenated technique is ideal for fingerprinting essential/volatile oil constituents?", listOf("GC-MS", "Flame photometry", "Karl Fischer", "Polarimetry"), 0, "GC-MS separates volatile terpenes and identifies each peak by mass spectrum.")
        ),
        quickRevisionNotes = listOf(
            "SFE CO2: Tc = 31.1°C, Pc = 73.8 bar; green extraction for volatile oils & caffeine.",
            "UAE = Cavitation | MAE = Microwave dipole rotation | HPTLC = Herbal fingerprinting.",
            "GC-MS = Volatile oils | HPLC = Non-volatile markers (Taxol, Curcumin)."
        )
    )
}
