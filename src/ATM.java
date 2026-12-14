import java.util.Scanner;
public class ATM {
    //Ananya Baphna
    //Dhwani Rajesh
    //Period 2 CSA
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int run = 1;
        int relogin = 1;
        int account = 1;

        int countofaccounts = 0;
        Customer[] accounts = new Customer[50];

        while(run == 1) {
            boolean valid = false;


            System.out.println("Hello! Welcome to the ATM simulator.\n"
                    + "Enter the number corresponding to the function you'd like to perform \n" +
                    "• 1. Log in\n" +
                    "• 2. Create a new account\n" +
                    "• 3. Exit \n");
            int existacc = input.nextInt();
            input.nextLine();

            if (existacc == 3) {
                System.out.println("Exited! Enjoy your day!");
                run = 2;
            } else {
                if (existacc == 1) {
                    System.out.println("Enter username");
                    String username1 = input.nextLine();
                    System.out.println("_____________________");
                    System.out.println("Enter password");
                    String pass1 = input.nextLine();

                    valid = false;

                    for (int i = 0; i < countofaccounts; i++) {
                        if (accounts[i].getUsername().equals(username1)) {
                            if (accounts[i].getPassword(pass1)) {
                                System.out.println("Login successful!");
                                valid = true;
                                account = i;
                            } else {
                                System.out.println("Incorrect password!");
                            }
                        }
                    }

                    if (valid == false) {
                        System.out.println("Incorrect username or password.");
                    }
                } else if (existacc == 2) {
                    if (countofaccounts > 49) {
                        System.out.println("Sorry! This bank is full. No new accounts can be created.");

                    } else {
                        System.out.println("Enter name");
                        String name1 = input.nextLine();
                        System.out.println("Enter username");
                        String username1 = input.nextLine();

                        System.out.println("Enter password");
                        String pass1 = input.nextLine();


                        boolean duplicate = false;

                        for (int i = 0; i < countofaccounts; i++) {
                            if (accounts[i].getUsername().equals(username1)) {
                                duplicate = true;
                            }
                        }

                        if (duplicate == true) {
                            System.out.println("Username already exists!");
                        }
                        else {
                            Customer one = new Customer(name1, username1, pass1, 0);
                            accounts[countofaccounts] = one;
                            valid = true;
                            account = countofaccounts;
                            countofaccounts++;
                        }

                    }

                }

            }

                int runmainmenu = 1;
                while ((runmainmenu ==1) && (valid == true)){
                    System.out.println("You are logged in!");


                    System.out.println("Here is your banking menu \n" +
                            "• 1. Withdraw money\n" +
                            "• 2. Deposit money\n" +
                            "• 3. Check account balance\n" +
                            "• 4. Change password\n" +
                            "• 5. Log out");
                    System.out.println("Enter the number corresponding to the function you would like to perform: ");
                    int functionmenu = input.nextInt();

                    if (functionmenu == 5) {
                        System.out.println("Going back to main menu...");
                        runmainmenu = 2;
                        valid = false;

                    } else {
                        if(functionmenu == 1){
                            System.out.println("How much would you like to withdraw?");
                            int z= input.nextInt();
                            System.out.println(accounts[account].withdraw(z));
                        }
                        else if (functionmenu == 2){
                            System.out.println("How much would you like to deposit?");
                            int z= input.nextInt();
                            System.out.println(accounts[account].deposit(z));
                        }
                        else if (functionmenu == 3){
                            System.out.println(accounts[account].toString());
                        }
                        else if (functionmenu == 4){
                            System.out.println("What would you like to change your password to?: ");
                            input.nextLine();
                            String z = input.nextLine();
                            accounts[account].changePassword(z);
                            System.out.println("changed successfully...");

                        }
                        else{
                            System.out.println("Invalid input, try again!");
                        }

                    }

                }

            }
        }
    }

