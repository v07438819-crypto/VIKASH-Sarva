package com.example.data

import com.example.model.DayOfWeekTab
import com.example.model.DigitalLibraryItem
import com.example.model.LibraryResourceType
import com.example.model.NoticeCategory
import com.example.model.NoticeItem
import com.example.model.QuizQuestion
import com.example.model.QuizTopic
import com.example.model.SchoolClass
import com.example.model.SchoolContactInfo
import com.example.model.StudyMaterial
import com.example.model.StudySubject
import com.example.model.TimetablePeriod

object SchoolDataRepository {

    val schoolClasses: List<SchoolClass> = listOf(
        SchoolClass("class_6", "Class 6 — Section A", "Class 6", "A", "Mrs. Anjali Deshmukh", "Room 101"),
        SchoolClass("class_7", "Class 7 — Section A", "Class 7", "A", "Mr. Rajesh Verma", "Room 104"),
        SchoolClass("class_8", "Class 8 — Section A", "Class 8", "A", "Mrs. Kavita Sharma", "Room 108"),
        SchoolClass("class_9", "Class 9 — Section A", "Class 9", "A", "Mr. Sandeep Tiwari", "Room 201"),
        SchoolClass("class_10", "Class 10 — Section A", "Class 10", "A", "Mrs. Meenakshi Patel", "Room 204"),
        SchoolClass("class_11", "Class 11 — Science", "Class 11", "Sci-A", "Dr. Vivek Nair", "Room 302"),
        SchoolClass("class_12", "Class 12 — Science", "Class 12", "Sci-A", "Mr. Arvind Kulkarni", "Room 305")
    )

    val initialNotices: List<NoticeItem> = listOf(
        NoticeItem(
            id = "notice_1",
            title = "Pre-Board & Winter Assessment Schedule Released",
            summary = "Pre-Board examinations for Classes 10 & 12 begin from December 7. Morning shift starts at 8:30 AM.",
            body = "All students of Classes 10 and 12 are informed that the Pre-Board Examinations will commence on Monday, December 7, 2026. Reporting time is 8:15 AM in proper winter school uniform with school ID card. Practical revision labs remain open after 1:30 PM on weekdays.",
            dateLabel = "26 Nov 2026",
            category = NoticeCategory.EXAM,
            targetAudience = "Classes 10 & 12",
            postedBy = "Examination Cell",
            isPinned = true
        ),
        NoticeItem(
            id = "notice_2",
            title = "School Holiday: Constitution Day Assembly & Cultural Break",
            summary = "Special morning tribute assembly at 8:00 AM today; Saturday Nov 28 declared an academic preparation holiday.",
            body = "Following today's Constitution Day Preamble reading and quiz felicitation, Saturday, November 28, 2026 will be observed as a preparatory holiday for students. Teachers will attend the academic curriculum review workshop from 9:00 AM to 12:30 PM.",
            dateLabel = "26 Nov 2026",
            category = NoticeCategory.HOLIDAY,
            targetAudience = "All Classes & Staff",
            postedBy = "Principal's Office",
            isPinned = true
        ),
        NoticeItem(
            id = "notice_3",
            title = "Parent-Teacher Meeting (PTM) for Classes 6 to 9",
            summary = "PTM scheduled on Saturday, December 5 between 9:00 AM and 1:00 PM in respective classrooms.",
            body = "Parents are requested to meet respective Class Teachers to review Unit Test-2 performance, attendance records, and winter study plans. Students must accompany their parents in school uniform.",
            dateLabel = "24 Nov 2026",
            category = NoticeCategory.ANNOUNCEMENT,
            targetAudience = "Classes 6 – 9",
            postedBy = "Academic Coordinator"
        ),
        NoticeItem(
            id = "notice_4",
            title = "Inter-House Science & Robotics Exhibition",
            summary = "Submit working model abstracts to the Science Lab coordinator by December 2.",
            body = "Swami Atmanand Excellence School is hosting its Annual Science & Innovation Expo on December 14. Teams of 2–3 students across Classes 6–12 may register projects under Clean Energy, Smart Agriculture, or AI & Robotics themes.",
            dateLabel = "22 Nov 2026",
            category = NoticeCategory.EVENT,
            targetAudience = "Classes 6 – 12",
            postedBy = "Science Club"
        ),
        NoticeItem(
            id = "notice_5",
            title = "Winter School Uniform Guidelines",
            summary = "Navy blue school blazer and sweater mandatory from December 1 onward.",
            body = "With morning temperatures dropping, all students are advised to wear the prescribed navy blue SAGES sweater/blazer along with grey trousers/skirt and white shirt starting December 1, 2026.",
            dateLabel = "20 Nov 2026",
            category = NoticeCategory.ANNOUNCEMENT,
            targetAudience = "All Students",
            postedBy = "Discipline Committee"
        ),
        NoticeItem(
            id = "notice_6",
            title = "Christmas & Winter Vacation Dates Announced",
            summary = "Winter break will be observed from December 24, 2026 to January 1, 2027.",
            body = "The school will remain closed for Winter Vacation from Thursday, December 24, 2026 to Friday, January 1, 2027. Regular classes resume on Saturday, January 2, 2027 at 8:00 AM.",
            dateLabel = "18 Nov 2026",
            category = NoticeCategory.HOLIDAY,
            targetAudience = "All Classes & Staff",
            postedBy = "School Administration"
        )
    )

