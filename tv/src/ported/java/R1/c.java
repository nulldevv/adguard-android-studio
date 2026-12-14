package R1;

/** LocaleSymbiote.kt */
public final class c extends Q3.a {
    public final R1.b a;

    public c(R1.b localeSwitchAssistant) {
        super();
        kotlin.jvm.internal.p.f((Object) localeSwitchAssistant, "localeSwitchAssistant");
        this.a = localeSwitchAssistant;
    }

    public android.content.Context a(Q3.d activity, android.content.Context baseContext) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) baseContext, "baseContext");
        R1.b item = this.a;
        return item.g(baseContext);
    }

    public void g(Q3.d activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        super.g(activity);
        R1.b item = this.a;
        item.o();
    }
}
