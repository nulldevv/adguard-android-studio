package r4;

/** Zippable.kt */
public final class k$c implements r4.k {
    public final String a;
    public final String b;

    public k$c(String data, String pathInZip) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        kotlin.jvm.internal.p.g((Object) pathInZip, "pathInZip");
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
