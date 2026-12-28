// Name: Cyr Xornam Awayiga
// Student ID: 22453450
// Question: Q1 - Encapsulation

public class WalletTest {

        public static void main(String[] args) {
        // make two wallets
        MoMoWallet simpson = new MoMoWallet("Simpson", "0241234567", "1234");
        MoMoWallet theo = new MoMoWallet("Theo", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 6000 to Simpson (should be true): " + simpson.deposit(6000));
        System.out.println("Deposit -50 to Simpson (should be false): " + simpson.deposit(-50));
        System.out.println("Deposit 0 to Simpson (should be false): " + simpson.deposit(0));

        System.out.println();
        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 500 with wrong PIN (should be false): "
                + simpson.withdraw(500, "0000"));
        System.out.println("Withdraw 1000 with right PIN (should be true): "
                + simpson.withdraw(1000, "1234"));
        System.out.println("Simpson balance now: " + simpson.getBalance());

        System.out.println();
        System.out.println("--- Transfers ---");
        System.out.println("Simpson sends 500 to Theo (should be true): "
                + simpson.transfer(theo, 500, "1234"));
        System.out.println("Simpson sends 100 to himself (should be false): "
                + simpson.transfer(simpson, 100, "1234"));
        System.out.println("Simpson sends 100 to null (should be false): "
                + simpson.transfer(null, 100, "1234"));
        System.out.println("Simpson balance now: " + simpson.getBalance());
        System.out.println("Theo balance now: " + theo.getBalance());

        System.out.println();
        System.out.println("--- Withdraw problems ---");
        System.out.println("Withdraw 10000, more than balance (should be false): "
                + simpson.withdraw(10000, "1234"));
        // Simpson already took out 1000 + 500 = 1500 today, balance is 4500
        // taking 4000 more would make 5500, which is over the 5000 limit
        System.out.println("Withdraw 4000, breaks daily limit (should be false): "
                + simpson.withdraw(4000, "1234"));

        System.out.println();
        System.out.println("--- Change PIN ---");
        System.out.println("Change PIN with wrong old PIN (should be false): "
                + simpson.changePin("9999", "5678"));
        System.out.println("Change PIN to 12, too short (should be false): "
                + simpson.changePin("1234", "12"));
        System.out.println("Change PIN correctly (should be true): "
                + simpson.changePin("1234", "5678"));
        System.out.println("Withdraw 200 with old PIN (should be false): "
                + simpson.withdraw(200, "1234"));
        System.out.println("Withdraw 200 with new PIN (should be true): "
                + simpson.withdraw(200, "5678"));

        System.out.println();
        System.out.println("--- Bad wallets ---");
        try {
        System.out.println(new MoMoWallet("Erica", "12345", "1234"));
        } catch (IllegalArgumentException e) {
        System.out.println("Caught bad phone number: " + e.getMessage());
        }
        try {
        System.out.println(new MoMoWallet("Abena", "0551112223", "12ab"));
        } catch (IllegalArgumentException e) {
        System.out.println("Caught bad PIN: " + e.getMessage());
        }

        System.out.println();
        System.out.println("--- Transactions ---");
        System.out.println("Simpson transactions: " + simpson.getTransactionCount());
        System.out.println("Theo transactions: " + theo.getTransactionCount());

        System.out.println();
        System.out.println("--- Final wallets ---");
        System.out.println(simpson);
        System.out.println(theo);
}
}
