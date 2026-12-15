package T4;

import T4.c$b;
import h8.d;
import java.io.Closeable;
import java.util.Arrays;

/** JsonReader.java */
public abstract class c implements Closeable {
    public static final String[] n = new String[128];
    public int e;
    public int[] i = new int[32];
    public String[] j = new String[32];
    public int[] k = new int[32];
    public boolean l;
    public boolean m;

    static {
        for (int index = 0; index <= 31; index++) {
            n[index] = String.format("\\u%04x", index);
        }

        String[] strings = n;
        strings[34] = "\\\"";
        strings[92] = "\\\\";
        strings[9] = "\\t";
        strings[8] = "\\b";
        strings[10] = "\\n";
        strings[13] = "\\r";
        strings[12] = "\\f";
    }

    public static c B(d value) {
        return new e(value);
    }

    public static void W(h8.c value, String text) {
        String[] strings = n;
        value.I(34);
        int number = text.length();
        int number2 = 0;
        int number3 = 0;

        while (number2 < number) {
            int number4;
            label38: {
                char character = text.charAt(number2);
                String text2;
                if (character < 128) {
                    String text3 = strings[character];
                    text2 = text3;
                    if (text3 == null) {
                        number4 = number3;
                        break label38;
                    }
                } else if (character == 8232) {
                    text2 = "\\u2028";
                } else {
                    number4 = number3;
                    if (character != 8233) {
                        break label38;
                    }

                    text2 = "\\u2029";
                }

                if (number3 < number2) {
                    value.j0(text, number3, number2);
                }

                value.b0(text2);
                number4 = number2 + 1;
            }

            number2++;
            number3 = number4;
        }

        if (number3 < number) {
            value.j0(text, number3, number);
        }

        value.I(34);
    }

    public static void f(h8.c value, String text) {
        W(value, text);
    }

    public abstract c$b J();

    public final void N(int number) {
        int number2 = this.e;
        int[] indices = this.i;
        if (number2 == indices.length) {
            if (number2 == 256) {
                StringBuilder builder = new StringBuilder();
                builder.append("Nesting too deep at ");
                builder.append(this.getPath());
                throw new a(builder.toString());
            }

            this.i = Arrays.copyOf(indices, indices.length * 2);
            String[] strings = this.j;
            this.j = (String[])Arrays.copyOf((Object[])strings, strings.length * 2);
            indices = this.k;
            this.k = Arrays.copyOf(indices, indices.length * 2);
        }

        indices = this.i;
        number2 = this.e++;
        indices[number2] = number;
    }

    public abstract double O();

    public abstract int S(T4.c$a value);

    public abstract void T();

    public abstract String Z();

    public abstract int e0();

    public final T4.b g0(String text) throws T4.b {
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append(" at path ");
        builder.append(this.getPath());
        throw new T4.b(builder.toString());
    }

    public final String getPath() {
        return T4.d.a(this.e, this.i, this.j, this.k);
    }

    public abstract void i();

    public abstract void j();

    public abstract void l();

    public abstract void m();

    public abstract boolean o();

    public abstract String q();

    public abstract boolean u();

    public abstract void w();
}
