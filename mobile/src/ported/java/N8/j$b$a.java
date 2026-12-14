package N8;

/** Regex.kt */
public final class j$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N8.j$b e;

    public j$b$a(N8.j$b item) {
        super(1);
        this.e = item;
    }

    public final N8.g a(int value) {
        N8.j$b item = this.e;
        return item.get(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        N8.g item = this.a(value);
        return item;
    }
}
