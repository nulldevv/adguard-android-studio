package C;

/** ExtensionMeta.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final C.c$b e;

    static {
        C.c$b item = new C.c$b();
        e = item;
    }

    public c$b() {
        super(2);
    }

    public final void a(c4.b arrayView, String url) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) url, "url");
        arrayView.g(url);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
