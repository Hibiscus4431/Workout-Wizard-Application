// Packaging
package model;

/**
* Class for use for containing multiple muscle information
* @author Emily Moody (layout/functionality), Rebecca DeCaro (muscle descriptions)
*/
public class Body {
    // Making muscle objects for each muscle
    public static Muscle chest = new Muscle("Chest", 
                                            "Also known as the pectoral region, muscles of the chest exert force" +
                                            " on the upper arms." +
                                            " The pectoralis major is the dominant muscle of the upper chest (which is depicted here). It " +
                                            "is composed of three major regions: the clavicular head, sternocostal head, and abdominal head." +
                                            " It moves, supports, and flexes the shoulder joint and upper limb, and attaches the arm to the body.",
                                            "Bench Press",
                                            "01-chest.png");
    public static Muscle shoulders = new Muscle("Shoulders", 
                                                "The shoulder muscles are the deltoids. Depicted here are the anterior and lateral deltoids." +
                                                " The anterior deltoids help move the arm forwards, while the lateral deltoids" +
                                                " help move the arm outwards, up, and down.", 
                                                "Shoulder Press", 
                                                "02-shoulders.png");
    public static Muscle biceps = new Muscle("Biceps", 
                                             "Also known as the biceps brachii, the biceps are a prominent muscle of the upper arm. " +
                                             "They aid in pulling upwards the forearm, which is important in lifting and pulling.", 
                                             "Bicep Curl",
                                             "04-biceps.png");
    public static Muscle core = new Muscle("Core/Abs",  
                                           "The core contains a wide variety of muscles, categorized into four main groups: " +
                                           "the transversus abdominis, rectus abdominis, and external and internal oblique muscles. " +
                                           "The transversus abdominis stabalizes the body and maintains abdominal pressure. The rectus " +
                                           "adbominis helps move the body in the ribcage to pelvis region. The external and internal oblique " +
                                           "muscles both help in twisting the body side to side.", 
                                           "Plank", 
                                           "03-core.png");
    public static Muscle quads = new Muscle("Quadriceps", 
                                            "The quads are a muscle group known as the quadriceps femoris. They are important in leg " +
                                            "movement, including walking/running, kicking, and jumping. They also help absorb force when " +
                                            "the heel hits the ground, flex the hips, maintain posture and balance, move and stabilize the " +
                                            "kneecap, and regulate walking gait.", 
                                            "Squats", 
                                            "05-quads.png");
    public static Muscle traps = new Muscle("Traps", 
                                            "\"Traps\" are a muscle known as the trapezius. This large muscle helps move the neck, " +
                                            "head, back, arms, shoulders, and torso. It also functions to stablize the spine and " +
                                            "uphold posture, instrumental in helping you to stand upright. In performing some of these " +
                                            "tasks, the trapezius controls the scapula (shoulder blades), allowing the arms to be lifted.", 
                                            "Shrugs", 
                                            "06-traps.png");
    public static Muscle delts = new Muscle("Rear Delts", 
                                            "Part of the shoulder muscle deltoid group, the rear delts are also known as the posterior deltoids." +
                                            " They help move the arm backwards. See \"Shoulders\" to read about the other deltoids.", 
                                            "Military Press", 
                                            "07-rearDelts.png");
    public static Muscle upperBack = new Muscle("Upper Back", 
                                                "The back is made up of many muscles, and these muscles often must work together. " +
                                                "The upper back is made of several muscles already discussed, such as the trapezius (traps) " +
                                                "and posterior deltoids (rear delts). Along with other muscles, also included and depicted here, are " +
                                                "the teres major and minor. These muscles help move and rotate the shoulder, often working closely " +
                                                "with the other muscles of this region.", 
                                                "Pull-ups", 
                                                "08-upperBack-FULL.png");
    public static Muscle lats = new Muscle("Lats", 
                                           "The latissimus dorsi (lats) is one of the largest muscles of the back. It functions alongside the upper" +
                                           " back muscles to move the upper limbs and head. Additionally, it is considered a respiratory accessory muscle." +
                                           "  Respiratory accessory muscles, as their name suggest, assist in breathing, especially when additional power " +
                                           "is needed during exercise.", 
                                           "Lat Pulldowns",
                                           "09-lats.png");
    public static Muscle lowerBack = new Muscle("Lower Back", 
                                                "Depicted here are a couple more of the many muscles " +
                                                "in the back: the psoas muscle and erector spinae group. These muscles are only partially " +
                                                "depicted here, many wrapping around the body or traveling all the way up the spine. The psoas muscle is very " +
                                                "important in allowing the lower back to curve in a way that absorbs walking stress and transfers weight from the lower " +
                                                "to the upper body. The erector spinae group is a group of muscles within the back that serve to extend and flex the spine. ", 
                                                "Deadlifts", 
                                                "10-lowerBack.png");
    public static Muscle triceps = new Muscle("Triceps", 
                                              "Triceps are also known as the triceps brachii. Their primarily function in extension of the elbow joint. These muscles works " +
                                              "alongside the biceps, working against their motion in the other direction to move the forearm.", 
                                              "Tricep Extensions", 
                                              "11-triceps.png");
    public static Muscle glutes = new Muscle("Glutes", 
                                             "The glutes, or gluteal muscles, are a group of muscles consisting of the gluteus maximus, gluteus medius, and gluteus minimus." +
                                             " The muscles are incredibly important: supporting the upper body and pelvis, helping in movement, and extending the hips. " +
                                             "Without these muscles, many daily athletic activites would be nearly impossible and body stability would be compromised. " +
                                             "Fun fact! - The largest, most powerful muscle in the human body is the gluteus maximus, reflecting this place of high importance.", 
                                             "Hip Thrusts", 
                                             "12-glutes.png");
    public static Muscle hamstrings = new Muscle("Hamstrings", 
                                                 "The muscle group known as the hamstrings is composed of three main muscles: the biceps femoris, semitendinosus, and semimembranosus. " +
                                                 "These muscles work together to assist in standing, walking, running, jumping, and other functions/movement related to the legs. They " +
                                                 "do this by flexing the knee (their primary purpose).", 
                                                 "Romanian Deadlifts", 
                                                 "13-hamstrings.png");
    public static Muscle calves = new Muscle("Calves", 
                                             "The calves consist main of three muscles: the gastrocnemius, soleus, and plantaris. They help with standing and leg movement, and allow " +
                                             "you to stand on your toes and flex your foot. Overall, they function by controlling the lower leg and foot.", 
                                             "Calf Raises", 
                                             "14-calves.png");
    public static Muscle fullBody = new Muscle("Full Body",
                                                "It is important to remember that all your muscles work together to move your body around." +
                                                " Depicted here are only a handful of the roughly 600 muscles in the human body." +
                                                " Full-body workouts are great for your health, and often provide great cardio.",
                                                "Swimming, Jumping jacks, Burpees",
                                                "03-core.png");
    
/**
 * Get method for chest
 * @return Muscle
 */
    public static Muscle getChest() {
        return chest;
    }

/**
 * Get method for shoulders
 * @return Muscle
 */
    public static Muscle getShoulders() {
        return shoulders;
    }

/**
 * Get method for biceps
 * @return Muscle
 */
    public static Muscle getBiceps() {
        return biceps;
    }

/**
 * Get method for core
 * @return Muscle
 */
    public static Muscle getCore() {
        return core;
    }

/**
 * Get method for quads
 * @return Muscle
 */
    public static Muscle getQuads() {
        return quads;
    }

/**
 * Get method for traps
 * @return Muscle
 */
    public static Muscle getTraps() {
        return traps;
    }

/**
 * Get method for rear delts
 * @return Muscle
 */
    public static Muscle getDelts() {
        return delts;
    }

/**
 * Get method for upper back
 * @return Muscle
 */
    public static Muscle getUpperBack() {
        return upperBack;
    }

/**
 * Get method for lats
 * @return Muscle
 */
    public static Muscle getLats() {
        return lats;
    }

/**
 * Get method for lower back
 * @return Muscle
 */
    public static Muscle getLowerBack() {
        return lowerBack;
    }

/**
 * Get method for triceps
 * @return Muscle
 */
    public static Muscle getTriceps() {
        return triceps;
    }

/**
 * Get method for glutes
 * @return Muscle
 */
    public static Muscle getGlutes() {
        return glutes;
    }

/**
 * Get method for hamstrings
 * @return Muscle
 */
    public static Muscle getHamstrings() {
        return hamstrings;
    }

/**
 * Get method for calves
 * @return Muscle
 */
    public static Muscle getCalves() {
        return calves;
    }

/**
 * Get method for full body
 * @return Muscle
 */
    public static Muscle getFullBody() {
        return fullBody;
    }
}

