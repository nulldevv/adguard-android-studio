package N4;

/** AbstractRecyclerPackager.kt */
public final class a$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.P$d e;

    public a$r(N4.P$d item) {
        super(1);
        this.e = item;
    }

    public final N4.S a(int value) {
        N4.P$d item = this.e;
        return item.t(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        N4.S item = this.a(value);
        return item;
    }
}
