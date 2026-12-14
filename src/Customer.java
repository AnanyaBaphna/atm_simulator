

public class Customer {

    //attributes
    private String name;
    private String username;
    private String password;
    private int balance;
    // custom
    public Customer(String a, String b ,String c, int d){
        name =a;
        username = b;
        password = c;
        balance = d;
    }

    public String getName(){
        return name;
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public int getBalance(){
        return balance;
    }


    public boolean getPassword(String b){
        return password.equals(b);
    }
    public String toString(){
        return "$"+ balance;
    }

    public String deposit(int a){
        if (a<=0){
            return "Invalid deposit";
        }
        else{
            balance = balance + a;
            return "Added!";
        }
    }
    public String withdraw(int a){
        if ((a<=0)||(a > balance)){
            return "Invalid withdrawal";
        }
        else{
            balance = balance - a;
            return "Withdrawn!";
        }
    }
    public String changePassword(String a){
        password = a;
        return password;
    }



}
