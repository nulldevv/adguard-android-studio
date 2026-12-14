package B;

/** HomeBasicLevelExperiment.kt */
public final class a implements K3.g {
    public static final B.a$a d;
    public static final K3.h e;
    public static final K3.h f;
    public final String a;
    public final java.util.Set b;
    public final K3.h c;

    static {
        B.a$a item = new B.a$a((kotlin.jvm.internal.h) null);
        d = item;
        K3.h item2 = new K3.h("a_def");
        e = item2;
        K3.h item3 = new K3.h("b");
        f = item3;
    }

    public a() {
        this.a = "AG-57632-home-screen-protection-level";
        K3.h item = B.a.e;
        K3.h item2 = B.a.f;
        K3.h[] array = new K3.h[] {item, item2};
        java.util.Set set = f7.V.i((Object[]) array);
        this.b = set;
        this.c = item;
    }

    public static final K3.h e() {
        return B.a.f;
    }

    public K3.h a() {
        return this.c;
    }

    public K3.h b(String text) {
        return K3.g$a.a((K3.g) this, text);
    }

    public java.util.Set c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }
}
