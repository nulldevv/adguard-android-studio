package R6;

/** CompositeException.java */
public final class a$c extends R6.a$b {
    public final java.io.PrintStream a;

    public a$c(java.io.PrintStream printStream) {
        super();
        this.a = printStream;
    }

    public R6.a$b a(Object object) {
        R6.a$c item = this.b(object);
        return item;
    }

    public R6.a$c b(Object object) {
        java.io.PrintStream printStream = this.a;
        printStream.print(object);
        return this;
    }
}
