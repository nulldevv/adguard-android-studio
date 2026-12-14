package I0;

/** OrbotSupporter.kt */
public final class b$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I0.b$l e;

    static {
        I0.b$l item = new I0.b$l();
        e = item;
    }

    public b$l() {
        super(1);
    }

    public final String a(android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) intent, "$this$getExtraAndLog");
        return intent.getStringExtra("org.torproject.android.intent.extra.STATUS");
    }

    public Object invoke(Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        String text = this.a(intent);
        return text;
    }
}
