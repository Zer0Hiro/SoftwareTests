using System;
using System.Collections.Generic;
using System.Dynamic;
using System.Linq;
using System.Security.Cryptography.X509Certificates;
using System.Text;
using System.Threading.Tasks;
using static Lab_Refactoring.DiscountManager;

namespace Lab_Refactoring
{
    public static class PriceExtensions
    {
        public static decimal ApplyDiscountForAccountStatus(this decimal price, decimal discountSize)
        {
            return price - price * discountSize;
        }

        public static decimal ApplyDiscountForTimeOfHavingAccount(this decimal price, int accountLoyalityInYears)
        {
            decimal loyalityDiscountInPercentage = (accountLoyalityInYears > Constants.MIN_Y_FOR_MAX_DISCOUNT_LOYALITY) ? (decimal)Constants.MAX_DISCOUNT_LOYALTY / 100 : (decimal)accountLoyalityInYears / 100;
            return price - (loyalityDiscountInPercentage * price);
        }

    }
    
    public class DiscountManager
    {
        public static class Constants //
        {
            public const int MAX_DISCOUNT_LOYALTY = 5;
            public const decimal DISCOUNT_FOR_SIMPLE_CUSTOMERS = 0.1m;
            public const decimal DISCOUNT_FOR_VALUABLE_CUSTOMERS = 0.3m;
            public const decimal DISCOUNT_FOR_MOST_VALUABLE_CUSTOMERS = 0.5m;
            public const int MIN_Y_FOR_MAX_DISCOUNT_LOYALITY = 5;
        }

        public enum AccountType
        {
            NotRegistered = 1,
            SimpleCustomer = 2,
            ValuableCustomer = 3,
            MostValuableCustomer = 4
        }

        public decimal ApplyDiscount(decimal originalPrice, AccountType accountType, int accountLoyalityInYears)
        { //
            decimal priceAfterDiscount = -1;
            switch (accountType) { //
                case AccountType.NotRegistered:
                    priceAfterDiscount = originalPrice;
                    break;
                case AccountType.SimpleCustomer:
                    priceAfterDiscount = originalPrice.ApplyDiscountForAccountStatus(Constants.DISCOUNT_FOR_SIMPLE_CUSTOMERS);
                    break;

                case AccountType.ValuableCustomer:
                    priceAfterDiscount = originalPrice.ApplyDiscountForAccountStatus(Constants.DISCOUNT_FOR_VALUABLE_CUSTOMERS);
                    break;

                case AccountType.MostValuableCustomer:
                    priceAfterDiscount = originalPrice.ApplyDiscountForAccountStatus(Constants.DISCOUNT_FOR_MOST_VALUABLE_CUSTOMERS);
                    break;

                default:
                    throw new NotImplementedException();

            }
            return priceAfterDiscount.ApplyDiscountForTimeOfHavingAccount(accountLoyalityInYears);
        }
    }

    class Program
    {
        static void Main(string[] args)
        {
            DiscountManager discountManager = new DiscountManager();
            decimal priceAfterDiscount = discountManager.ApplyDiscount(15, DiscountManager.AccountType.SimpleCustomer, 5);
            Console.WriteLine("Price after discout: " + priceAfterDiscount);
        }
    }

}