    fun getTimetableFor(classId: String, day: DayOfWeekTab): List<TimetablePeriod> {
        val isSenior = classId == "class_11" || classId == "class_12"
        val isMiddle = classId == "class_6" || classId == "class_7" || classId == "class_8"

        val baseSubjects = when {
            isSenior -> when (day) {
                DayOfWeekTab.MON -> listOf(
                    "Physics" to "Dr. Vivek Nair",
                    "Mathematics" to "Mr. Arvind Kulkarni",
                    "Chemistry" to "Mrs. Sunita Joshi",
                    "English Core" to "Ms. Priya Nair",
                    "Computer Sci." to "Mr. Deepak Sahu",
                    "Physics Lab" to "Dr. Vivek Nair"
                )
                DayOfWeekTab.TUE -> listOf(
                    "Mathematics" to "Mr. Arvind Kulkarni",
                    "Chemistry" to "Mrs. Sunita Joshi",
                    "Physics" to "Dr. Vivek Nair",
                    "Computer Sci." to "Mr. Deepak Sahu",
                    "English Core" to "Ms. Priya Nair",
                    "Chemistry Lab" to "Mrs. Sunita Joshi"
                )
                DayOfWeekTab.WED -> listOf(
                    "Chemistry" to "Mrs. Sunita Joshi",
                    "Physics" to "Dr. Vivek Nair",
                    "Mathematics" to "Mr. Arvind Kulkarni",
                    "Physical Edu." to "Mr. Harish Thakur",
                    "English Core" to "Ms. Priya Nair",
                    "Coding Lab" to "Mr. Deepak Sahu"
                )
                DayOfWeekTab.THU -> listOf(
                    "Mathematics" to "Mr. Arvind Kulkarni",
                    "Physics" to "Dr. Vivek Nair",
                    "English Core" to "Ms. Priya Nair",
                    "Chemistry" to "Mrs. Sunita Joshi",
                    "Computer Sci." to "Mr. Deepak Sahu",
                    "Doubt Clinic" to "Dr. Vivek Nair"
                )
                DayOfWeekTab.FRI -> listOf(
                    "Physics" to "Dr. Vivek Nair",
                    "Chemistry" to "Mrs. Sunita Joshi",
                    "Mathematics" to "Mr. Arvind Kulkarni",
                    "Computer Sci." to "Mr. Deepak Sahu",
                    "Library / Test" to "Mrs. Sunita Joshi",
                    "Sports & Yoga" to "Mr. Harish Thakur"
                )
                DayOfWeekTab.SAT -> listOf(
                    "Weekly Mock" to "Dr. Vivek Nair",
                    "Mathematics" to "Mr. Arvind Kulkarni",
                    "English Core" to "Ms. Priya Nair",
                    "Club Activity" to "All Mentors"
                )
            }
            isMiddle -> when (day) {
                DayOfWeekTab.MON -> listOf(
                    "Mathematics" to "Mrs. Anjali Deshmukh",
                    "Science" to "Mr. Rajesh Verma",
                    "English" to "Ms. Ritu Mishra",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Hindi" to "Mr. Suresh Pandey",
                    "Computer" to "Mr. Deepak Sahu"
                )
                DayOfWeekTab.TUE -> listOf(
                    "Science" to "Mr. Rajesh Verma",
                    "Mathematics" to "Mrs. Anjali Deshmukh",
                    "Hindi" to "Mr. Suresh Pandey",
                    "English" to "Ms. Ritu Mishra",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Art & Craft" to "Mrs. Neetu Soni"
                )
                DayOfWeekTab.WED -> listOf(
                    "English" to "Ms. Ritu Mishra",
                    "Mathematics" to "Mrs. Anjali Deshmukh",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Science Lab" to "Mr. Rajesh Verma",
                    "Sanskrit / Hindi" to "Mr. Suresh Pandey",
                    "Games & PT" to "Mr. Harish Thakur"
                )
                DayOfWeekTab.THU -> listOf(
                    "Mathematics" to "Mrs. Anjali Deshmukh",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Science" to "Mr. Rajesh Verma",
                    "English" to "Ms. Ritu Mishra",
                    "Computer Lab" to "Mr. Deepak Sahu",
                    "Hindi" to "Mr. Suresh Pandey"
                )
                DayOfWeekTab.FRI -> listOf(
                    "Science" to "Mr. Rajesh Verma",
                    "English" to "Ms. Ritu Mishra",
                    "Mathematics" to "Mrs. Anjali Deshmukh",
                    "Hindi" to "Mr. Suresh Pandey",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Library" to "Mrs. Kavita Sharma"
                )
                DayOfWeekTab.SAT -> listOf(
                    "Mathematics" to "Mrs. Anjali Deshmukh",
                    "Science Quiz" to "Mr. Rajesh Verma",
                    "English Spoken" to "Ms. Ritu Mishra",
                    "House Activity" to "All Mentors"
                )
            }
            else -> when (day) { // Classes 9 & 10
                DayOfWeekTab.MON -> listOf(
                    "Mathematics" to "Mrs. Meenakshi Patel",
                    "Science" to "Mr. Sandeep Tiwari",
                    "English" to "Ms. Priya Nair",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Hindi" to "Mr. Suresh Pandey",
                    "IT / Coding" to "Mr. Deepak Sahu"
                )
                DayOfWeekTab.TUE -> listOf(
                    "Science" to "Mr. Sandeep Tiwari",
                    "Mathematics" to "Mrs. Meenakshi Patel",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "English" to "Ms. Priya Nair",
                    "Hindi" to "Mr. Suresh Pandey",
                    "Science Lab" to "Mr. Sandeep Tiwari"
                )
                DayOfWeekTab.WED -> listOf(
                    "Mathematics" to "Mrs. Meenakshi Patel",
                    "English" to "Ms. Priya Nair",
                    "Science" to "Mr. Sandeep Tiwari",
                    "Hindi" to "Mr. Suresh Pandey",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Physical Edu." to "Mr. Harish Thakur"
                )
                DayOfWeekTab.THU -> listOf(
                    "Social Science" to "Mrs. Kavita Sharma",
                    "Mathematics" to "Mrs. Meenakshi Patel",
                    "Science" to "Mr. Sandeep Tiwari",
                    "IT / Coding" to "Mr. Deepak Sahu",
                    "English" to "Ms. Priya Nair",
                    "Board Prep" to "Mrs. Meenakshi Patel"
                )
                DayOfWeekTab.FRI -> listOf(
                    "Science" to "Mr. Sandeep Tiwari",
                    "Mathematics" to "Mrs. Meenakshi Patel",
                    "Hindi" to "Mr. Suresh Pandey",
                    "Social Science" to "Mrs. Kavita Sharma",
                    "English" to "Ms. Priya Nair",
                    "Library / Test" to "Ms. Priya Nair"
                )
                DayOfWeekTab.SAT -> listOf(
                    "Practice Test" to "Mrs. Meenakshi Patel",
                    "Science Lab" to "Mr. Sandeep Tiwari",
                    "English Lab" to "Ms. Priya Nair",
                    "Eco & Robotics" to "Mr. Deepak Sahu"
                )
            }
        }

        val room = schoolClasses.find { it.id == classId }?.room ?: "Room 204"
        val slots = listOf(
            "08:15 – 09:00 AM",
            "09:00 – 09:45 AM",
            "09:45 – 10:30 AM",
            "10:50 – 11:35 AM",
            "11:35 – 12:20 PM",
            "12:20 – 01:05 PM"
        )

        val result = mutableListOf<TimetablePeriod>()
        baseSubjects.forEachIndexed { index, pair ->
            if (index == 3) {
                result.add(
                    TimetablePeriod(
                        periodNumber = 0,
                        timeRange = "10:30 – 10:50 AM",
                        subject = "",
                        teacherName = "",
                        roomNumber = "",
                        isBreak = true,
                        breakLabel = "Morning Recess Break (20 mins)"
                    )
                )
            }
            val periodRoom = when {
                pair.first.contains("Lab", ignoreCase = true) || pair.first.contains("Computer", ignoreCase = true) || pair.first.contains("Coding", ignoreCase = true) -> "Lab Block"
                pair.first.contains("Library", ignoreCase = true) -> "Central Library"
                pair.first.contains("Sports", ignoreCase = true) || pair.first.contains("Games", ignoreCase = true) || pair.first.contains("Physical", ignoreCase = true) -> "Sports Ground"
                else -> room
            }
            result.add(
                TimetablePeriod(
                    periodNumber = index + 1,
                    timeRange = slots.getOrElse(index) { "01:05 – 01:45 PM" },
                    subject = pair.first,
                    teacherName = pair.second,
                    roomNumber = periodRoom
                )
            )
        }
        return result
    }

