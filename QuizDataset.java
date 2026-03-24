package healthquiz;

import java.util.ArrayList;
import java.util.List;

/**
 * Dataset containing 40+ health quiz questions across multiple categories.
 * Categories: Nutrition, Fitness, Mental Health, General Health, First Aid
 */
public class QuizDataset {

    public static List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();

        // ─────────────────────────────────────────────
        // CATEGORY: Nutrition (12 questions)
        // ─────────────────────────────────────────────

        questions.add(new Question(1, "Nutrition", "EASY",
            "How many glasses of water should an average adult drink per day?",
            new String[]{"2-3 glasses", "4-5 glasses", "8-10 glasses", "15-20 glasses"},
            2,
            "Health guidelines recommend 8-10 glasses (about 2 litres) of water daily for proper hydration."));

        questions.add(new Question(2, "Nutrition", "EASY",
            "Which vitamin is primarily obtained from sunlight?",
            new String[]{"Vitamin A", "Vitamin B12", "Vitamin C", "Vitamin D"},
            3,
            "Vitamin D is synthesized by the skin when exposed to UVB rays from sunlight."));

        questions.add(new Question(3, "Nutrition", "EASY",
            "Which macronutrient provides the most energy per gram?",
            new String[]{"Carbohydrates", "Proteins", "Fats", "Fiber"},
            2,
            "Fats provide 9 kcal per gram, compared to 4 kcal/g for carbohydrates and proteins."));

        questions.add(new Question(4, "Nutrition", "MEDIUM",
            "What is the recommended daily intake of fiber for adults?",
            new String[]{"5–10 grams", "15–20 grams", "25–38 grams", "50–60 grams"},
            2,
            "Adults should consume 25–38 grams of dietary fiber daily to support digestion and heart health."));

        questions.add(new Question(5, "Nutrition", "MEDIUM",
            "Which mineral is essential for healthy bone formation?",
            new String[]{"Iron", "Calcium", "Zinc", "Sodium"},
            1,
            "Calcium is the primary mineral in bones and teeth, essential for bone strength and density."));

        questions.add(new Question(6, "Nutrition", "MEDIUM",
            "Which food group is the richest source of Omega-3 fatty acids?",
            new String[]{"Red meat", "Dairy products", "Fatty fish", "Leafy vegetables"},
            2,
            "Fatty fish like salmon, mackerel, and sardines are the richest dietary sources of Omega-3 fatty acids."));

        questions.add(new Question(7, "Nutrition", "MEDIUM",
            "What does BMI stand for?",
            new String[]{"Body Mass Index", "Bone Mineral Intake", "Basic Metabolic Indicator", "Blood Mineral Index"},
            0,
            "BMI (Body Mass Index) is a measure of body fat based on height and weight."));

        questions.add(new Question(8, "Nutrition", "HARD",
            "Which vitamin deficiency causes Scurvy?",
            new String[]{"Vitamin A", "Vitamin B6", "Vitamin C", "Vitamin K"},
            2,
            "Scurvy is caused by Vitamin C (ascorbic acid) deficiency, leading to collagen synthesis failure."));

        questions.add(new Question(9, "Nutrition", "HARD",
            "What is the glycemic index (GI) used to measure?",
            new String[]{"Fat content in food", "Speed at which food raises blood sugar", "Protein quality score", "Vitamin density of food"},
            1,
            "The glycemic index measures how quickly a carbohydrate-containing food raises blood glucose levels."));

        questions.add(new Question(10, "Nutrition", "HARD",
            "Which amino acid is considered 'essential' and must be obtained from diet?",
            new String[]{"Alanine", "Glutamine", "Lysine", "Serine"},
            2,
            "Lysine is an essential amino acid that the body cannot synthesize; it must come from dietary sources."));

        questions.add(new Question(11, "Nutrition", "EASY",
            "Which fruit is known to be highest in Vitamin C?",
            new String[]{"Apple", "Banana", "Orange", "Guava"},
            3,
            "Guava has one of the highest Vitamin C contents among fruits—about 228 mg per 100g."));

