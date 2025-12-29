public class SecondLab {

    public static void main(String[] args) {

        try {
            // Вихідні дані
            int studentId = 11;
            int wordLength = 4;

            int C3 = studentId % 3;
            int C17 = studentId % 17;

            System.out.println("Student ID = " + studentId);
            System.out.println("C3 = " + C3 + ", C17 = " + C17);

            String inputText = "Це тест слово код мова";

            StringBuffer text = new StringBuffer(inputText);

            System.out.println("\nOriginal text:");
            System.out.println(text);

            removeWords(text, wordLength);

            System.out.println("\nModified text:");
            System.out.println(text);

        } catch (Exception e) {
            System.out.println("Помилка виконання програми: " + e.getMessage());
        }
    }

    // Метод обробки тексту
    static void removeWords(StringBuffer text, int length) {

        String vowels = "AEIOUYaeiouy";
        int i = 0;

        while (i < text.length()) {

            while (i < text.length() && text.charAt(i) == ' ') {
                i++;
            }

            int wordStart = i;

            while (i < text.length() && text.charAt(i) != ' ') {
                i++;
            }

            int wordEnd = i;
            int wordLen = wordEnd - wordStart;

            if (wordLen > 0) {
                char firstChar = text.charAt(wordStart);
                boolean isVowel = vowels.indexOf(firstChar) >= 0;


                if (wordLen == length && !isVowel) {

                    if (wordEnd < text.length()) {
                        text.delete(wordStart, wordEnd + 1);
                    } else {
                        text.delete(wordStart, wordEnd);
                    }

                    i = wordStart;
                }
            }
        }
    }
}
