package C0;

/** OrbotSupporter.kt */
public final class b$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C0.b$j e;

    static {
        C0.b$j item = new C0.b$j();
        e = item;
    }

    public b$j() {
        super(1);
    }

    public final Integer a(android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) intent, "$this$getExtraAndLog");
        int value = intent.getIntExtra("org.torproject.android.intent.extra.SOCKS_PROXY_PORT", 0);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        Integer integer = this.a(intent);
        return integer;
    }
}
