package z8;

/** hexdump.java */
public class d {
    public static final char[] a = "0123456789ABCDEF".toCharArray();

    public static String a(String text, byte[] bytes) {
        return b(text, bytes, 0, bytes.length);
    }

    public static String b(String text, byte[] bytes, int number, int number2) {
        StringBuffer buffer = new StringBuffer();
        StringBuffer buffer2 = new StringBuffer();
        buffer2.append(number2);
        buffer2.append("b");
        buffer.append(buffer2.toString());
        if (text != null) {
            buffer2 = new StringBuffer();
            buffer2.append(" (");
            buffer2.append(text);
            buffer2.append(")");
            buffer.append(buffer2.toString());
        }

        buffer.append(':');
        int number3 = buffer.toString().length() + 8 & -8;
        buffer.append('\t');
        int number4 = (80 - number3) / 3;

        for (int index = 0; index < number2; index++) {
            if (index != 0 && index % number4 == 0) {
                buffer.append('\n');

                for (int index2 = 0; index2 < number3 / 8; index2++) {
                    buffer.append('\t');
                }
            }

            byte octet = bytes[index + number];
            char[] characters = a;
            buffer.append(characters[(octet & 255) >> 4]);
            buffer.append(characters[octet & 15]);
            buffer.append(' ');
        }

        buffer.append('\n');
        return buffer.toString();
    }
}
