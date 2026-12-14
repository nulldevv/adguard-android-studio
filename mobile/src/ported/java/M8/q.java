package M8;

/** Sequences.kt */
public final class q implements M8.h, M8.c {
    public final M8.h a;
    public final int b;
    public final int c;

    public q(M8.h sequence, int value, int value2) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
        this.a = sequence;
        this.b = value;
        this.c = value2;
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("startIndex should be non-negative, but is ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (value2 < 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("endIndex should be non-negative, but is ");
            stringBuilder2.append(value2);
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        if (value2 < value) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("endIndex should be not less than startIndex, but was ");
            stringBuilder3.append(value2);
            stringBuilder3.append(" < ");
            stringBuilder3.append(value);
            String text5 = stringBuilder3.toString();
            String text6 = text5.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text6);
            throw illegalArgumentException3;
        }
    }

    public static final int c(M8.q item) {
        return item.c;
    }

    public static final M8.h d(M8.q item) {
        return item.a;
    }

    public static final int e(M8.q item) {
        return item.b;
    }

    public M8.h a(int value) {
        int value2 = this.f();
        if (value < value2) {
            M8.h item = this.a;
            int value3 = this.b;
            int value4 = (value + value3);
            M8.q item2 = new M8.q(item, value3, value4);
            return item2;
        }
        return this;
    }

    public M8.h b(int value) {
        int value2 = this.f();
        if (value < value2) {
            M8.h item = this.a;
            int value3 = this.b;
            int value4 = (value3 + value);
            int value5 = this.c;
            M8.q item2 = new M8.q(item, value4, value5);
            return item2;
        }
        M8.h item3 = M8.k.e();
        return item3;
    }

    public final int f() {
        int value = this.c;
        int value2 = this.b;
        return (value - value2);
    }

    public java.util.Iterator iterator() {
        M8.q$a item = new M8.q$a(this);
        return item;
    }
}
