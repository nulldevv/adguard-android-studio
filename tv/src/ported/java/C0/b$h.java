package C0;

/** OrbotSupporter.kt */
public final class b$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C0.b$h e;

    static {
        C0.b$h item = new C0.b$h();
        e = item;
    }

    public b$h() {
        super(1);
    }

    public final String a(android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) intent, "$this$getExtraAndLog");
        return intent.getStringExtra("org.torproject.android.intent.extra.SOCKS_PROXY_HOST");
    }

    public Object invoke(Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        String text = this.a(intent);
        return text;
    }
}
