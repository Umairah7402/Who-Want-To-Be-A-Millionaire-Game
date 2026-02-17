
package wwtbm;



import java.util.Random;

public class questionPool {
    private Questions[] questions;
    private int pool1Counter;
    private int pool2Counter;
    private int pool3Counter;

    public questionPool() {
        questions = new Questions[27];
        pool1Counter = 0;
        pool2Counter = 0;
        pool3Counter = 0;
        initializeQuestions(); // Call this method to initialize the questions array
    }

    private void initializeQuestions() {
         // Add questions to pool1 with awards up to RM1,000
        questions[0] = new Questions("What is the name of the process when a liquid\n turns into a gas without reaching its boiling point?",
                new String[]{"Evaporation", "Condensation", "Sublimation", "Melting"}, 0);
        questions[1] = new Questions("The \"Taj Mahal\" is a magnificent architectural wonder located\n in which country?",
                new String[]{"India", "Pakistan", "Bangladesh", "Nepal"}, 0);
        questions[2] = new Questions("What is the largest organ in the human body?",
                new String[]{"Heart", "Liver", "Skin", "Brain"}, 2);
        questions[3] = new Questions("What is the chemical symbol for water?",
                new String[]{"CO2", "H20", "O2", "N2"}, 1);
        questions[4] = new Questions("What is a baby kangaroo called?",
                new String[]{"foal","kit","calf","joey"}, 3);
        questions[5] = new Questions("How many days are there in a year?",
                new String[]{"356","366","365","364"}, 2);
        questions[6] = new Questions( "How many zeros are in ten thousand?",
                new String[]  {"6","3","5","4"}, 3);
        questions[7] = new Questions( "What sport does Cristiano Ronaldo play?",
                new String[]  {"soccer" ,"tennis","badmiton","hockey"}, 0);
        questions[8] = new Questions( "What does Na stand for on the periodic table?",
                new String[]  {"Nitrogen","Sodium","Magnesium","Oxygen"}, 1);
        
        // Add questions to pool2 with awards up to RM100,000
        questions[9] = new Questions("What vegetable is known to help you see in the dark?",
                new String[]{"cabbage", "cauliflower", "broccoli", "carrot"}, 3);
        questions[10] = new Questions("What is the scientific name of the process where\n plants prepare their food?",
                new String[]{"Photosynthesis", "respiration", "transpiration", "digestion"}, 0);
        questions[11] = new Questions("What city is known as the City of Love?",
                new String[]{"Chicago", "Sydney", "Paris", "Tokyo"}, 2);
        questions[12] = new Questions("What year did the Titanic sink in the Atlantic\n Ocean on 15 April, on its maiden voyage from Southampton?",
                new String[]{"1916", "1912", "1936", "1924"}, 1);
        questions[13] = new Questions("What is the lifespan of a dragonfly?",
                new String[]{"36 hours","24 hours","48 hours","12 hours"}, 1);
        questions[14] = new Questions("How many minutes are in a full week?",
                new String[]{"10,080","10,020","10,060","10,040"}, 0);
        questions[15] = new Questions("What city is known as \"The Eternal City\"? ",
                new String[]{"Ottawa","Beijing","Sydney","Rome"}, 3);
        questions[16] = new Questions("What country has won the most World Cups? ",
                new String[]{"France","Brazil","Portugal","Argentina"}, 2);
        questions[17] = new Questions("In what country is the Chernobyl nuclear plant located? ",
                new String[]{"Russia","United States","North Korea","Ukraine"}, 3);
        
        // Add questions to pool3 with awards up to RM1,000,000
        questions[18] = new Questions("What is the largest canyon in the world?",
                new String[]{"Fjaðrárgljúfur Canyon, Iceland", "Verdon Gorge, France", "Grand Canyon, USA", "King’s Canyon, Australia"}, 2);
        questions[19] = new Questions("How long is the border between the United States\n and Canada?",
                new String[]{"4,525 miles", "6,525 miles", "5,525 miles", "3,525 miles"}, 2);
        questions[20] = new Questions("What is the largest active volcano in the world?",
                new String[]{"Mouna Loa", "Mount Etna", "Mount Vesuvius", "Mount Batur"}, 0);
        questions[21] = new Questions("Which famous inventor invented the telephone?",
                new String[]{"Nikola Tesla", "Alexander Graham Bell", "Benjamin Franklin", "Thomas Edison"}, 1);
        questions[22] = new Questions("What was Euclid?",
                new String[]{"A mathematician", "A poet", "A painter", "A philosopher"}, 0);
        questions[23] = new Questions("Which constellation is on the Australian flag?",
                new String[]{"Scorpius", "Ursa Minor", "Orion", "The southern cross"}, 3);
        questions[24] = new Questions("How many bones are there in an adult human body?",
                new String[]{"306", "206", "286", "186"}, 1);
        questions[25] = new Questions("Mallorca is part of which archipelago?",
                new String[]{"Galapagos Islands", "Whitsunday Islands", "Canary Islands", "Balearic Islands"}, 3);
        questions[26] = new Questions("What type of pastry is used to make a Mille-feuille?",
                new String[]{"Shortcrust Pastry", "Choux Pastry", "Puff pastry", "Flaky Pastry"}, 2);
    }

    public void shuffleQuestions() {
         Random random = new Random();
        for (int i = questions.length - 1; i > 0; i--) {
            int index = random.nextInt(i + 1);
            Questions temp = questions[index];
            questions[index] = questions[i];
            questions[i] = temp;
        }
    }

    public Questions getRandomQuestionForPool1() {
        return getRandomQuestion("pool1");
    }

    public Questions getRandomQuestionForPool2() {
        return getRandomQuestion("pool2");
    }

    public Questions getRandomQuestionForPool3() {
        return getRandomQuestion("pool3");
    }

     public Questions getRandomQuestion(String poolName) {
        Questions randomQuestion = null;
        Random random = new Random();

        // Determine the respective counter and limit for the given poolName
        int currentCounter;
        int poolLimit;
        if (poolName.equals("pool1")) {
            currentCounter = pool1Counter;
            poolLimit = 3;
        } else if (poolName.equals("pool2")) {
            currentCounter = pool2Counter;
            poolLimit = 3;
        } else if (poolName.equals("pool3")) {
            currentCounter = pool3Counter;
            poolLimit = 3;
        } else {
            throw new IllegalArgumentException("Invalid pool name.");
        }

        // Check if the pool has reached its limit
        if (currentCounter >= poolLimit) {
            return null; // The pool has reached its limit, no more questions to retrieve
        }

        // Get a random index to select a question from the pool
        int randomIndex = random.nextInt(questions.length);

        // Find the next available question within the given pool
        while (randomQuestion == null || randomQuestion.isUsed()) {
            randomQuestion = questions[randomIndex];
            randomIndex = (randomIndex + 1) % questions.length; // Move to the next index in a circular manner
        }

        // Update the counter for the selected pool
        if (poolName.equals("pool1")) {
            pool1Counter++;
        } else if (poolName.equals("pool2")) {
            pool2Counter++;
        } else if (poolName.equals("pool3")) {
            pool3Counter++;
        }

        // Mark the selected question as used
        randomQuestion.setUsed(true);

        return randomQuestion;
    }
}
