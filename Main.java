import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int earning = 0;
        int spendings = 0;
        while (true) {
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");
            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }
            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода: ");
                    String moneyStr = scanner.nextLine();
                    int money = Integer.parseInt(moneyStr);
                    earning += money;
                    break;
                case 2:
                    System.out.println("Введите сумму расхода: ");
                    String expensesStr = scanner.nextLine();
                    int expenses = Integer.parseInt(expensesStr);
                    spendings += expenses;
                case 3:
                    chooseTaxSystem(earning, spendings);
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
        }
        System.out.println("Программа завершена!");


    }

    private static void chooseTaxSystem(int earning, int spendings) {
        int simpleTax = taxEarnings(earning);
        int complexTax = taxEarningsMinusSpendings(earning, spendings);
        if (simpleTax == complexTax) {
            System.out.println("Можете выбрать любую систему налогообложения");
            System.out.println("Ваш налог составит: " + complexTax + " рублей");
        } else {
            if (simpleTax > complexTax) {
                System.out.println("Мы советуем вам УСН доходы минус расходы");
                System.out.println("Ваш налог составит: " + complexTax + " рублей");
                System.out.println("Налог на другой системе: " + simpleTax + " рублей");
                System.out.println("Экономия составит: " + (simpleTax - complexTax) + " рублей");
            } else {
                System.out.println("Мы советуем вам УСН доходы");
                System.out.println("Ваш налог составит: " + simpleTax + " рублей");
                System.out.println("Налог на другой системе: " + complexTax + " рублей");
                System.out.println("Экономия составит: " + (complexTax - simpleTax) + " рублей");
            }
        }
    }

    private static int taxEarnings(int earning) {
        int tax = 6 * earning / 100;
        if (tax > 0) {
            return tax;
        } else {
            return 0;
        }
    }

    private static int taxEarningsMinusSpendings(int earning, int spendings) {
        int tax = (earning - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }
}