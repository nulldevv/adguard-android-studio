package K2;

/** BrowserHomeConfiguration.kt */
public final class a$b extends K2.a implements K2.e {
    public final boolean a;
    public final java.util.List b;
    public final java.util.List c;
    public final String d;
    public final boolean e;

    public a$b(boolean flag, java.util.List searchQueryList, java.util.List popularWebsite, String searchEngineName, boolean flag2) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) searchQueryList, "searchQueryList");
        kotlin.jvm.internal.p.g((Object) popularWebsite, "popularWebsite");
        kotlin.jvm.internal.p.g((Object) searchEngineName, "searchEngineName");
        this.a = flag;
        this.b = searchQueryList;
        this.c = popularWebsite;
        this.d = searchEngineName;
        this.e = flag2;
    }

    public java.util.List a() {
        return this.b;
    }

    public java.util.List b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.a;
    }
}
