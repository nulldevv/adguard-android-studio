package R6;

/** CompositeException.java */
public final class a$d extends R6.a$b {
    public final java.io.PrintWriter a;

    public a$d(java.io.PrintWriter printWriter) {
        super();
        this.a = printWriter;
    }

    public R6.a$b a(Object object) {
        R6.a$d item = this.b(object);
        return item;
    }

    public R6.a$d b(Object object) {
        java.io.PrintWriter printWriter = this.a;
        printWriter.print(object);
        return this;
    }
}
