package f2;

/** TabFragment.kt */
public final class L$y$a$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final f2.L$y$a$a$b$a e;

    static {
        f2.L$y$a$a$b$a item = new f2.L$y$a$a$b$a();
        e = item;
    }

    public L$y$a$a$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "$this$hideIf");
        return Boolean.TRUE;
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        Number number = (Number) object2;
        int value = number.intValue();
        Boolean item2 = this.a(item, value);
        return item2;
    }
}
