package a7;

/** ClassicBuiltinSpecialProperties.kt */
public final class i$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.i$a e;

    static {
        a7.i$a item = new a7.i$a();
        e = item;
    }

    public i$a() {
        super(1);
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        a7.i item = a7.i.a;
        boolean flag = item.b(it);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
