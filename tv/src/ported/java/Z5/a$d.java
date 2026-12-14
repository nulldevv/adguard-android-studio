package Z5;

/** CompositeException.java */
public final class a$d extends Z5.a$b {
    public final java.io.PrintWriter a;

    public a$d(java.io.PrintWriter printWriter) {
        super();
        this.a = printWriter;
    }

    public Z5.a$b a(Object object) {
        Z5.a$d item = this.b(object);
        return item;
    }

    public Z5.a$d b(Object object) {
        java.io.PrintWriter printWriter = this.a;
        printWriter.print(object);
        return this;
    }
}
