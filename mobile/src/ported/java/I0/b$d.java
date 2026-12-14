package I0;

/** OrbotSupporter.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I0.b$d e;

    static {
        I0.b$d item = new I0.b$d();
        e = item;
    }

    public b$d() {
        super(1);
    }

    public final String a(android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) intent, "$this$getExtraAndLog");
        return intent.getStringExtra("org.torproject.android.intent.extra.HTTP_PROXY_HOST");
    }

    public Object invoke(Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        String text = this.a(intent);
        return text;
    }
}
