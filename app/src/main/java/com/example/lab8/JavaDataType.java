package com.example.lab8;

public class JavaDataType {
    private final String name;
    private final int bytes;
    private final int bits;
    private final String minValue;
    private final String maxValue;
    private final String description;
    private final String badgeColorHex;

    public JavaDataType(String name, int bytes, int bits, String minValue, String maxValue, String description, String badgeColorHex) {
        this.name = name;
        this.bytes = bytes;
        this.bits = bits;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.description = description;
        this.badgeColorHex = badgeColorHex;
    }

    public String getName() {
        return name;
    }

    public int getBytes() {
        return bytes;
    }

    public int getBits() {
        return bits;
    }

    public String getMinValue() {
        return minValue;
    }

    public String getMaxValue() {
        return maxValue;
    }

    public String getDescription() {
        return description;
    }

    public String getBadgeColorHex() {
        return badgeColorHex;
    }

    @Override
    public String toString() {
        return name + " (" + bytes + " байт / " + bits + " бит)";
    }
}
