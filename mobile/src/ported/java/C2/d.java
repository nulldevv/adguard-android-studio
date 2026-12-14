package C2;

/** LocaleSymbiote.kt */
public final class d extends T4.a {
    public final C2.c a;

    public d(C2.c localeSwitchAssistant) {
        super();
        kotlin.jvm.internal.p.g((Object) localeSwitchAssistant, "localeSwitchAssistant");
        this.a = localeSwitchAssistant;
    }

    public android.content.Context a(T4.d activity, android.content.Context baseContext) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) baseContext, "baseContext");
        C2.c item = this.a;
        return item.i(baseContext);
    }

    public void g(T4.d activity) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        super.g(activity);
        C2.c item = this.a;
        item.q();
    }
}
