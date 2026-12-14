package u9;

/** Serial.java */
public final class J0 {
    private J0() {}

    public static int a(long value, long value2) {
        int value3 = Long.compare(value, 0L);
        if (value3 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(value);
            stringBuffer.append(" out of range");
            String text = stringBuffer.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value4 = Long.compare(value, 4294967295L);
        if (value4 > 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(value);
            stringBuffer2.append(" out of range");
            String text2 = stringBuffer2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        int value5 = Long.compare(value2, 0L);
        if (value5 < 0) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(value2);
            stringBuffer3.append(" out of range");
            String text3 = stringBuffer3.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
        int value6 = Long.compare(value2, 4294967295L);
        if (value6 > 0) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(value2);
            stringBuffer4.append(" out of range");
            String text4 = stringBuffer4.toString();
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
            throw illegalArgumentException4;
        }
        long value7 = (value - value2);
        int value8 = Long.compare(value7, 4294967295L);
        if (value8 < 0) {
            int value9 = Long.compare(value7, -4294967295L);
            if (value9 >= 0) {
                return (int) value7;
            }
            long value10 = (value7 + 4294967296L);
            return (int) value10;
        }
        long value11 = (value7 - 4294967296L);
        return (int) value11;
    }
}
