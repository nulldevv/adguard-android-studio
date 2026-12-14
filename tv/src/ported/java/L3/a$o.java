package L3;

/** AbstractRecyclerPackager.kt */
public final class a$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L3.n$d e;

    public a$o(L3.n$d item) {
        super(1);
        this.e = item;
    }

    public final L3.p a(int value) {
        L3.n$d item = this.e;
        return item.a(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        L3.p item = this.a(value);
        return item;
    }
}
