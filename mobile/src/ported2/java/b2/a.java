package b2;

/** AdGuardVPNIntegrationSupport.kt */
public final class a {
    public static final b2.a a;

    static {
        b2.a item = new b2.a();
        a = item;
    }

    public a() {}

    public static void e(b2.a item, android.app.Activity activity, b2.a$a item2, android.view.View view, t7.a item3, t7.a item4, int value, Object object) {
        int value2 = (value & 8);
        if (value2 == 0) {
            item.d(activity, item2, view, item3, item4);
            return;
        }
        item.d(activity, item2, view, item3, (t7.a) null);
    }

    public final void a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        g5.k item = g5.k.a;
        g5.k.F(item, context, "adguardvpn:home", (android.view.View) null, false, 12, (Object) null);
    }

    public final void b(android.app.Activity activity, android.view.View sourceView, t7.a negativeButtonAction) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        kotlin.jvm.internal.p.g((Object) negativeButtonAction, "negativeButtonAction");
        b2.a$b item = new b2.a$b(negativeButtonAction);
        C4.c.b(activity, "Disable AdGuard VPN integration dialog", (y4.f) null, sourceView, (kotlin.jvm.functions.Function1) item, 4, (Object) null);
    }

    public final void c(android.app.Activity activity, android.view.View sourceView, t7.a onShow, t7.a positiveButtonAction) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        kotlin.jvm.internal.p.g((Object) onShow, "onShow");
        kotlin.jvm.internal.p.g((Object) positiveButtonAction, "positiveButtonAction");
        b2.a$c item = new b2.a$c(positiveButtonAction, onShow);
        C4.c.b(activity, "Install AdGuard VPN app", (y4.f) null, sourceView, (kotlin.jvm.functions.Function1) item, 4, (Object) null);
    }

    public final void d(android.app.Activity activity, b2.a$a strategy, android.view.View view, t7.a positiveButtonAction, t7.a item) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        kotlin.jvm.internal.p.g((Object) positiveButtonAction, "positiveButtonAction");
        String text = strategy.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Update ");
        stringBuilder.append(text);
        stringBuilder.append(" dialog");
        String text2 = stringBuilder.toString();
        b2.a$d item2 = new b2.a$d(strategy, positiveButtonAction, item);
        C4.c.b(activity, text2, (y4.f) null, view, (kotlin.jvm.functions.Function1) item2, 4, (Object) null);
    }
}
