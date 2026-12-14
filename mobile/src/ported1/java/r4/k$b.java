package r4;

/** Zippable.kt */
public final class k$b implements r4.k {
    public final String a;
    public final String b;

    public k$b(String path, String pathInZip) {
        kotlin.jvm.internal.p.g((Object) path, "path");
        kotlin.jvm.internal.p.g((Object) pathInZip, "pathInZip");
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
