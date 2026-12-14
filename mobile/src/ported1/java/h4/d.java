package h4;

/** DatabaseTableInfo.kt */
public class d {
    public final String a;
    public final java.util.List b;

    public d(String name, java.util.List columns) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) columns, "columns");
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
