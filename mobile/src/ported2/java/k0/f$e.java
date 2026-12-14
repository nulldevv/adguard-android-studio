package k0;

/** TimelineTerminal_N88.kt */
public final class f$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.f$e e;

    static {
        k0.f$e item = new k0.f$e();
        e = item;
    }

    public f$e() {
        super(1);
    }

    public final Boolean a(r4.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.a();
        B5.a item = B5.a.Manifest;
        String text2 = item.getExtensionWithDot();
        boolean flag = N8.o.w(text, text2, false, 2, (Object) null);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        r4.i item = (r4.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
