package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    void whenCreateAccountWithValidAccountNumberThenSuccess() {
        // Arrange & Act
        var account = new BankAccount("ACC001");

        // Assert
        assertEquals("ACC001", account.getAccountNumber());
        assertEquals(0.0, account.getBalance(), 0.001);
        assertTrue(account.isActive());
    }

    @Test
    void whenCreateAccountWithNullAccountNumberThenThrowException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(null);
        });
    }

    @Test
    void whenCreateAccountWithEmptyAccountNumberThenThrowException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("");
        });
    }

    @Test
    void whenCreateAccountWithWhitespaceAccountNumberThenThrowException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("   ");
        });
    }

    @Test
    void whenCreateAccountWithInitialBalanceThenSuccess() {
        // Arrange & Act
        var account = new BankAccount("ACC001", 100.0);

        // Assert
        assertEquals("ACC001", account.getAccountNumber());
        assertEquals(100.0, account.getBalance(), 0.001);
        assertTrue(account.isActive());
    }

    @Test
    void whenCreateAccountWithNegativeInitialBalanceThenThrowException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("ACC001", -50.0);
        });
    }

    @Test
    void whenCreateAccountWithZeroInitialBalanceThenSuccess() {
        // Arrange & Act
        var account = new BankAccount("ACC001", 0.0);

        // Assert
        assertEquals(0.0, account.getBalance(), 0.001);
        assertTrue(account.isActive());
    }

    @Test
    void whenDepositValidAmountThenBalanceIncreases() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act
        account.deposit(50.0);

        // Assert
        assertEquals(150.0, account.getBalance(), 0.001);
    }

    @Test
    void whenDepositNegativeAmountThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-50.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenDepositZeroAmountThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(0.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenDepositToInactiveAccountThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);
        account.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.deposit(50.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenWithdrawValidAmountThenBalanceDecreases() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act
        account.withdraw(30.0);

        // Assert
        assertEquals(70.0, account.getBalance(), 0.001);
    }

    @Test
    void whenWithdrawAllBalanceThenBalanceIsZero() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act
        account.withdraw(100.0);

        // Assert
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    void whenWithdrawNegativeAmountThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-30.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenWithdrawZeroAmountThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(0.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenWithdrawInsufficientFundsThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.withdraw(150.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenWithdrawFromInactiveAccountThenThrowException() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);
        account.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.withdraw(30.0);
        });
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenGetBalanceAfterOperationsThenReturnCorrectBalance() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act
        account.deposit(50.0);
        account.withdraw(30.0);

        // Assert
        assertEquals(120.0, account.getBalance(), 0.001);
    }

    @Test
    void whenGetAccountNumberThenReturnAccountNumber() {
        // Arrange
        var account = new BankAccount("ACC123");

        // Act
        var result = account.getAccountNumber();

        // Assert
        assertEquals("ACC123", result);
    }

    @Test
    void whenAccountIsActiveThenReturnTrue() {
        // Arrange
        var account = new BankAccount("ACC001");

        // Act
        var result = account.isActive();

        // Assert
        assertTrue(result);
    }

    @Test
    void whenAccountIsClosedThenReturnFalse() {
        // Arrange
        var account = new BankAccount("ACC001");
        account.closeAccount();

        // Act
        var result = account.isActive();

        // Assert
        assertFalse(result);
    }

    @Test
    void whenCloseAccountThenAccountBecomesInactive() {
        // Arrange
        var account = new BankAccount("ACC001", 100.0);

        // Act
        account.closeAccount();

        // Assert
        assertFalse(account.isActive());
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void whenTransferValidAmountThenBothAccountsUpdated() {
        // Arrange
        var sourceAccount = new BankAccount("ACC001", 100.0);
        var targetAccount = new BankAccount("ACC002", 50.0);

        // Act
        sourceAccount.transfer(targetAccount, 30.0);

        // Assert
        assertEquals(70.0, sourceAccount.getBalance(), 0.001);
        assertEquals(80.0, targetAccount.getBalance(), 0.001);
    }

    @Test
    void whenTransferNullTargetAccountThenThrowException() {
        // Arrange
        var sourceAccount = new BankAccount("ACC001", 100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            sourceAccount.transfer(null, 30.0);
        });
        assertEquals(100.0, sourceAccount.getBalance(), 0.001);
    }

    @Test
    void whenTransferFromInactiveAccountThenThrowException() {
        // Arrange
        var sourceAccount = new BankAccount("ACC001", 100.0);
        var targetAccount = new BankAccount("ACC002", 50.0);
        sourceAccount.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            sourceAccount.transfer(targetAccount, 30.0);
        });
        assertEquals(100.0, sourceAccount.getBalance(), 0.001);
        assertEquals(50.0, targetAccount.getBalance(), 0.001);
    }

    @Test
    void whenTransferToInactiveAccountThenThrowException() {
        // Arrange
        var sourceAccount = new BankAccount("ACC001", 100.0);
        var targetAccount = new BankAccount("ACC002", 50.0);
        targetAccount.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            sourceAccount.transfer(targetAccount, 30.0);
        });
        assertEquals(100.0, sourceAccount.getBalance(), 0.001);
        assertEquals(50.0, targetAccount.getBalance(), 0.001);
    }

    @Test
    void whenTransferInsufficientFundsThenThrowException() {
        // Arrange
        var sourceAccount = new BankAccount("ACC001", 100.0);
        var targetAccount = new BankAccount("ACC002", 50.0);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            sourceAccount.transfer(targetAccount, 150.0);
        });
        assertEquals(100.0, sourceAccount.getBalance(), 0.001);
        assertEquals(50.0, targetAccount.getBalance(), 0.001);
    }

    @Test
    void whenTransferExactBalanceThenSourceAccountIsZero() {
        // Arrange
        var sourceAccount = new BankAccount("ACC001", 100.0);
        var targetAccount = new BankAccount("ACC002", 50.0);

        // Act
        sourceAccount.transfer(targetAccount, 100.0);

        // Assert
        assertEquals(0.0, sourceAccount.getBalance(), 0.001);
        assertEquals(150.0, targetAccount.getBalance(), 0.001);
    }
}

