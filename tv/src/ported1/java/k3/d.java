package k3;

/** DatabaseTableInfo.kt */
public class d {
    public final String a;
    public final java.util.List b;

    public d(String name, java.util.List columns) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) columns, "columns");
        this.a = name;
        this.b = columns;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
