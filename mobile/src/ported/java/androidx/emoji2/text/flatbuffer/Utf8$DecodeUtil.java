package androidx.emoji2.text.flatbuffer;

/** Utf8.java */
class Utf8$DecodeUtil {
    public Utf8$DecodeUtil() {}

    public static void handleFourBytes(byte value, byte value2, byte value3, byte value4, char[] array, int value5) {
        boolean flag = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value2);
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException;
        }
        int value6 = ((int) value << 28);
        int value7 = ((int) value2 + 112);
        int value8 = (value6 + value7);
        int value9 = (value8 >> 30);
        if (value9 != 0) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException2;
        }
        boolean flag2 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value3);
        if (flag2) {
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException3;
        }
        boolean flag3 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value4);
        if (flag3) {
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException4;
        }
        int value10 = ((int) value & 7);
        int value11 = (value10 << 18);
        int value12 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value2);
        int value13 = (value12 << 12);
        int value14 = (value11 | value13);
        int value15 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value3);
        int value16 = (value15 << 6);
        int value17 = (value14 | value16);
        int value18 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value4);
        int value19 = (value17 | value18);
        char value20 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.highSurrogate(value19);
        array[value5] = value20;
        int value21 = (value5 + 1);
        char value22 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.lowSurrogate(value19);
        array[value21] = value22;
    }

    public static void handleOneByte(byte value, char[] array, int value2) {
        char value3 = (char) (int) value;
        array[value2] = value3;
    }

    public static void handleThreeBytes(byte value, byte value2, byte value3, char[] array, int value4) {
        boolean flag = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value2);
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException;
        }
        if ((int) value != -32) {
            if ((int) value != -19) {
                boolean flag2 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value3);
                if (flag2) {
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Invalid UTF-8");
                    throw illegalArgumentException2;
                }
                int value5 = ((int) value & 15);
                int value6 = (value5 << 12);
                int value7 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value2);
                int value8 = (value7 << 6);
                int value9 = (value6 | value8);
                int value10 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value3);
                int value11 = (value9 | value10);
                char value12 = (char) value11;
                array[value4] = value12;
                return;
            }
            if ((int) value2 >= -96) {
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Invalid UTF-8");
                throw illegalArgumentException3;
            }
            boolean flag3 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value3);
            if (flag3) {
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("Invalid UTF-8");
                throw illegalArgumentException4;
            }
            int value13 = ((int) value & 15);
            int value14 = (value13 << 12);
            int value15 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value2);
            int value16 = (value15 << 6);
            int value17 = (value14 | value16);
            int value18 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value3);
            int value19 = (value17 | value18);
            char value20 = (char) value19;
            array[value4] = value20;
            return;
        }
        if ((int) value2 < -96) {
            IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException5;
        }
        if ((int) value != -19) {
            boolean flag4 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value3);
            if (flag4) {
                IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException("Invalid UTF-8");
                throw illegalArgumentException6;
            }
            int value21 = ((int) value & 15);
            int value22 = (value21 << 12);
            int value23 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value2);
            int value24 = (value23 << 6);
            int value25 = (value22 | value24);
            int value26 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value3);
            int value27 = (value25 | value26);
            char value28 = (char) value27;
            array[value4] = value28;
            return;
        }
        if ((int) value2 >= -96) {
            IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException7;
        }
        boolean flag5 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value3);
        if (flag5) {
            IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException("Invalid UTF-8");
            throw illegalArgumentException8;
        }
        int value29 = ((int) value & 15);
        int value30 = (value29 << 12);
        int value31 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value2);
        int value32 = (value31 << 6);
        int value33 = (value30 | value32);
        int value34 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value3);
        int value35 = (value33 | value34);
        char value36 = (char) value35;
        array[value4] = value36;
    }

    public static void handleTwoBytes(byte value, byte value2, char[] array, int value3) {
        if ((int) value < -62) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            throw illegalArgumentException;
        }
        boolean flag = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isNotTrailingByte(value2);
        if (flag) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            throw illegalArgumentException2;
        }
        int value4 = ((int) value & 31);
        int value5 = (value4 << 6);
        int value6 = androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.trailingByteValue(value2);
        int value7 = (value5 | value6);
        char value8 = (char) value7;
        array[value3] = value8;
    }

    private static char highSurrogate(int value) {
        int value2 = (value >>> 10);
        int value3 = (value2 + 55232);
        return (char) value3;
    }

    private static boolean isNotTrailingByte(byte value) {
        if ((int) value <= -65) {
            return false;
        }
        return true;
    }

    public static boolean isOneByte(byte value) {
        if ((int) value < 0) {
            return false;
        }
        return true;
    }

    public static boolean isThreeBytes(byte value) {
        if ((int) value >= -16) {
            return false;
        }
        return true;
    }

    public static boolean isTwoBytes(byte value) {
        if ((int) value >= -32) {
            return false;
        }
        return true;
    }

    private static char lowSurrogate(int value) {
        int value2 = (value & 1023);
        int value3 = (value2 + 56320);
        return (char) value3;
    }

    private static int trailingByteValue(byte value) {
        return ((int) value & 63);
    }
}
