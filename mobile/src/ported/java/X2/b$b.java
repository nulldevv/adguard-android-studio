package X2;

/** UserRulesEditorViewModel.kt */
public final class b$b {
    public final int a;
    public final int b;
    public final String c;
    public final java.util.List d;
    public final kotlin.jvm.functions.Function1 e;
    public final X4.a f;

    public b$b(int value, int value2, String redirectToKbLink, java.util.List allRules, kotlin.jvm.functions.Function1 setAllRules, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) redirectToKbLink, "redirectToKbLink");
        kotlin.jvm.internal.p.g((Object) allRules, "allRules");
        kotlin.jvm.internal.p.g((Object) setAllRules, "setAllRules");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = value;
        this.b = value2;
        this.c = redirectToKbLink;
        this.d = allRules;
        this.e = setAllRules;
        this.f = colorStrategy;
    }

    public final java.util.List a() {
        return this.d;
    }

    public final X4.a b() {
        return this.f;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.c;
    }

    public final kotlin.jvm.functions.Function1 f() {
        return this.e;
    }
}
