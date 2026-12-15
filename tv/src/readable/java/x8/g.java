package x8;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

/** Address.java */
public final class g {
    private g() {}

    public static int a(int number) {
        if (number == 1) {
            return 4;
        } else if (number == 2) {
            return 16;
        } else {
            throw new IllegalArgumentException("unknown address family");
        }
    }

    public static int b(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return 1;
        } else if (inetAddress instanceof Inet6Address) {
            return 2;
        } else {
            throw new IllegalArgumentException("unknown address family");
        }
    }

    public static String c(byte[] bytes) {
        StringBuffer buffer = new StringBuffer();
        buffer.append(bytes[0] & 255);
        buffer.append(".");
        buffer.append(bytes[1] & 255);
        buffer.append(".");
        buffer.append(bytes[2] & 255);
        buffer.append(".");
        buffer.append(bytes[3] & 255);
        return buffer.toString();
    }

    public static InetAddress d(InetAddress inetAddress, int number) {
        int number2 = a(b(inetAddress)) * 8;
        if (number < 0 || number > number2) {
            throw new IllegalArgumentException("invalid mask length");
        } else if (number == number2) {
            return inetAddress;
        } else {
            byte[] address = inetAddress.getAddress();
            int number3 = number / 8;
            number2 = number3 + 1;

            while (true) {
                int number4 = address.length;
                int number5 = 0;
                if (number2 >= number4) {
                    byte octet = 0;
                    number2 = number5;

                    for (number5 = octet; number2 < number % 8; number2++) {
                        number5 |= 1 << 7 - number2;
                    }

                    address[number3] = (byte)(address[number3] & number5);

                    try {
                        return InetAddress.getByAddress(address);
                    } catch (UnknownHostException unknownHostException) {
                        throw new IllegalArgumentException("invalid address");
                    }
                }

                address[number2] = 0;
                number2++;
            }
        }
    }
}
