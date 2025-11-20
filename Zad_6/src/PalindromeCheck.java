import java.util.Scanner;

public class PalindromeCheck {

    // Метод проверки палиндрома
    public static boolean isPalindrome(String word, boolean ignoreCase) {
        if (ignoreCase) {
            word = word.toLowerCase();
        }

        String reversed = new StringBuilder(word).reverse().toString();
        return word.equals(reversed);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите слово:");
        String input = scanner.nextLine();

        System.out.println("Игнорировать регистр? (yes/no)");
        String answer = scanner.nextLine().trim();

        boolean ignoreCase = answer.equalsIgnoreCase("yes");

        if (isPalindrome(input, ignoreCase)) {
            System.out.println("Слово является палиндромом!");
        } else {
            System.out.println("Слово НЕ является палиндромом.");
        }
    }
}