    val studyMaterials: List<StudyMaterial> = listOf(
        StudyMaterial(
            id = "pdf_math_quad",
            title = "Quadratic Equations & Discriminant Guide",
            subject = StudySubject.MATHEMATICS,
            classRange = "Class 10",
            chapterLabel = "Chapter 4 • Algebra",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Complete revision notes on standard quadratic form ax^2 + bx + c = 0, factorization, completing the square, quadratic formula, and nature of roots.",
            keyPoints = listOf(
                "A quadratic equation has at most two real roots when degree = 2 and a != 0.",
                "Discriminant D = b^2 - 4ac determines whether roots are distinct, equal, or non-real.",
                "Sum of roots = -b/a and Product of roots = c/a.",
                "Always verify word-problem roots against physical constraints (e.g., positive length/time)."
            ),
            formulasOrRules = listOf(
                "Standard Form: ax^2 + bx + c = 0  (a != 0)",
                "Quadratic Formula: x = (-b +/- sqrt(b^2 - 4ac)) / 2a",
                "D > 0 : Two distinct real roots | D = 0 : Equal real roots | D < 0 : No real roots"
            ),
            workedExampleTitle = "Solved Example: Find the nature of roots of 2x^2 - 6x + 3 = 0",
            workedExampleBody = "Here a = 2, b = -6, c = 3.\nD = (-6)^2 - 4(2)(3) = 36 - 24 = 12.\nSince D > 0, the equation has two distinct real roots:\nx = (6 +/- sqrt(12)) / 4 = (3 +/- sqrt(3)) / 2."
        ),
        StudyMaterial(
            id = "pdf_math_trig",
            title = "Trigonometric Identities & Heights",
            subject = StudySubject.MATHEMATICS,
            classRange = "Classes 10 – 11",
            chapterLabel = "Chapter 8 • Trigonometry",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Essential right-triangle ratios, standard angle values (0 to 90 degrees), Pythagorean identities, and angle of elevation/depression applications.",
            keyPoints = listOf(
                "sin(theta) and cos(theta) never exceed 1 for acute angles.",
                "tan(theta) = sin(theta) / cos(theta), undefined at 90 degrees.",
                "Use angle of elevation when looking upward from horizontal line of sight."
            ),
            formulasOrRules = listOf(
                "sin^2(A) + cos^2(A) = 1",
                "1 + tan^2(A) = sec^2(A)",
                "1 + cot^2(A) = cosec^2(A)"
            ),
            workedExampleTitle = "Solved Example: Tower height at 30 deg elevation",
            workedExampleBody = "A point on the ground is 30 m away from the base of a tower. Angle of elevation is 30 deg.\ntan(30) = Height / 30 => 1/sqrt(3) = h / 30\nh = 30 / sqrt(3) = 10*sqrt(3) = 17.32 meters."
        ),
        StudyMaterial(
            id = "pdf_sci_light",
            title = "Light: Reflection, Mirrors & Lenses",
            subject = StudySubject.SCIENCE,
            classRange = "Classes 8 – 10",
            chapterLabel = "Chapter 9 • Physics",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Structured notes covering spherical mirrors, sign conventions, mirror & lens formulas, magnification, and Snell's law of refraction.",
            keyPoints = listOf(
                "Concave mirrors form real inverted images except when object is between P and F.",
                "Convex mirrors always produce virtual, erect, and diminished images (rear-view mirrors).",
                "Focal length of concave mirror/lens is negative; convex mirror/lens is positive."
            ),
            formulasOrRules = listOf(
                "Mirror Formula: 1/f = 1/v + 1/u",
                "Lens Formula: 1/f = 1/v - 1/u",
                "Power of Lens: P = 1 / f(in meters) Dioptre (D)"
            ),
            workedExampleTitle = "Solved Example: Power of convex lens with f = +25 cm",
            workedExampleBody = "Convert focal length to meters: f = +0.25 m.\nP = 1 / 0.25 = +4.0 D.\nPositive sign confirms a converging (convex) lens."
        ),
        StudyMaterial(
            id = "pdf_sci_chem",
            title = "Acids, Bases, Salts & pH Scale",
            subject = StudySubject.SCIENCE,
            classRange = "Classes 7 – 10",
            chapterLabel = "Chapter 2 • Chemistry",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Comprehensive chemistry sheet on natural & synthetic indicators, neutralization reactions, pH in daily life, and industrial salts.",
            keyPoints = listOf(
                "Acids turn blue litmus red and release H+ ions in aqueous solution.",
                "Neutral solutions have pH = 7; acidic < 7; basic > 7.",
                "Tooth enamel starts corroding when mouth pH drops below 5.5."
            ),
            formulasOrRules = listOf(
                "Neutralization: Acid + Base -> Salt + Water",
                "Baking Soda: NaHCO3 | Washing Soda: Na2CO3.10H2O",
                "Plaster of Paris: CaSO4 . 1/2 H2O"
            ),
            workedExampleTitle = "Solved Example: Reaction of Zinc with Dilute H2SO4",
            workedExampleBody = "Zn(s) + H2SO4(aq) -> ZnSO4(aq) + H2(g)\nHydrogen gas evolves and burns with a characteristic 'pop' sound near a candle."
        ),
        StudyMaterial(
            id = "pdf_eng_grammar",
            title = "Active-Passive Voice & Reported Speech",
            subject = StudySubject.ENGLISH,
            classRange = "Classes 6 – 12",
            chapterLabel = "Grammar Mastery",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Clear transformation tables for converting sentences across tenses in Active/Passive Voice and Direct/Indirect Speech for board exams.",
            keyPoints = listOf(
                "In passive voice, the object of the active verb becomes the subject.",
                "Past participle (V3) is always used in passive constructions.",
                "In indirect speech, tense shifts back one step when reporting verb is in past tense."
            ),
            formulasOrRules = listOf(
                "Simple Present Passive: is/am/are + V3",
                "Present Continuous Passive: is/am/are + being + V3",
                "Universal truths in Indirect Speech retain Present Simple tense."
            ),
            workedExampleTitle = "Solved Example: Direct to Indirect Speech",
            workedExampleBody = "Direct: The teacher said, 'Honesty is the best policy.'\nIndirect: The teacher said that honesty is the best policy.\nDirect: Riya said, 'I finished my notes.' -> Riya said that she had finished her notes."
        ),
        StudyMaterial(
            id = "pdf_sst_const",
            title = "Indian Constitution & Federalism Notes",
            subject = StudySubject.SOCIAL_SCIENCE,
            classRange = "Classes 8 – 10",
            chapterLabel = "Civics • Unit 2",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Quick revision guide on Fundamental Rights, Directive Principles, three-tier Panchayati Raj system, and Union/State/Concurrent Lists.",
            keyPoints = listOf(
                "Constitution of India was adopted on 26 Nov 1949 and enforced on 26 Jan 1950.",
                "73rd & 74th Amendments strengthened local rural and urban self-government.",
                "Concurrent List subjects (Education, Forests) allow laws by both Centre and States."
            ),
            formulasOrRules = listOf(
                "Union List: Defence, Foreign Affairs, Railways, Banking",
                "State List: Police, Public Health, Agriculture",
                "Concurrent List: Education, Forests, Marriage, Adoption"
            ),
            workedExampleTitle = "Exam Focus: 6 Fundamental Rights Summary",
            workedExampleBody = "1. Right to Equality (Art 14-18)\n2. Right to Freedom (Art 19-22)\n3. Right against Exploitation (Art 23-24)\n4. Right to Freedom of Religion (Art 25-28)\n5. Cultural & Educational Rights (Art 29-30)\n6. Right to Constitutional Remedies (Art 32)"
        ),
        StudyMaterial(
            id = "pdf_hindi_vyakaran",
            title = "Hindi Vyakaran: Samas, Sandhi & Alankar",
            subject = StudySubject.HINDI,
            classRange = "Classes 6 – 12",
            chapterLabel = "Vyakaran • Unit 1",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Structured Hindi grammar notes covering 6 types of Samas, Swar/Vyanjan/Visarga Sandhi rules, and major Shabd/Arth Alankars.",
            keyPoints = listOf(
                "Samas combines two or more words to form a concise meaningful compound word.",
                "Dvandva Samas gives equal importance to both terms (e.g., Mata-Pita).",
                "Upma Alankar compares two distinct objects using words like 'sa', 'se', 'sam'."
            ),
            formulasOrRules = listOf(
                "Dirgha Sandhi: a/aa + a/aa = aa (Vidya + Alaya = Vidyalaya)",
                "Guna Sandhi: a + i = e (Sura + Indra = Surendra)",
                "Samas Types: Avyayibhav, Tatpurush, Karmadharay, Dvigu, Dvandva, Bahuvrihi"
            ),
            workedExampleTitle = "Solved Example: Identify Samas & Vigrah",
            workedExampleBody = "1. Neelkamal -> Neela hai jo Kamal (Karmadharay Samas)\n2. Panchavati -> Paanch Vaton ka Samuh (Dvigu Samas)\n3. Dashanan -> Das hain Aanan jiske arthath Ravan (Bahuvrihi Samas)"
        ),
        StudyMaterial(
            id = "pdf_comp_python",
            title = "Python Basics, Loops & Functions",
            subject = StudySubject.COMPUTER,
            classRange = "Classes 9 – 12",
            chapterLabel = "Computer Science",
            fileSizeLabel = "3 Pages • PDF",
            updatedDate = "Nov 2026",
            overview = "Clean programming handout covering Python data types, list slicing, conditional logic, for/while loops, and user-defined functions.",
            keyPoints = listOf(
                "Lists are mutable [1, 2, 3] while Tuples are immutable (1, 2, 3).",
                "range(start, stop, step) excludes the stop index.",
                "Indentation (4 spaces) defines code blocks in Python."
            ),
            formulasOrRules = listOf(
                "List Slicing: arr[start:end:step]",
                "Dictionary Lookup: dict.get(key, default)",
                "Function Def: def calc_avg(nums): return sum(nums) / len(nums)"
            ),
            workedExampleTitle = "Solved Example: Sum of Even Numbers 1 to 10",
            workedExampleBody = "total = 0\nfor n in range(2, 11, 2):\n    total += n\nprint(total)  # Output: 30"
        )
    )

