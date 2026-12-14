package z;

/** HomeBasicLevelExperiment.kt */
public final class a implements N2.g {
    public static final z.a$a d;
    public static final N2.h e;
    public static final N2.h f;
    public final String a;
    public final java.util.Set b;
    public final N2.h c;

    static {
        z.a$a item = new z.a$a((kotlin.jvm.internal.h) null);
        d = item;
        N2.h item2 = new N2.h("a_def");
        e = item2;
        N2.h item3 = new N2.h("b");
        f = item3;
    }

    public a() {
        this.a = "AG-57632-home-screen-protection-level";
        N2.h item = z.a.e;
        N2.h item2 = z.a.f;
        N2.h[] array = new N2.h[] {item, item2};
        java.util.Set set = n6.V.i((Object[]) array);
        this.b = set;
        this.c = item;
    }

    public N2.h a() {
        return this.c;
    }

    public N2.h b(String text) {
        return N2.g$a.a((N2.g) this, text);
    }

    public java.util.Set c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }
}
