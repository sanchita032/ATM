// Abstract class - hides implementation details
abstract class ATM {
    abstract void withdrawMoney();
    abstract void checkBalance();
}

// Concrete class - provides implementation
class SBIATM extends ATM {
    void withdrawMoney() {
        System.out.println("Money withdrawn successfully!");
    }
    void checkBalance() {
        System.out.println("Your account balance is 10,000");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        ATM atm = new SBIATM(); // reference of abstract class
        atm.withdrawMoney();
        atm.checkBalance();
    }
}