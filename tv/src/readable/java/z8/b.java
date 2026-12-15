package z8;

import java.io.ByteArrayOutputStream;

/** base32.java */
public class b {
    public String a;
    public boolean b;
    public boolean c;

    public b(String text, boolean flag, boolean flag2) {
        this.a = text;
        this.b = flag;
        this.c = flag2;
    }

    public static int a(int number) {
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    if (number != 4) {
                        return number != 5 ? -1 : 0;
                    } else {
                        return 1;
                    }
                } else {
                    return 3;
                }
            } else {
                return 4;
            }
        } else {
            return 6;
        }
    }

    public String b(byte[] bytes) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        for (int index = 0; index < (bytes.length + 4) / 5; index++) {
            short[] values = new short[5];
            int number = 0;

            int number2;
            for (number2 = 5; number < 5; number++) {
                int number3 = index * 5 + number;
                if (number3 < bytes.length) {
                    values[number] = (short)(bytes[number3] & 255);
                } else {
                    values[number] = 0;
                    number2--;
                }
            }

            int number4 = a(number2);
            int number5 = values[0];
            byte octet = (byte)(number5 >> 3 & 31);
            int number6 = values[1];
            byte octet2 = (byte)((number5 & 7) << 2 | number6 >> 6 & 3);
            byte octet3 = (byte)(number6 >> 1 & 31);
            number5 = values[2];
            byte octet4 = (byte)((number6 & 1) << 4 | number5 >> 4 & 15);
            number6 = values[3];
            byte octet5 = (byte)((number5 & 15) << 1 | number6 >> 7 & 1);
            byte octet6 = (byte)(number6 >> 2 & 31);
            number5 = values[4];
            byte octet7 = (byte)(number5 >> 5 & 7 | (number6 & 3) << 3);
            byte octet8 = (byte)(number5 & 31);
            number5 = 0;

            while (true) {
                number6 = 8 - number4;
                if (number5 >= number6) {
                    if (this.b) {
                        for (int index2 = number6; index2 < 8; index2++) {
                            byteArrayOutputStream.write(61);
                        }
                    }
                    break;
                }

                char character = this.a.charAt(new int[]{octet, octet2, octet3, octet4, octet5, octet6, octet7, octet8}[number5]);
                char character2 = character;
                if (this.c) {
                    character2 = Character.toLowerCase(character);
                }

                byteArrayOutputStream.write(character2);
                number5++;
            }
        }

        return new String(byteArrayOutputStream.toByteArray());
    }
}
