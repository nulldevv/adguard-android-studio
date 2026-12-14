package U3;

/** Printer.kt */
public final class c$c {
    public final java.util.List a;
    public final java.util.List b;
    public final java.util.Map c;

    public c$c(java.util.List columnNames, java.util.List rowValues, java.util.Map columnWidth) {
        kotlin.jvm.internal.p.g((Object) columnNames, "columnNames");
        kotlin.jvm.internal.p.g((Object) rowValues, "rowValues");
        kotlin.jvm.internal.p.g((Object) columnWidth, "columnWidth");
        this.a = columnNames;
        this.b = rowValues;
        this.c = columnWidth;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final java.util.Map b() {
        return this.c;
    }

    public final java.util.List c() {
        return this.b;
    }
}
