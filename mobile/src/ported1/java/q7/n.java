package q7;

/** ReadWrite.kt */
public final class n implements M8.h {
    public final java.io.BufferedReader a;

    public n(java.io.BufferedReader reader) {
        kotlin.jvm.internal.p.g((Object) reader, "reader");
        this.a = reader;
    }

    public static final java.io.BufferedReader c(q7.n item) {
        return item.a;
    }

    public java.util.Iterator iterator() {
        q7.n$a item = new q7.n$a(this);
        return item;
    }
}
