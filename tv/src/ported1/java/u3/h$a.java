package u3;

/** Zippable.kt */
public final class h$a implements u3.h {
    public final String a;
    public final String b;

    public h$a(String directoryPath, String pathInZip) {
        kotlin.jvm.internal.p.f((Object) directoryPath, "directoryPath");
        kotlin.jvm.internal.p.f((Object) pathInZip, "pathInZip");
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
