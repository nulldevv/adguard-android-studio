package s7;

/** GeneratedMessageLite.java */
public abstract class i$b extends s7.a$a {
    public s7.d e;

    public i$b() {
        super();
        s7.d item = s7.d.e;
        this.e = item;
    }

    public Object clone() {
        s7.i$b item = this.j();
        return item;
    }

    public s7.a$a g() {
        s7.i$b item = this.j();
        return item;
    }

    public s7.i$b j() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        throw unsupportedOperationException;
    }

    public final s7.d k() {
        return this.e;
    }

    public abstract s7.i$b l(s7.i item);

    public final s7.i$b m(s7.d item) {
        this.e = item;
        return this;
    }
}
