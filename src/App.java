// Esercizio 1: Data una stringa, contare quante vocali contiene.

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println(countVowels("marcooOAIo"));
    }

    public static int countVowels(String string) {
        String lower = string.toLowerCase();
        char[] countVowels = lower.toCharArray();
        char[] vowels = { 'a', 'e', 'i', 'o', 'u' };
        int count = 0;
        for (int i = 0; i < countVowels.length; i++) {
            for (int j = 0; j < vowels.length; j++) {
                if (countVowels[i] == vowels[j]) {
                    count++;
                }
            }
        }
        return count;
    }
}
