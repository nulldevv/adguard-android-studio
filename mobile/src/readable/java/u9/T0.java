package u9;

/** TTL.java */
public final class T0 {
    private T0() {}

    public static void a(long number) {
        if (number < 0L || number > 2147483647L) {
            throw new I(number);
        }
    }

    public static String b(long number) {
        a(number);
        StringBuffer buffer = new StringBuffer();
        long number2 = number % 60L;
        long number3 = number / 60L;
        number = number3 % 60L;
        long number4 = number3 / 60L;
        number3 = number4 % 24L;
        long number5 = number4 / 24L;
        number4 = number5 % 7L;
        number5 /= 7L;
        long number6;
        int number7 = (number6 = number5 - 0L) == 0L ? 0 : (number6 < 0L ? -1 : 1);
        if (number7 > 0) {
            StringBuffer buffer2 = new StringBuffer();
            buffer2.append(number5);
            buffer2.append("W");
            buffer.append(buffer2.toString());
        }

        long number8;
        int number9 = (number8 = number4 - 0L) == 0L ? 0 : (number8 < 0L ? -1 : 1);
        if (number9 > 0) {
            StringBuffer buffer3 = new StringBuffer();
            buffer3.append(number4);
            buffer3.append("D");
            buffer.append(buffer3.toString());
        }

        long number10;
        int number11 = (number10 = number3 - 0L) == 0L ? 0 : (number10 < 0L ? -1 : 1);
        if (number11 > 0) {
            StringBuffer buffer4 = new StringBuffer();
            buffer4.append(number3);
            buffer4.append("H");
            buffer.append(buffer4.toString());
        }

        long number12;
        int number13 = (number12 = number - 0L) == 0L ? 0 : (number12 < 0L ? -1 : 1);
        if (number13 > 0) {
            StringBuffer buffer5 = new StringBuffer();
            buffer5.append(number);
            buffer5.append("M");
            buffer.append(buffer5.toString());
        }

        if (number2 > 0L || number7 == 0 && number9 == 0 && number11 == 0 && number13 == 0) {
            StringBuffer buffer6 = new StringBuffer();
            buffer6.append(number2);
            buffer6.append("S");
            buffer.append(buffer6.toString());
        }

        return buffer.toString();
    }
}
