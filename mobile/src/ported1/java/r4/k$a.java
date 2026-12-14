package r4;

/** Zippable.kt */
public final class k$a implements r4.k {
    public final String a;
    public final String b;

    public k$a(String directoryPath, String pathInZip) {
        kotlin.jvm.internal.p.g((Object) directoryPath, "directoryPath");
        kotlin.jvm.internal.p.g((Object) pathInZip, "pathInZip");
        this.a = directoryPath;
        this.b = pathInZip;
    }

    public String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