        questions.add(new Question(12, "Nutrition", "MEDIUM",
            "What is the main function of iron in the body?",
            new String[]{"Regulate blood pressure", "Carry oxygen in red blood cells", "Build strong bones", "Produce insulin"},
            1,
            "Iron is a core component of hemoglobin in red blood cells, which carries oxygen throughout the body."));

        // ─────────────────────────────────────────────
        // CATEGORY: Fitness (10 questions)
        // ─────────────────────────────────────────────

        questions.add(new Question(13, "Fitness", "EASY",
            "How many minutes of moderate exercise per week is recommended for adults?",
            new String[]{"30 minutes", "60 minutes", "150 minutes", "300 minutes"},
            2,
            "WHO recommends at least 150 minutes of moderate-intensity aerobic activity per week for adults."));

        questions.add(new Question(14, "Fitness", "EASY",
            "Which type of exercise primarily improves cardiovascular health?",
            new String[]{"Weight lifting", "Stretching", "Aerobic exercise", "Balance training"},
            2,
            "Aerobic exercise (cardio) like running, cycling, and swimming strengthens the heart and lungs."));

        questions.add(new Question(15, "Fitness", "MEDIUM",
            "What does 'DOMS' stand for in fitness?",
            new String[]{"Daily Output Measurement System", "Delayed Onset Muscle Soreness", "Duration Of Muscle Strength", "Direct Output Muscle Score"},
            1,
            "DOMS (Delayed Onset Muscle Soreness) is muscle pain that occurs 24-72 hours after intense exercise."));

        questions.add(new Question(16, "Fitness", "MEDIUM",
            "What is the target heart rate zone for moderate-intensity exercise?",
            new String[]{"40-50% of max HR", "50-70% of max HR", "80-95% of max HR", "95-100% of max HR"},
            1,
            "Moderate-intensity exercise targets 50-70% of your maximum heart rate (220 minus your age)."));

        questions.add(new Question(17, "Fitness", "MEDIUM",
            "Which muscle is commonly called the 'core'?",
            new String[]{"Biceps", "Quadriceps", "Abdominal and lower back muscles", "Hamstrings"},
            2,
            "The 'core' refers to the group of muscles in the abdomen, lower back, pelvis, and hips."));

        questions.add(new Question(18, "Fitness", "HARD",
            "What energy system provides fuel for high-intensity activities lasting 10-30 seconds?",
            new String[]{"Aerobic system", "Glycolytic system", "Phosphagen (ATP-PC) system", "Oxidative system"},
            1,
            "The glycolytic system uses glucose for rapid energy and fuels activities lasting 10-30 seconds."));

        questions.add(new Question(19, "Fitness", "HARD",
            "What principle does 'progressive overload' refer to in training?",
            new String[]{"Resting more between workouts", "Gradually increasing exercise intensity over time", "Alternating between muscle groups", "Reducing workout frequency"},
            1,
            "Progressive overload means continually increasing training demands to stimulate muscle growth and strength gains."));

        questions.add(new Question(20, "Fitness", "EASY",
            "Which stretching type involves holding a stretch for 15-60 seconds?",
            new String[]{"Dynamic stretching", "Ballistic stretching", "Static stretching", "PNF stretching"},
            2,
            "Static stretching holds a muscle in an extended position for 15-60 seconds to improve flexibility."));

        questions.add(new Question(21, "Fitness", "MEDIUM",
            "How many hours of sleep per night is recommended for muscle recovery?",
            new String[]{"4-5 hours", "5-6 hours", "7-9 hours", "10-12 hours"},
            2,
            "Adults need 7-9 hours of quality sleep for optimal muscle recovery, hormone regulation, and performance."));

        questions.add(new Question(22, "Fitness", "HARD",
            "What is VO2 max a measure of?",
            new String[]{"Maximum heart rate capacity", "Maximum oxygen uptake during exercise", "Lung volume at rest", "Blood lactate threshold"},
            1,
            "VO2 max is the maximum rate at which the body can consume oxygen during intense exercise."));

