package u3;

/** Zippable.kt */
public final class h$c implements u3.h {
    public final String a;
    public final String b;

    public h$c(String data, String pathInZip) {
        kotlin.jvm.internal.p.f((Object) data, "data");
        kotlin.jvm.internal.p.f((Object) pathInZip, "pathInZip");
        this.a = data;
        this.b = pathInZip;
    }

    public String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
