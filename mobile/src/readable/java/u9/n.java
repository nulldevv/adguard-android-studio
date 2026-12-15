package u9;

import java.io.PrintStream;

/** Compression.java */
public class n {
    public u9.n$a[] a;
    public boolean b = n0.a("verbosecompression");

    public n() {
        this.a = new u9.n$a[17];
    }

    public void a(int number, j0 value) {
        if (number <= 16383) {
            int number2 = (value.hashCode() & 2147483647) % 17;
            u9.n$a value2 = new u9.n$a(null);
            value2.a = value;
            value2.b = number;
            u9.n$a[] values = this.a;
            value2.c = values[number2];
            values[number2] = value2;
            if (this.b) {
                PrintStream printStream = System.err;
                StringBuffer buffer = new StringBuffer();
                buffer.append("Adding ");
                buffer.append(value);
                buffer.append(" at ");
                buffer.append(number);
                printStream.println(buffer.toString());
            }
        }
    }

    public int b(j0 value) {
        int number = value.hashCode();
        u9.n$a value2 = this.a[(number & 2147483647) % 17];

        for (number = -1; value2 != null; value2 = value2.c) {
            if (value2.a.equals(value)) {
                number = value2.b;
            }
        }

        if (this.b) {
            PrintStream printStream = System.err;
            StringBuffer buffer = new StringBuffer();
            buffer.append("Looking for ");
            buffer.append(value);
            buffer.append(", found ");
            buffer.append(number);
            printStream.println(buffer.toString());
        }

        return number;
    }
}
