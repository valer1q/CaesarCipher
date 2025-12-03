import java.io.IOException;
import java.util.Scanner;

public class CaesarCipherApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1: Шифрование");
            System.out.println("2: Расшифровка");
            System.out.println("3: Brute Force (перебор всех ключей)");
            System.out.println("4: Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) {
                break;
            }

            System.out.println("Введите путь к входному файлу:");
            String inputFile = scanner.nextLine();

            if (!FileHandler.isFileExists(inputFile)) {
                System.out.println("Файл не найден.");
                continue;
            }

            System.out.println("Введите путь к выходному файлу:");
            String outputFile = scanner.nextLine();

            int shift = 0;
            if (choice == 1 || choice == 2) {
                System.out.println("Введите ключ (сдвиг):");
                shift = scanner.nextInt();
            }

            try {
                String text = FileHandler.readFile(inputFile);

                switch (choice) {
                    case 1:
                        String encryptedText = CaesarCipher.encrypt(text, shift);
                        FileHandler.writeFile(outputFile, encryptedText);
                        System.out.println("Текст зашифрован.");
                        break;
                    case 2:

                        String decryptedText = CaesarCipher.decrypt(text, shift);
                        FileHandler.writeFile(outputFile, decryptedText);
                        System.out.println("Текст расшифрован.");
                        break;
                    case 3:
                        CaesarCipher.bruteForceDecrypt(text);
                        break;
                    default:
                        System.out.println("Неверный выбор.");
                        break;
                }

            } catch (IOException e) {
                System.out.println("Ошибка при работе с файлом: " + e.getMessage());
            }

            System.out.println("Хотите выполнить еще одно действие? (y/n)");
            String repeat = scanner.next();
            if (repeat.equalsIgnoreCase("n")) {
                break;
            }
        }

        scanner.close();
    }
}
