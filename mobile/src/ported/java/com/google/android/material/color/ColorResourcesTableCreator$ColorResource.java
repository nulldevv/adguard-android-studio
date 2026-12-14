package com.google.android.material.color;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$ColorResource {
    private final short entryId;
    private final String name;
    private final byte packageId;
    private final byte typeId;
    private final int value;

    public ColorResourcesTableCreator$ColorResource(int value, String text, int value2) {
        this.name = text;
        this.value = value2;
        int value3 = (65535 & value);
        short value4 = (short) value3;
        this.entryId = value4;
        int value5 = (value >> 16);
        int value6 = (value5 & 255);
        byte value7 = (byte) value6;
        this.typeId = value7;
        int value8 = (value >> 24);
        int value9 = (value8 & 255);
        byte value10 = (byte) value9;
        this.packageId = value10;
    }

    public static short access$000(com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource) {
        return colorResource.entryId;
    }

    public static String access$100(com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource) {
        return colorResource.name;
    }

    public static int access$1400(com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource) {
        return colorResource.value;
    }

    public static byte access$200(com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource) {
        return colorResource.typeId;
    }

    public static byte access$300(com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource) {
        return colorResource.packageId;
    }
}
