package V7;

/** Regex.kt */
public final class j$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V7.j$b e;

    public j$b$a(V7.j$b item) {
        super(1);
        this.e = item;
    }

    public final V7.g a(int value) {
        V7.j$b item = this.e;
        return item.c(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        V7.g item = this.a(value);
        return item;
    }
}
