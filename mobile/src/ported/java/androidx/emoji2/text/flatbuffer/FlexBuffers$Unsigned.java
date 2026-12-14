package androidx.emoji2.text.flatbuffer;

/** FlexBuffers.java */
class FlexBuffers$Unsigned {
    public FlexBuffers$Unsigned() {}

    public static int byteToUnsignedInt(byte value) {
        return ((int) value & 255);
    }

    public static long intToUnsignedLong(int value) {
        long value2 = (long) value;
        return (value2 & 4294967295L);
    }

    public static int shortToUnsignedInt(short value) {
        return ((int) value & 65535);
    }
}
