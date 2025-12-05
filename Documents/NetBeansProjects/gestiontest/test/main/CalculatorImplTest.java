/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package main;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Thibaut
 */
public class CalculatorImplTest {
    
    public CalculatorImplTest() {
    }
    
    @Test
    public void testMultiply() {
        System.out.println("multiply");
        int a = 0;
        int b = 0;
        CalculatorImpl instance = new CalculatorImpl();
        int expResult = 0;
        int result = instance.multiply(a, b);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of divide method, of class CalculatorImpl.
     */
    @Test
    public void testDivide() {
        System.out.println("divide");
        int a = 0;
        int b = 0;
        CalculatorImpl instance = new CalculatorImpl();
        int expResult = 0;
        int result = instance.divide(a, b);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of add method, of class CalculatorImpl.
     */
    @Test
    public final void testAdd()

{

   Calculator calc = new CalculatorImpl();

   int a, b, res;

   a = 5; b = 5;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("a et b positifs");

   }

   a = 0; b = 5;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("a nul");

   }

   a = 5; b = 0;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("b nul");

   }

   a = 0; b = 0;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("a et b nuls");

   }

   a = -5; b = 5;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("a negatif");

   }

   a = 5; b = -5;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("b negatif");

   }

   a = -5; b = -5;

   res = a + b;

   if (calc.add(a, b) != res)

   {

         fail("a et b negatif");

   }

}

    /**
     * Test of substract method, of class CalculatorImpl.
     */
    @Test
    public void testSubstract() {
        System.out.println("substract");
        int a = 0;
        int b = 0;
        CalculatorImpl instance = new CalculatorImpl();
        int expResult = 0;
        int result = instance.substract(a, b);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
