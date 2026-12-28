// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876567", "4321");

        // 1. Valid deposit
        boolean validDeposit = ama.deposit(6000.0);
        System.out.println("Valid deposit (Ama 6000): " + validDeposit);

        // 2. Invalid deposit
        boolean invalidDeposit = ama.deposit(-50.0);
        System.out.println("Invalid deposit (Ama -50): " + invalidDeposit);

        // 3. Withdrawal with wrong PIN
        boolean wrongPinWithdraw = ama.withdraw(200.0, "9999");
        System.out.println("Withdraw wrong PIN: " + wrongPinWithdraw);

        // 4. Successful withdrawal
        boolean validWithdraw = ama.withdraw(500.0, "1234");
        System.out.println("Withdraw valid (Ama 500): " + validWithdraw);

        // 5. Transfer between different wallets
        boolean validTransfer = ama.transfer(kwame, 1000.0, "1234");
        System.out.println("Transfer Ama -> Kwame (1000): " + validTransfer);

        // 5b. Reject transfer to same wallet / same phone number (current change)
        boolean selfTransfer = ama.transfer(ama, 100.0, "1234");
        MoMoWallet duplicatePhoneWallet = new MoMoWallet("Ama Clone", "0241234567", "1234");
        boolean samePhoneTransfer = ama.transfer(duplicatePhoneWallet, 100.0, "1234");
        System.out.println("Self transfer rejected: " + !selfTransfer);
        System.out.println("Same-phone transfer rejected: " + !samePhoneTransfer);

        // 6. Withdrawal larger than balance
        boolean overBalanceWithdraw = kwame.withdraw(5000.0, "4321");
        System.out.println("Withdraw > balance (Kwame 5000): " + overBalanceWithdraw);

        // 7. Withdrawal that breaks the daily limit (500 + 1000 = 1500 used today)
        boolean overLimitWithdraw = ama.withdraw(4000.0, "1234");
        System.out.println("Withdraw > daily limit (Ama 4000): " + overLimitWithdraw);

        // 8. PIN change + withdraw with new PIN
        boolean pinChanged = ama.changePin("1234", "2468");
        boolean withdrawNewPin = ama.withdraw(100.0, "2468");
        System.out.println("Change PIN (1234 -> 2468): " + pinChanged);
        System.out.println("Withdraw with new PIN (Ama 100): " + withdrawNewPin);

        // 9. Invalid phone number caught
        try {
            new MoMoWallet("Kojo Mensah", "1234567890", "1111");
            System.out.println("ERROR: Invalid phone was not caught");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // 10. Invalid PIN & blank ownerName caught (current constructor checks)
        try {
            new MoMoWallet("", "0241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught empty ownerName: " + e.getMessage());
        }
        try {
            new MoMoWallet("Kofi", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }

        // Final states
        System.out.println(ama + " | txns: " + ama.getTransactionCount());
        System.out.println(kwame + " | txns: " + kwame.getTransactionCount());
    }
}
