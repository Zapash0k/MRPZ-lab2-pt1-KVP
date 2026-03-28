import java.util.Random;
import java.util.Scanner;

public class NumberProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть довжину числа: ");
        int length = scanner.nextInt();

        if (length <= 0) {
            System.out.println("Довжина повинна бути більше 0");
            return;
        }

        // створюємо число заданоїї користувачем довжини
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            // перша цифра не повинна бути нулем
            int digit = (i == 0) ? random.nextInt(9) + 1 : random.nextInt(10);
            sb.append(digit);
        }

        String originalStr = sb.toString();
        System.out.println("Вихідне число:  " + originalStr);

        // додаємо до непарних цифр 1 (9 стає 0)
        StringBuilder processedSb = new StringBuilder();
        for (int i = 0; i < originalStr.length(); i++) {
            int digit = Character.getNumericValue(originalStr.charAt(i));

            if (digit % 2 != 0) { // Якщо цифра непарна
                digit = (digit == 9) ? 0 : digit + 1;
            }
            processedSb.append(digit);
        }

        // міняємо місцями першу та останню цифри
        if (processedSb.length() > 1) {
            char firstChar = processedSb.charAt(0);
            char lastChar = processedSb.charAt(processedSb.length() - 1);

            processedSb.setCharAt(0, lastChar);
            processedSb.setCharAt(processedSb.length() - 1, firstChar);
        }

        System.out.println("Результат:       " + processedSb.toString());
    }
}