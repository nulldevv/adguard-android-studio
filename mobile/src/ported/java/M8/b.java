package M8;

/** Sequences.kt */
public final class b implements M8.h, M8.c {
    public final M8.h a;
    public final int b;

    public b(M8.h sequence, int value) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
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

    public static final int c(M8.b item) {
        return item.b;
    }

    public static final M8.h d(M8.b item) {
        return item.a;
    }

    public M8.h a(int value) {
        int value2 = this.b;
        int value3 = (value2 + value);
        if (value3 >= 0) {
            M8.h item = this.a;
            M8.q item2 = new M8.q(item, value2, value3);
            return item2;
        }
        M8.r item3 = new M8.r((M8.h) this, value);
        return item3;
    }

    public M8.h b(int value) {
        int value2 = this.b;
        int value3 = (value2 + value);
        if (value3 >= 0) {
            M8.h item = this.a;
            M8.b item2 = new M8.b(item, value3);
            return item2;
        }
        M8.b item3 = new M8.b((M8.h) this, value);
        return item3;
    }

    public java.util.Iterator iterator() {
        M8.b$a item = new M8.b$a(this);
        return item;
    }
}
