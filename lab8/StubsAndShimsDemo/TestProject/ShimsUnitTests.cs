using System;
using Microsoft.QualityTools.Testing.Fakes;
using Microsoft.VisualStudio.TestTools.UnitTesting;
using StubsAndShimsDemo;

namespace TestProject
{
    [TestClass]
    [DoNotParallelize] // Do not change the system data in parallel tests
    public class ShimsUnitTests
    {
        [TestMethod]
        public void Check_On1January2000_Throws()
        {
            using (ShimsContext.Create())
            {
                System.Fakes.ShimDateTime.NowGet = () => new DateTime(2000, 1, 1);
                Assert.ThrowsExactly<ApplicationException>(() => new Y2KChecker().Check());
            }
        }

        [TestMethod]
        public void Check_OnOtherDate_ReturnsYear()
        {
            using (ShimsContext.Create())
            {
                System.Fakes.ShimDateTime.NowGet = () => new DateTime(2015, 6, 15);
                Assert.AreEqual(2015, new Y2KChecker().Check());
            }
        }
    }
}