    val quizTopics: List<QuizTopic> = listOf(
        QuizTopic(
            id = "quiz_math",
            title = "Algebra & Geometry Sprint",
            subject = StudySubject.MATHEMATICS,
            classLevel = "Classes 8 – 10",
            difficulty = "Medium",
            durationMinutes = 5,
            description = "Test quadratic roots, triangles, coordinate geometry, and trigonometry basics.",
            questions = listOf(
                QuizQuestion(
                    id = "qm1",
                    prompt = "For the quadratic equation x^2 - 5x + 6 = 0, what are the roots?",
                    options = listOf("2 and 3", "-2 and -3", "1 and 6", "2 and -3"),
                    correctIndex = 0,
                    explanation = "Factoring x^2 - 5x + 6 = (x - 2)(x - 3) = 0 gives roots x = 2 and x = 3."
                ),
                QuizQuestion(
                    id = "qm2",
                    prompt = "What is the value of sin^2(45 deg) + cos^2(45 deg)?",
                    options = listOf("0", "1/2", "1", "sqrt(2)"),
                    correctIndex = 2,
                    explanation = "By the fundamental Pythagorean trigonometric identity, sin^2(A) + cos^2(A) = 1 for any angle A."
                ),
                QuizQuestion(
                    id = "qm3",
                    prompt = "If the discriminant D = b^2 - 4ac is equal to 0, the quadratic equation has:",
                    options = listOf(
                        "No real roots",
                        "Two distinct real roots",
                        "Two equal real roots",
                        "Three complex roots"
                    ),
                    correctIndex = 2,
                    explanation = "When D = 0, the quadratic formula reduces to x = -b / (2a), producing two equal real roots."
                ),
                QuizQuestion(
                    id = "qm4",
                    prompt = "What is the distance between points A(0, 0) and B(3, 4)?",
                    options = listOf("5 units", "7 units", "12 units", "25 units"),
                    correctIndex = 0,
                    explanation = "Using the distance formula sqrt((3-0)^2 + (4-0)^2) = sqrt(9 + 16) = sqrt(25) = 5 units."
                ),
                QuizQuestion(
                    id = "qm5",
                    prompt = "The sum of the interior angles of a regular pentagon is:",
                    options = listOf("360 deg", "450 deg", "540 deg", "720 deg"),
                    correctIndex = 2,
                    explanation = "Sum of interior angles = (n - 2) * 180 = (5 - 2) * 180 = 540 degrees."
                )
            )
        ),
        QuizTopic(
            id = "quiz_science",
            title = "General Science & Physics Lab",
            subject = StudySubject.SCIENCE,
            classLevel = "Classes 7 – 10",
            difficulty = "Easy–Med",
            durationMinutes = 5,
            description = "Covers optics, pH scale, chemical reactions, and cell biology essentials.",
            questions = listOf(
                QuizQuestion(
                    id = "qs1",
                    prompt = "Which mirror is used as a rear-view mirror in vehicles to provide a wider field of view?",
                    options = listOf("Plane mirror", "Concave mirror", "Convex mirror", "Parabolic mirror"),
                    correctIndex = 2,
                    explanation = "A convex mirror always forms an erect, diminished image and covers a wider field of view."
                ),
                QuizQuestion(
                    id = "qs2",
                    prompt = "Pure distilled water at 25 degrees Celsius has a pH value of:",
                    options = listOf("0", "5.5", "7", "14"),
                    correctIndex = 2,
                    explanation = "Pure water is neutral with equal H+ and OH- ion concentrations, giving pH = 7."
                ),
                QuizQuestion(
                    id = "qs3",
                    prompt = "Which organelle is known as the 'Powerhouse of the Cell'?",
                    options = listOf("Ribosome", "Mitochondria", "Golgi apparatus", "Lysosome"),
                    correctIndex = 1,
                    explanation = "Mitochondria generate most of the cell's supply of ATP (energy currency) through cellular respiration."
                ),
                QuizQuestion(
                    id = "qs4",
                    prompt = "What is the SI unit of electrical resistance?",
                    options = listOf("Ampere", "Volt", "Watt", "Ohm"),
                    correctIndex = 3,
                    explanation = "Electrical resistance is measured in Ohms (symbol Omega), named after Georg Simon Ohm."
                ),
                QuizQuestion(
                    id = "qs5",
                    prompt = "Which gas is released when zinc reacts with dilute hydrochloric acid?",
                    options = listOf("Oxygen", "Carbon dioxide", "Hydrogen", "Nitrogen"),
                    correctIndex = 2,
                    explanation = "Zn + 2HCl -> ZnCl2 + H2(g). Active metals displace hydrogen gas from dilute acids."
                )
            )
        ),
        QuizTopic(
            id = "quiz_english",
            title = "English Grammar & Vocabulary",
            subject = StudySubject.ENGLISH,
            classLevel = "Classes 6 – 12",
            difficulty = "Easy",
            durationMinutes = 4,
            description = "Practice tenses, passive voice, prepositions, and sentence correction.",
            questions = listOf(
                QuizQuestion(
                    id = "qe1",
                    prompt = "Choose the correct passive form: 'The students planted fifty saplings.'",
                    options = listOf(
                        "Fifty saplings are planted by the students.",
                        "Fifty saplings were planted by the students.",
                        "Fifty saplings have been planted by the students.",
                        "Fifty saplings was planted by the students."
                    ),
                    correctIndex = 1,
                    explanation = "'Planted' is Simple Past; its plural passive form uses 'were + V3' (were planted)."
                ),
                QuizQuestion(
                    id = "qe2",
                    prompt = "Fill in the blank: 'Neither the captain nor the players ___ late for practice.'",
                    options = listOf("was", "is", "were", "has been"),
                    correctIndex = 2,
                    explanation = "With 'neither...nor', the verb agrees with the nearer subject ('players', plural -> 'were')."
                ),
                QuizQuestion(
                    id = "qe3",
                    prompt = "Identify the synonym of 'Diligent':",
                    options = listOf("Careless", "Hardworking", "Hesitant", "Temporary"),
                    correctIndex = 1,
                    explanation = "'Diligent' means showing steady, earnest, and energetic effort — i.e., hardworking."
                ),
                QuizQuestion(
                    id = "qe4",
                    prompt = "Choose the correct preposition: 'She is proficient ___ Mathematics.'",
                    options = listOf("on", "at", "in", "by"),
                    correctIndex = 2,
                    explanation = "The standard collocation is 'proficient in' a subject or skill."
                ),
                QuizQuestion(
                    id = "qe5",
                    prompt = "Convert to indirect speech: He said, 'I am reading a novel.'",
                    options = listOf(
                        "He said that he is reading a novel.",
                        "He said that he was reading a novel.",
                        "He told that he reads a novel.",
                        "He says that he was reading a novel."
                    ),
                    correctIndex = 1,
                    explanation = "Present continuous ('am reading') shifts to past continuous ('was reading') after past reporting verb 'said'."
                )
            )
        ),
        QuizTopic(
            id = "quiz_sst",
            title = "Indian Civics & History Quiz",
            subject = StudySubject.SOCIAL_SCIENCE,
            classLevel = "Classes 8 – 10",
            difficulty = "Medium",
            durationMinutes = 4,
            description = "Strengthen your knowledge of the Indian Constitution, Geography, and History.",
            questions = listOf(
                QuizQuestion(
                    id = "qc1",
                    prompt = "On which date is Constitution Day (Samvidhan Divas) celebrated in India?",
                    options = listOf("15 August", "26 January", "26 November", "2 October"),
                    correctIndex = 2,
                    explanation = "The Constituent Assembly adopted the Constitution of India on 26 November 1949."
                ),
                QuizQuestion(
                    id = "qc2",
                    prompt = "Which Constitutional Amendment introduced the three-tier Panchayati Raj system?",
                    options = listOf("42nd Amendment", "73rd Amendment", "86th Amendment", "101st Amendment"),
                    correctIndex = 1,
                    explanation = "The 73rd Constitutional Amendment Act (1992) gave constitutional status to Panchayati Raj institutions."
                ),
                QuizQuestion(
                    id = "qc3",
                    prompt = "Education falls under which list of the Seventh Schedule of the Indian Constitution?",
                    options = listOf("Union List", "State List", "Concurrent List", "Residuary List"),
                    correctIndex = 2,
                    explanation = "Education is in the Concurrent List, allowing both Parliament and State Legislatures to frame laws."
                ),
                QuizQuestion(
                    id = "qc4",
                    prompt = "Which river is known as the 'Lifeline of Chhattisgarh'?",
                    options = listOf("Mahanadi", "Godavari", "Narmada", "Yamuna"),
                    correctIndex = 0,
                    explanation = "The Mahanadi River originates in Dhamtari district and sustains agriculture across Chhattisgarh."
                ),
                QuizQuestion(
                    id = "qc5",
                    prompt = "Who was the Chairman of the Drafting Committee of the Indian Constitution?",
                    options = listOf("Dr. Rajendra Prasad", "Dr. B.R. Ambedkar", "Sardar Vallabhbhai Patel", "Maulana Azad"),
                    correctIndex = 1,
                    explanation = "Dr. Bhimrao Ramji Ambedkar chaired the Drafting Committee of the Indian Constitution."
                )
            )
        ),
        QuizTopic(
            id = "quiz_computer",
            title = "Coding & Digital Literacy",
            subject = StudySubject.COMPUTER,
            classLevel = "Classes 6 – 12",
            difficulty = "Easy–Med",
            durationMinutes = 5,
            description = "Test Python fundamentals, binary logic, networking, and cyber safety.",
            questions = listOf(
                QuizQuestion(
                    id = "qcp1",
                    prompt = "What is the output of Python expression: len([10, 20, 30, 40][1:3])?",
                    options = listOf("1", "2", "3", "4"),
                    correctIndex = 1,
                    explanation = "Slicing [1:3] extracts elements at indices 1 and 2 ([20, 30]), which has length 2."
                ),
                QuizQuestion(
                    id = "qcp2",
                    prompt = "How many bits make 1 Byte?",
                    options = listOf("4 bits", "8 bits", "16 bits", "1024 bits"),
                    correctIndex = 1,
                    explanation = "One byte consists of 8 binary bits (capable of representing 256 values)."
                ),
                QuizQuestion(
                    id = "qcp3",
                    prompt = "Which protocol securely encrypts web traffic between a browser and server?",
                    options = listOf("FTP", "HTTP", "HTTPS", "Telnet"),
                    correctIndex = 2,
                    explanation = "HTTPS (Hypertext Transfer Protocol Secure) uses TLS encryption to protect data in transit."
                ),
                QuizQuestion(
                    id = "qcp4",
                    prompt = "In Python, which data structure is immutable (cannot be modified after creation)?",
                    options = listOf("List", "Dictionary", "Set", "Tuple"),
                    correctIndex = 3,
                    explanation = "Tuples defined with parentheses () are immutable, whereas lists, dicts, and sets are mutable."
                ),
                QuizQuestion(
                    id = "qcp5",
                    prompt = "What does CPU stand for?",
                    options = listOf(
                        "Central Processing Unit",
                        "Computer Personal Unit",
                        "Core Program Utility",
                        "Central Peripheral Unit"
                    ),
                    correctIndex = 0,
                    explanation = "CPU stands for Central Processing Unit — the primary processor executing instructions."
                )
            )
        )
    )

