using Microsoft.VisualStudio.TestTools.UnitTesting;
using StubsAndShimsDemo;
using StubsAndShimsDemo.Fakes;

namespace TestProject
{
    [TestClass]
    public class StockAnalyzerTests
    {
        // Price and dependency are hard coded in GetContosoPrice
        [TestMethod]
        public void GetContosoPrice_ReturnsPrice_AndUsesCompanyCode()
        {
            int priceToReturn = 345;
            string companyCodeUsed = "";
            var stub = new StubIStockFeed
            {
                GetSharePriceString = company =>
                {
                    companyCodeUsed = company;
                    return priceToReturn;
                }
            };

            int actual = new StockAnalyzer(stub).GetContosoPrice();

            Assert.AreEqual(priceToReturn, actual);
            Assert.AreEqual("COOO", companyCodeUsed);
        }

        // Getter and setter for property
        [TestMethod]
        public void MySampleValue_GetAndSet()
        {
            int stored = 5;
            IStockFeed feed = new StubIStockFeed
            {
                MySampleValueGet = () => stored,
                MySampleValueSetInt32 = value => stored = value
            };

            Assert.AreEqual(5, feed.MySampleValue);
            feed.MySampleValue = 42;
            Assert.AreEqual(42, stored);
        }

        // Generic method
        [TestMethod]
        public void GetValue_Generic()
        {
            var stub = new StubIStockFeed();
            stub.GetValueOf1<int>(() => 10);
            IStockFeed feed = stub;

            Assert.AreEqual(10, feed.GetValue<int>());
        }
    }
}