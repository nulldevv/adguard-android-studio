package y6;

/** ReadWrite.kt */
public final class n implements U7.h {
    public final java.io.BufferedReader a;

    public n(java.io.BufferedReader reader) {
        kotlin.jvm.internal.p.f((Object) reader, "reader");
        this.a = reader;
    }

    public static final java.io.BufferedReader b(y6.n item) {
        return item.a;
    }

    public java.util.Iterator iterator() {
        y6.n$a item = new y6.n$a(this);
        return item;
    }
}