        // ─────────────────────────────────────────────
        // CATEGORY: Mental Health (8 questions)
        // ─────────────────────────────────────────────

        questions.add(new Question(23, "Mental Health", "EASY",
            "Which hormone is commonly referred to as the 'happiness hormone'?",
            new String[]{"Cortisol", "Adrenaline", "Serotonin", "Melatonin"},
            2,
            "Serotonin regulates mood, happiness, and well-being and is often called the 'happiness hormone'."));

        questions.add(new Question(24, "Mental Health", "EASY",
            "What does mindfulness meditation primarily focus on?",
            new String[]{"Planning future goals", "Analysing past events", "Present-moment awareness", "Problem-solving techniques"},
            2,
            "Mindfulness focuses on present-moment awareness without judgment, reducing stress and anxiety."));

        questions.add(new Question(25, "Mental Health", "MEDIUM",
            "Which stress hormone is released by the adrenal glands?",
            new String[]{"Insulin", "Cortisol", "Estrogen", "Dopamine"},
            1,
            "Cortisol is released by the adrenal glands in response to stress and plays a key role in the fight-or-flight response."));

        questions.add(new Question(26, "Mental Health", "MEDIUM",
            "What is Cognitive Behavioural Therapy (CBT) primarily used to treat?",
            new String[]{"Physical injuries", "Anxiety and depression", "Nutritional deficiencies", "Cardiovascular disease"},
            1,
            "CBT is a proven psychological treatment for anxiety, depression, and other mental health conditions."));

        questions.add(new Question(27, "Mental Health", "MEDIUM",
            "How many hours of sleep deprivation significantly impairs cognitive function?",
            new String[]{"6 hours", "12 hours", "17-24 hours", "36 hours"},
            2,
            "Research shows 17-24 hours of sleep deprivation impairs cognition similarly to a blood alcohol level of 0.05-0.10%."));

        questions.add(new Question(28, "Mental Health", "HARD",
            "Which neurotransmitter is primarily associated with the brain's reward system?",
            new String[]{"GABA", "Serotonin", "Dopamine", "Acetylcholine"},
            2,
            "Dopamine is the primary neurotransmitter in the brain's reward pathway, reinforcing pleasurable behaviours."));

        questions.add(new Question(29, "Mental Health", "EASY",
            "Regular physical exercise is known to help reduce symptoms of which condition?",
            new String[]{"Hyperthyroidism", "Depression", "Appendicitis", "Cataracts"},
            1,
            "Exercise releases endorphins and other chemicals that reduce depression symptoms and improve mood."));

        questions.add(new Question(30, "Mental Health", "HARD",
            "What does the acronym PTSD stand for?",
            new String[]{"Post-Trauma Stress Disorder", "Post-Traumatic Stress Disorder", "Primary Trauma Stress Diagnosis", "Prolonged Traumatic Stress Disease"},
            1,
            "PTSD (Post-Traumatic Stress Disorder) is a mental health condition triggered by experiencing or witnessing a traumatic event."));

        // ─────────────────────────────────────────────
        // CATEGORY: General Health (7 questions)
        // ─────────────────────────────────────────────

        questions.add(new Question(31, "General Health", "EASY",
            "What is the normal resting heart rate for a healthy adult?",
            new String[]{"40-50 bpm", "60-100 bpm", "110-130 bpm", "140-160 bpm"},
            1,
            "A normal resting heart rate for adults is 60-100 beats per minute; athletes may have lower rates."));

        questions.add(new Question(32, "General Health", "EASY",
            "What is the normal body temperature for a healthy adult?",
            new String[]{"35°C (95°F)", "37°C (98.6°F)", "39°C (102.2°F)", "41°C (105.8°F)"},
            1,
            "Average normal body temperature is 37°C (98.6°F), though it can vary slightly between individuals."));