    val schoolContactInfo = SchoolContactInfo(
        schoolName = "Swami Atmanand Excellence School",
        shortCode = "SAGES • Est. 2020",
        affiliationText = "Govt. English Medium Model School • CGBSE & CBSE Affiliated",
        motto = "Knowledge, Character & Service",
        address = "Sector-4, Vidya Nagar Campus, Civil Lines, Raipur, Chhattisgarh – 492001",
        phonePrimary = "+91 771 242 5890",
        phoneOffice = "+91 98261 44710",
        email = "principal.sages@edu-portal.org",
        website = "https://sages-excellence.edu.in",
        officeHours = "Monday – Saturday • 8:00 AM to 2:30 PM",
        principalName = "Dr. Vandana Shrivastava",
        principalDesignation = "Principal, M.Sc., Ph.D. (Education)",
        principalMessage = "Dear Students, Parents, and Faculty,\n\nAt Swami Atmanand Excellence School, our mission is to nurture curious minds with scientific temper, compassionate leadership, and timeless Indian values. Every classroom, laboratory, and digital learning resource on our campus is designed to empower students from every background to dream boldly and achieve academic excellence.\n\nUse this portal daily to stay updated with school circulars, organize your timetable, revise crisp study notes, and challenge yourself with practice quizzes. Wishing you a joyful and purposeful academic year ahead!",
        highlights = listOf(
            "Smart Classrooms" to "Interactive digital boards & audio-visual learning across Classes 6–12",
            "Atal Tinkering & Science Labs" to "Physics, Chemistry, Biology & Robotics labs open for guided projects",
            "Digital Library" to "6,500+ reference titles, competitive exam guides & reading hall",
            "Sports & Co-Curriculars" to "Athletics track, basketball court, yoga, music & debate clubs"
        )
    )

