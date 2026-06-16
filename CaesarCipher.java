import java.util.Scanner;

public class CaesarCipher {

    // Method to encrypt text
    public static String encrypt(String text, int shift) {
        StringBuilder encrypted = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                encrypted.append((char) ((ch - 'A' + shift) % 26 + 'A'));
            }
            else if (Character.isLowerCase(ch)) {
                encrypted.append((char) ((ch - 'a' + shift) % 26 + 'a'));
            }
            else {
                encrypted.append(ch); // spaces and special characters
            }
        }

        return encrypted.toString();
    }

    // Method to decrypt text
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - shift);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the message: ");
        String message = sc.nextLine();

        System.out.print("Enter the shift value: ");
        int shift = sc.nextInt();

        String encryptedText = encrypt(message, shift);
        System.out.println("\nEncrypted Text: " + encryptedText);

        String decryptedText = decrypt(encryptedText, shift);
        System.out.println("Decrypted Text: " + decryptedText);

        sc.close();
    }
}