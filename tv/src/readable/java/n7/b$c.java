package n7;

import s7.j$a;

/** Flags.java */
public class b$c extends n7.b$d {
    public final j$a[] c;

    public b$c(int number, j$a[] values) {
        super(number, g(values), null);
        this.c = values;
    }

    private static void f(int number) {
        throw new IllegalArgumentException(
            String.format(
                "Argument for @NotNull parameter '%s' of %s.%s must not be null",
                "enumEntries",
                "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField",
                "bitWidth"
            )
        );
    }

    public static int g(Object[] items) {
        if (items == null) {
            f(0);
        }

        int number = items.length - 1;
        if (number == 0) {
            return 1;
        } else {
            for (int index = 31; index >= 0; index--) {
                if ((1 << index & number) != 0) {
                    return index + 1;
                }
            }

            StringBuilder builder = new StringBuilder();
            builder.append("Empty enum: ");
            builder.append(items.getClass());
            throw new IllegalStateException(builder.toString());
        }
    }

    public Object d(int number) {
        return this.h(number);
    }

    public int e(Object value) {
        return this.i((j$a)value);
    }

    public j$a h(int number) {
        int number2 = super.b;
        int number3 = super.a;

        for (Object elementOfvar6 : this.c) {
            j$a value = (j$a) elementOfvar6;
            if (value.getNumber() == (number & (1 << number2) - 1 << number3) >> number3) {
                return value;
            }
        }

        return null;
    }

    public int i(j$a value) {
        return value.getNumber() << super.a;
    }
}
