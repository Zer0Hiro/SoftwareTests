// using BankAccountNS;

namespace BankAccountNS.Tests
{
    [TestClass()]
    public class BankAccountTests
    {
        [TestMethod()]
        public void Debit_WithValidAmount_UpdatesBalance()
        {
            // arrange
            double beginningBalance = 11.99;
            double debitAmount = 4.55;
            double expected = 7.44;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act
            account.Debit(debitAmount);
            // assert
            double actual = account.Balance;
            Assert.AreEqual(expected, actual, 0.001, "Account not debited correctly");
        }

        [TestMethod()]
        public void Debit_WhenAmountIsLessThanZero_ShouldThrowArgumentOutOfRange()
        {
            // arrangeoed
            double beginningBalance = 11.99;
            double debitAmount = -100.00;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act:
            Exception ex = Assert.ThrowsExactly<ArgumentOutOfRangeException>(() => account.Debit(debitAmount));
            // assert: exact exception is thrown
            StringAssert.Contains(ex.Message, BankAccount.DebitAmountLessThanZeroMessage);
        }

        [TestMethod()]
        public void Debit_WhenAmountIsMoreThanBalance_ShouldThrowArgumentOutOfRange()
        {
            // arrange
            double beginningBalance = 11.99;
            double debitAmount = 15;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act and assert
            Assert.ThrowsExactly<ArgumentOutOfRangeException>(() => account.Debit(debitAmount));
        }

        [TestMethod()]
        public void Debit_WhenAccountIsFrozen_DoesNotChangeBalance()
        {
            //arrange
            double beginningBalance = 10;
            double debitAmount = 15;
            BankAccount account = new BankAccount("Mr. Homo Bryan", beginningBalance);
            account.FreezeAccount();

            // act and assert 1: exception is thrown
            Exception ex = Assert.ThrowsExactly<Exception>(() => account.Debit(debitAmount));
            Assert.AreEqual("Account frozen", ex.Message);

            // assert 2: balance didnt change
            Assert.AreEqual(beginningBalance, account.Balance, 0.001, "Account Can Not Be Debited While Frozen");
        }

        [TestMethod()]
        public void Debit_WhenAmountEqualsBalance_BalanceBecomesZero()
        {
            // arrange
            double beginningBalance = 10;
            double debitAmount = 10;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act
            account.Debit(debitAmount);
            // assert
            Assert.AreEqual(0, account.Balance, 0.001, "Debiting the whole balance should leave zero");
        }

        [TestMethod()]
        public void Debit_WhenAmountIsZero_DoesNotChangeBalance()
        {
            // arrange
            double beginningBalance = 10;
            double debitAmount = 0;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act
            account.Debit(debitAmount);
            // assert
            Assert.AreEqual(beginningBalance, account.Balance, 0.001, "Debiting zero should not change balance");
        }

        [TestMethod()]
        public void Debit_WhenAccountIsFrozenAndAmountIsValid_ShouldThrowAndNotChangeBalance()
        {
            // arrange
            double beginningBalance = 10;
            double debitAmount = 5; // valid amount: only the freeze should block it
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            account.FreezeAccount();
            // act
            Exception ex = Assert.ThrowsExactly<Exception>(() => account.Debit(debitAmount));
            // assert
            Assert.AreEqual("Account frozen", ex.Message);
            Assert.AreEqual(beginningBalance, account.Balance, 0.001, "Account Can Not Be Debited While Frozen");
        }   

        [TestMethod()]
        public void Debit_WhenAmountIsNaN_ShouldThrowArgumentOutOfRange()
        {
            // arrange
            double beginningBalance = 10;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act and assert: NaN fails both comparisons in Debit
            Assert.ThrowsExactly<ArgumentOutOfRangeException>(() => account.Debit(double.NaN));
            Assert.AreEqual(beginningBalance, account.Balance, 0.001, "Balance must not become NaN");
        }

        [TestMethod()]
        public void Debit_WhenAmountIsNegativeAndBalanceIsNegative_ShouldThrowLessThanZeroMessage()
        {
            // arrange: negative balance makes the negative amount also "exceed" the balance
            double beginningBalance = -50;
            double debitAmount = -10;
            BankAccount account = new BankAccount("Mr. Bryan Walton", beginningBalance);
            // act
            Exception ex = Assert.ThrowsExactly<ArgumentOutOfRangeException>(() => account.Debit(debitAmount));
            // assert: the negative-amount >> exceeds-balance 
            StringAssert.Contains(ex.Message, BankAccount.DebitAmountLessThanZeroMessage);
            Assert.AreEqual(beginningBalance, account.Balance, 0.001, "Balance must not change");
        }
    }
}
