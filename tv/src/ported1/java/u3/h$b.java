package u3;

/** Zippable.kt */
public final class h$b implements u3.h {
    public final String a;
    public final String b;

    public h$b(String path, String pathInZip) {
        kotlin.jvm.internal.p.f((Object) path, "path");
        kotlin.jvm.internal.p.f((Object) pathInZip, "pathInZip");
        this.a = path;
        this.b = pathInZip;
    }

    public String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