    val digitalLibraryItems: List<DigitalLibraryItem> = listOf(
        DigitalLibraryItem(
            id = "lib_math_exemplar",
            title = "NCERT Exemplar & Problem-Solving E-Book",
            authorOrPublisher = "NCERT & SAGES Math Faculty",
            subject = StudySubject.MATHEMATICS,
            type = LibraryResourceType.EBOOK,
            classRange = "Classes 9 – 10",
            editionLabel = "2026 Revised Edition",
            lengthLabel = "14 Chapters • 240 Pages",
            summary = "Complete digital textbook featuring graded conceptual questions, Higher Order Thinking Skills (HOTS), and board-level proofs.",
            chapters = listOf(
                "Ch 1: Real Numbers & Euclid's Lemma",
                "Ch 2: Polynomials & Factor Theorem",
                "Ch 3: Pair of Linear Equations",
                "Ch 4: Quadratic Equations & Applications",
                "Ch 5: Arithmetic Progressions & Series"
            ),
            sampleExcerpt = "Problem-Solving Strategy:\nWhen solving word problems involving speeds or areas, always define your primary variable clearly with units, translate constraints into a quadratic model ax^2 + bx + c = 0, and verify that negative or extraneous roots are discarded."
        ),
        DigitalLibraryItem(
            id = "lib_math_olympiad",
            title = "Vedic Maths & Olympiad Formula Handbook",
            authorOrPublisher = "SAGES Mathematics Club",
            subject = StudySubject.MATHEMATICS,
            type = LibraryResourceType.REFERENCE,
            classRange = "Classes 6 – 12",
            editionLabel = "Quick Reference Guide",
            lengthLabel = "8 Sections • 68 Pages",
            summary = "Pocket reference compiling rapid mental calculation sutras, mensuration identities, and geometry theorems for NTSE & Olympiads.",
            chapters = listOf(
                "Sec 1: Rapid Squaring & Multiplication Sutras",
                "Sec 2: Triangle Congruence & Similarity Criteria",
                "Sec 3: Circle Chords, Tangents & Cyclic Quads",
                "Sec 4: Surface Areas & Volumes Summary Table"
            ),
            sampleExcerpt = "Quick Mental Sutra — Ekadhikena Purvena:\nTo square any number ending in 5 (e.g., 75^2): multiply the tens digit by the next integer (7 x 8 = 56) and append 25 -> 5625."
        ),
        DigitalLibraryItem(
            id = "lib_sci_physics",
            title = "Foundations of Optics, Electricity & Magnetism",
            authorOrPublisher = "Dr. Vivek Nair • Physics Dept.",
            subject = StudySubject.SCIENCE,
            type = LibraryResourceType.EBOOK,
            classRange = "Classes 10 – 12",
            editionLabel = "SAGES Lab & Theory E-Book",
            lengthLabel = "10 Chapters • 196 Pages",
            summary = "Illustrated E-book explaining ray optics, human eye defects, Ohm's law circuits, magnetic field lines, and practical viva questions.",
            chapters = listOf(
                "Ch 1: Spherical Mirrors & Sign Conventions",
                "Ch 2: Refraction Through Prisms & Lenses",
                "Ch 3: Electric Potential, Resistance & Circuits",
                "Ch 4: Magnetic Effects of Electric Current"
            ),
            sampleExcerpt = "Laboratory Insight:\nIn series circuits, current remains identical across every resistor while voltage divides proportionally (V = I*R). In parallel circuits, potential difference stays constant across each branch."
        ),
        DigitalLibraryItem(
            id = "lib_sci_chem",
            title = "Periodic Table & Chemical Reactions Pocket Atlas",
            authorOrPublisher = "Mrs. Sunita Joshi • Chemistry Dept.",
            subject = StudySubject.SCIENCE,
            type = LibraryResourceType.REFERENCE,
            classRange = "Classes 8 – 12",
            editionLabel = "2026 Lab Reference",
            lengthLabel = "6 Units • 92 Pages",
            summary = "Color-coded periodic trends, valency tables, reactivity series mnemonics, and balanced equation templates for quick exam revision.",
            chapters = listOf(
                "Unit 1: Modern Periodic Trends & Valency",
                "Unit 2: Reactivity Series & Displacement Rules",
                "Unit 3: Common Industrial Compounds & Uses",
                "Unit 4: Carbon Compounds & Functional Groups"
            ),
            sampleExcerpt = "Reactivity Mnemonic:\nK > Na > Ca > Mg > Al > Zn > Fe > Pb > [H] > Cu > Hg > Ag > Au.\nMetals above Hydrogen displace H2 gas from dilute acids; metals below Copper do not."
        ),
        DigitalLibraryItem(
            id = "lib_eng_comp",
            title = "High School English Grammar & Composition",
            authorOrPublisher = "Ms. Priya Nair • Humanities Dept.",
            subject = StudySubject.ENGLISH,
            type = LibraryResourceType.EBOOK,
            classRange = "Classes 6 – 12",
            editionLabel = "Comprehensive E-Book",
            lengthLabel = "12 Units • 210 Pages",
            summary = "Structured digital book covering sentence transformation, formal letters, analytical paragraphs, unseen comprehension, and debate writing.",
            chapters = listOf(
                "Unit 1: Tenses, Modals & Subject-Verb Concord",
                "Unit 2: Active-Passive & Reported Speech",
                "Unit 3: Formal Letters, Notices & E-Mails",
                "Unit 4: Analytical Paragraph & Essay Craft"
            ),
            sampleExcerpt = "Writing Precision Tip:\nIn formal correspondence, open directly with your purpose in the first two sentences, maintain an objective tone without contractions, and close with a specific call to action."
        ),
        DigitalLibraryItem(
            id = "lib_sst_atlas",
            title = "Modern India, Constitution & Geography Atlas",
            authorOrPublisher = "Mrs. Kavita Sharma • Social Studies",
            subject = StudySubject.SOCIAL_SCIENCE,
            type = LibraryResourceType.REFERENCE,
            classRange = "Classes 7 – 10",
            editionLabel = "2026 Civics & Map Guide",
            lengthLabel = "9 Modules • 134 Pages",
            summary = "Interactive reference covering freedom struggle timelines, Constitutional articles, river basins of Chhattisgarh & India, and map-work points.",
            chapters = listOf(
                "Mod 1: Freedom Movement Timeline (1857–1947)",
                "Mod 2: Fundamental Rights & Duties Matrix",
                "Mod 3: Major Soil Types & River Basins",
                "Mod 4: Board Map-Work Marking Checklist"
            ),
            sampleExcerpt = "Chhattisgarh Geographic Note:\nThe Mahanadi basin forms the fertile central plain ('Rice Bowl of Central India'), flanked by the Maikal hills to the west and Bastar plateau to the south."
        ),
        DigitalLibraryItem(
            id = "lib_hindi_sahitya",
            title = "Hindi Sahitya, Kavya & Vyakaran Sangrah",
            authorOrPublisher = "Mr. Suresh Pandey • Hindi Dept.",
            subject = StudySubject.HINDI,
            type = LibraryResourceType.EBOOK,
            classRange = "Classes 6 – 12",
            editionLabel = "SAGES Sahitya Edition",
            lengthLabel = "11 Chapters • 164 Pages",
            summary = "Annotated Hindi prose and poetry anthology with Pad-Parichay, Ras, Chhand, Alankar examples, and letter/nibandh templates.",
            chapters = listOf(
                "Adhyay 1: Kabir, Surdas & Tulsidas Pad Vyakhya",
                "Adhyay 2: Ras, Chhand aur Alankar Parichay",
                "Adhyay 3: Sandhi, Samas aur Upsarg-Pratyay",
                "Adhyay 4: Aupcharik Patra & Nibandh Lekhan"
            ),
            sampleExcerpt = "Kavya Saundarya:\nDohe aur chaupaiyon ki vyakhya karte samay Sandarbh (kavi aur path ka naam), Prasang (mukhya bhav), tatha Vishesh (bhasha, ras aur alankar) avashya likhein."
        ),
        DigitalLibraryItem(
            id = "lib_cs_python",
            title = "Python Programming & SQL Reference Manual",
            authorOrPublisher = "Mr. Deepak Sahu • Computer Lab",
            subject = StudySubject.COMPUTER,
            type = LibraryResourceType.EBOOK,
            classRange = "Classes 9 – 12",
            editionLabel = "2026 Coding E-Book",
            lengthLabel = "9 Chapters • 180 Pages",
            summary = "Hands-on coding e-book covering Python data structures, file handling, recursion, SQL queries, and computer networking protocols.",
            chapters = listOf(
                "Ch 1: Python Basics, Loops & Functions",
                "Ch 2: Lists, Tuples, Sets & Dictionaries",
                "Ch 3: CSV & Text File Handling in Python",
                "Ch 4: Relational Databases & SQL SELECT/JOIN"
            ),
            sampleExcerpt = "Clean Python Pattern:\nUse 'with open(\"data.txt\", \"r\") as f:' context managers so file handles close automatically even if an exception occurs during reading."
        ),
        DigitalLibraryItem(
            id = "lib_cs_cyber",
            title = "Digital Citizenship & Cyber Safety Guide",
            authorOrPublisher = "SAGES IT Innovation Cell",
            subject = StudySubject.COMPUTER,
            type = LibraryResourceType.REFERENCE,
            classRange = "Classes 6 – 12",
            editionLabel = "Student Safety Reference",
            lengthLabel = "5 Modules • 48 Pages",
            summary = "Practical reference on strong passwords, recognizing phishing links, ethical AI/citation habits, and safe classroom internet practices.",
            chapters = listOf(
                "Mod 1: Strong Passwords & Two-Factor Auth",
                "Mod 2: Spotting Phishing & Fake Links",
                "Mod 3: Academic Integrity & Digital Citations",
                "Mod 4: Data Privacy on Shared Devices"
            ),
            sampleExcerpt = "Cyber Hygiene Rule:\nNever reuse school portal passwords across external websites, verify HTTPS padlocks before entering credentials, and log out after using shared computer lab terminals."
        )
    )
}
