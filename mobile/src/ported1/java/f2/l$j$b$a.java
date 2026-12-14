package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$j$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final f2.l$j$b$a e;

    static {
        f2.l$j$b$a item = new f2.l$j$b$a();
        e = item;
    }

    public l$j$b$a() {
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