        questions.add(new Question(33, "General Health", "MEDIUM",
            "What is the leading cause of death globally according to WHO?",
            new String[]{"Cancer", "Cardiovascular disease", "Diabetes", "Respiratory infections"},
            1,
            "Cardiovascular diseases (CVD) are the leading cause of death globally, accounting for ~17.9 million deaths per year."));

        questions.add(new Question(34, "General Health", "MEDIUM",
            "What does 'hypertension' refer to?",
            new String[]{"Low blood pressure", "High blood sugar", "High blood pressure", "Low oxygen levels"},
            2,
            "Hypertension is persistently high blood pressure (≥140/90 mmHg), a major risk factor for heart disease and stroke."));

        questions.add(new Question(35, "General Health", "HARD",
            "What is the primary function of white blood cells?",
            new String[]{"Transport oxygen", "Clot blood", "Fight infections", "Regulate body temperature"},
            2,
            "White blood cells (leukocytes) are the immune system's primary defenders against infections and diseases."));

        questions.add(new Question(36, "General Health", "HARD",
            "What is the ideal blood pressure reading for an adult?",
            new String[]{"90/60 mmHg", "120/80 mmHg", "140/90 mmHg", "160/100 mmHg"},
            1,
            "The ideal blood pressure is around 120/80 mmHg; above 140/90 is considered hypertension."));

        questions.add(new Question(37, "General Health", "MEDIUM",
            "How often should adults get a full health check-up?",
            new String[]{"Every 5-10 years", "Every 2-3 years", "At least once a year", "Only when sick"},
            2,
            "Annual health check-ups help detect issues early and are recommended for most adults."));

        // ─────────────────────────────────────────────
        // CATEGORY: First Aid (6 questions)
        // ─────────────────────────────────────────────

        questions.add(new Question(38, "First Aid", "EASY",
            "What does CPR stand for?",
            new String[]{"Cardiac Pressure Response", "Cardiopulmonary Resuscitation", "Chest Pressure Relief", "Critical Patient Recovery"},
            1,
            "CPR (Cardiopulmonary Resuscitation) combines chest compressions and rescue breaths to maintain blood circulation."));

        questions.add(new Question(39, "First Aid", "EASY",
            "What is the recommended compression rate during CPR for an adult?",
            new String[]{"40-60 compressions/min", "80-100 compressions/min", "100-120 compressions/min", "130-150 compressions/min"},
            2,
            "The recommended CPR rate is 100-120 compressions per minute, following current AHA/BLS guidelines."));

        questions.add(new Question(40, "First Aid", "MEDIUM",
            "What should you do first when treating a minor burn?",
            new String[]{"Apply butter or oil", "Pop any blisters", "Run cool water over the burn", "Apply ice directly"},
            2,
            "Cool running water for 10-20 minutes is the correct first aid for minor burns; ice can cause further tissue damage."));

        questions.add(new Question(41, "First Aid", "MEDIUM",
            "What is the Heimlich manoeuvre used for?",
            new String[]{"Treating a heart attack", "Stopping severe bleeding", "Dislodging an airway obstruction", "Reviving an unconscious person"},
            2,
            "The Heimlich manoeuvre uses abdominal thrusts to expel a foreign object blocking the airway."));

        questions.add(new Question(42, "First Aid", "HARD",
            "What is the RICE method used for in first aid?",
            new String[]{"Treating burns", "Managing sprains and strains", "Controlling a seizure", "Stopping nosebleeds"},
            1,
            "RICE stands for Rest, Ice, Compression, Elevation—used to treat soft-tissue injuries like sprains."));

        questions.add(new Question(43, "First Aid", "HARD",
            "What is the universal sign of a choking victim?",
            new String[]{"Clutching the throat with both hands", "Rubbing the chest vigorously", "Waving arms above the head", "Pointing to the mouth repeatedly"},
            0,
            "Clutching the throat with both hands is the universal choking sign, signalling an airway obstruction."));

        return questions;
    }
}
