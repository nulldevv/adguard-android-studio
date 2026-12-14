package Z5;

/** CompositeException.java */
public final class a$c extends Z5.a$b {
    public final java.io.PrintStream a;

    public a$c(java.io.PrintStream printStream) {
        super();
        this.a = printStream;
    }

    public Z5.a$b a(Object object) {
        Z5.a$c item = this.b(object);
        return item;
    }

    public Z5.a$c b(Object object) {
        java.io.PrintStream printStream = this.a;
        printStream.print(object);
        return this;
    }
}
