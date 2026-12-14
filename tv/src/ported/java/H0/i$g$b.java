package H0;

/** PlusState.kt */
public final class i$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H0.i$g$b e;

    static {
        H0.i$g$b item = new H0.i$g$b();
        e = item;
    }

    public i$g$b() {
        super(1);
    }

    public final H0.i$e a(f3.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        String text = it.o("licenseKey");
        if (text != null) {
            return new H0.i$e(text);
        }
        return new H0.i$e("");
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        H0.i$e item2 = this.a(item);
        return item2;
    }
}
