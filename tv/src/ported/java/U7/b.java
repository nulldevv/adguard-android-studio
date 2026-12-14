package U7;

/** Sequences.kt */
public final class b implements U7.h, U7.c {
    public final U7.h a;
    public final int b;

    public b(U7.h sequence, int value) {
        kotlin.jvm.internal.p.f((Object) sequence, "sequence");
        this.a = sequence;
        this.b = value;
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("count must be non-negative, but was ");
            stringBuilder.append(value);
            stringBuilder.append((char) 46);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public static final int b(U7.b item) {
        return item.b;
    }

    public static final U7.h c(U7.b item) {
        return item.a;
    }

    public U7.h a(int value) {
        int value2 = this.b;
        int value3 = (value2 + value);
        if (value3 >= 0) {
            U7.h item = this.a;
            U7.b item2 = new U7.b(item, value3);
            return item2;
        }
        U7.b item3 = new U7.b((U7.h) this, value);
        return item3;
    }

    public java.util.Iterator iterator() {
        U7.b$a item = new U7.b$a(this);
        return item;
    }
}
