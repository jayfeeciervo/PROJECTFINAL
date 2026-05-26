package PROJECTFINAL;

public class QuizData {

    public static String[] getQuestions() {
        return new String[] {
            "Who was the first President of the Philippines?",
            "What year did World War II begin?",
            "Who discovered the Philippines for Spain?",
            "What is the name of the ship used by Ferdinand Magellan?",
            "Who wrote the novel Noli Me Tangere?",
            "Who is known as the Father of Philippine Revolution?",
            "What was the old name of the Philippines during the Spanish period?",
            "Who was the national hero of the Philippines?",
            "What year did the Philippines gain independence from Spain?",
            "What is the famous cry that started the Philippine Revolution?",
            "Who became the first female president of the Philippines?",
            "What organization was founded by Andres Bonifacio?",
            "Who was the leader of the Japanese forces during World War II?",
            "What document declared Philippine independence in 1898?",
            "Where was the Philippine independence declared?"
        };
    }

    public static String[][] getOptions() {
        return new String[][] {
            {"Emilio Aguinaldo", "Ferdinand Magellan", "Bong Marcos", "Andres Bonifacio"},
            {"2000", "1939", "1888", "1789"},
            {"McArthur", "Douglas", "JoyBoy", "Ferdinand Magellan"},
            {"McArthur", "Douglas", "Victoria", "Ferdinand Magellan"},
            {"José Rizal", "Douglas", "Victoria", "Ferdinand Magellan"},
            {"Emilio Aguinaldo", "Manuel Quezon", "Andres Bonifacio", "Apolinario Mabini"},
            {"Maharlika", "Las Islas Filipinas", "Pearl of the Orient", "Luzviminda"},
            {"Antonio Luna", "Jose Rizal", "Emilio Jacinto", "Andres Bonifacio"},
            {"1945", "1521", "1898", "1986"},
            {"Battle of Mactan", "Cry of Pugad Lawin", "EDSA Revolution", "Cry of Balintawak"},
            {"Imelda Marcos", "Corazon Aquino", "Miriam Defensor Santiago", "Gloria Arroyo"},
            {"Sandatahan", "Katipunan", "La Liga Filipina", "KKK Army"},
            {"Douglas MacArthur", "Benito Mussolini", "Hideki Tojo", "Adolf Hitler"},
            {"Treaty of Paris", "Kartilya ng Katipunan", "Philippine Declaration of Independence", "Malolos Constitution"},
            {"Cebu", "Davao", "Manila", "Kawit, Cavite"}
        };
    }

    public static char[] getAnswers() {
        return new char[] {
            'A','B','D','C','A',
            'C','B','B','C','B',
            'B','B','C','C','D'
        };
    }
}