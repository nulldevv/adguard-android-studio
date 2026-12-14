package b2;

/** RelatedToWatchdogExtension.kt */
public final class o0 {
    private o0() {}

    public static final void a(b2.m0 item, android.app.Activity activity, android.view.View sourceView, t7.a negativeButtonAction) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        kotlin.jvm.internal.p.g((Object) negativeButtonAction, "negativeButtonAction");
        b2.o0$a item2 = new b2.o0$a(negativeButtonAction);
        C4.c.b(activity, "Alarm access permission watchdog dialog", (y4.f) null, sourceView, (kotlin.jvm.functions.Function1) item2, 4, (Object) null);
    }
}
