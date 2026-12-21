package com.example.lab8;

import org.junit.Test;
import static org.junit.Assert.*;

import java.math.BigInteger;

public class DataTypeCalculatorTest {

    private String getDataType(BigInteger number) {
        BigInteger byteMin = BigInteger.valueOf(Byte.MIN_VALUE);
        BigInteger byteMax = BigInteger.valueOf(Byte.MAX_VALUE);
        BigInteger shortMin = BigInteger.valueOf(Short.MIN_VALUE);
        BigInteger shortMax = BigInteger.valueOf(Short.MAX_VALUE);
        BigInteger intMin = BigInteger.valueOf(Integer.MIN_VALUE);
        BigInteger intMax = BigInteger.valueOf(Integer.MAX_VALUE);
        BigInteger longMin = BigInteger.valueOf(Long.MIN_VALUE);
        BigInteger longMax = BigInteger.valueOf(Long.MAX_VALUE);

        if (number.compareTo(byteMin) >= 0 && number.compareTo(byteMax) <= 0) {
            return "byte";
        } else if (number.compareTo(shortMin) >= 0 && number.compareTo(shortMax) <= 0) {
            return "short";
        } else if (number.compareTo(intMin) >= 0 && number.compareTo(intMax) <= 0) {
            return "int";
        } else if (number.compareTo(longMin) >= 0 && number.compareTo(longMax) <= 0) {
            return "long";
        }
        return "out_of_bounds";
    }

    @Test
    public void testByteRange() {
        assertEquals("byte", getDataType(new BigInteger("100")));
        assertEquals("byte", getDataType(new BigInteger("-128")));
        assertEquals("byte", getDataType(new BigInteger("127")));
    }

    @Test
    public void testShortRange() {
        assertEquals("short", getDataType(new BigInteger("32767")));
        assertEquals("short", getDataType(new BigInteger("-129")));
    }

    @Test
    public void testIntRange() {
        assertEquals("int", getDataType(new BigInteger("2147483647")));
        assertEquals("int", getDataType(new BigInteger("-32769")));
    }

    @Test
    public void testLongRange() {
        assertEquals("long", getDataType(new BigInteger("9223372036854775807")));
        assertEquals("long", getDataType(new BigInteger("-2147483649")));
    }

    @Test
    public void testOutOfBounds() {
        assertEquals("out_of_bounds", getDataType(new BigInteger("9223372036854775808")));
    }
}
