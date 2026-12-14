package S7;

/** ClassicBuiltinSpecialProperties.kt */
public final class i$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.i$a e;

    static {
        S7.i$a item = new S7.i$a();
        e = item;
    }

    public i$a() {
        super(1);
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S7.i item = S7.i.a;
        boolean flag = item.b(it);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
