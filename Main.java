import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        boolean run = true;

        while (run) {

            System.out.println("");
            System.out.println("1 admin");
            System.out.println("2 customer");
            System.out.println("3 quit");
            System.out.print("choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.println("1 add");
                System.out.println("2 search");
                System.out.println("3 show");
                System.out.print("choose: ");
                int a = sc.nextInt();
                sc.nextLine();

                if (a == 1) {
                    System.out.print("first name: ");
                    String f = sc.nextLine();
                    System.out.print("last name: ");
                    String l = sc.nextLine();
                    bank.addCustomer(f, l);
                    System.out.println("added");
                }

                if (a == 2) {
                    System.out.print("name: ");
                    String name = sc.nextLine();
                    Customer c = bank.findCustomer(name);
                    if (c != null) {
                        System.out.println("found");
                        System.out.println(c);
                    } else {
                        System.out.println("not found");
                    }
                }

                if (a == 3) {
                    bank.displayCustomers();
                }

            } else if (choice == 2) {

                System.out.print("acc no: ");
                int num = sc.nextInt();
                Account acc = bank.findAccount(num);

                if (acc != null) {
                    System.out.println("1 balance");
                    System.out.println("2 deposit");
                    System.out.print("choose: ");
                    int c = sc.nextInt();

                    if (c == 1) {
                        System.out.println("bal: " + acc.getBalance());
                    }

                    if (c == 2) {
                        System.out.print("amt: ");
                        double d = sc.nextDouble();
                        acc.deposit(d);
                        System.out.println("done");
                    }

                } else {
                    System.out.println("no account");
                }

            } else if (choice == 3) {
                run = false;
            }
        }

        System.out.println("end");
        sc.close();
    }
}