import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.fail;

public class BankAccountTest {

    @Test
    @DisplayName("Newly opened account has zero balance")
    public void newlyOpenedAccountHasZeroBalance() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        assertThat(bankAccount.getBalance()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Single deposit")
    public void singleDeposit() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(100);
        assertThat(bankAccount.getBalance()).isEqualTo(100);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Multiple deposits")
    public void multipleDeposits() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(100);
        bankAccount.deposit(50);
        assertThat(bankAccount.getBalance()).isEqualTo(150);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Withdraw once")
    public void withdrawOnce() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(100);
        bankAccount.withdraw(75);
        assertThat(bankAccount.getBalance()).isEqualTo(25);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Withdraw twice")
    public void withdrawTwice() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(100);
        bankAccount.withdraw(80);
        bankAccount.withdraw(20);
        assertThat(bankAccount.getBalance()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can do multiple operations sequentially")
    public void canDoMultipleOperationsSequentially() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(100);
        bankAccount.deposit(110);
        bankAccount.withdraw(200);
        bankAccount.deposit(60);
        bankAccount.withdraw(50);
        assertThat(bankAccount.getBalance()).isEqualTo(20);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot check balance of closed account")
    public void cannotCheckBalanceOfClosedAccount() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.close();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.getBalance());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot deposit into closed account")
    public void cannotDepositIntoClosedAccount() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.close();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.deposit(50));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot deposit into unopened account")
    public void cannotDepositIntoUnopenedAccount() throws Exception {
        BankAccount bankAccount = new BankAccount();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.deposit(50));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot withdraw from closed account")
    public void cannotWithdrawFromClosedAccount() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.close();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.withdraw(50));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot close an account that was not opened")
    public void cannotCloseAnAccountThatWasNotOpened() throws Exception {
        BankAccount bankAccount = new BankAccount();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.close());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot open an already opened account")
    public void cannotOpenAnAlreadyOpenedAccount() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.open());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reopened account does not retain balance")
    public void reopenedAccountDoesNotRetainBalance() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(50);
        bankAccount.close();
        bankAccount.open();
        assertThat(bankAccount.getBalance()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot withdraw more than deposited")
    public void cannotWithdrawMoreThanDeposited() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(25);
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.withdraw(50));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot withdraw negative")
    public void cannotWithdrawNegative() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        bankAccount.deposit(100);
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.withdraw(-50));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cannot deposit negative")
    public void cannotDepositNegative() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        assertThatExceptionOfType(BankAccountActionInvalidException.class)
                .isThrownBy(() -> bankAccount.deposit(-50));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can handle concurrent transactions")
    public void canHandleConcurrentTransactions() throws Exception {
        BankAccount bankAccount = new BankAccount();
        bankAccount.open();
        Random random = new Random();
        Thread[] threads = new Thread[1000];
        for (int idx = 0; idx < 1000; idx++) {
            threads[idx] = new Thread(() -> {
                try {
                    bankAccount.deposit(1);
                    Thread.sleep(random.nextInt(10));
                    bankAccount.withdraw(1);
                } catch (BankAccountActionInvalidException e) {
                    fail("Exception should not be thrown: " + e.getMessage());
                } catch (InterruptedException ignored) {
                }
            });
            threads[idx].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        assertThat(bankAccount.getBalance()).isEqualTo(0);
    }

}
