package solid.lsp;

public class LSPCaller {

    public static void main(String[] args) {
        SavingAccount savingsAccount = new SavingAccount();
        FixedDepositAccount fixedDepositAccount = new FixedDepositAccount();

        showBalance(savingsAccount);
        showBalance(fixedDepositAccount);
        withdraw(savingsAccount, 100);
    }

    private static void showBalance(BankService bankService) {
        bankService.showBalance();
    }

    private static void withdraw(WithdrawableService withdrawableService, double amount) {
        withdrawableService.withdraw(amount);
    }
}
