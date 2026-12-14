package k8;

/** GeneratedMessageLite.java */
public abstract class i$b extends k8.a$a {
    public k8.d e;

    public i$b() {
        super();
        k8.d item = k8.d.e;
        this.e = item;
    }

    public Object clone() {
        k8.i$b item = this.j();
        return item;
    }

    public k8.a$a g() {
        k8.i$b item = this.j();
        return item;
    }

    public k8.i$b j() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        throw unsupportedOperationException;
    }

    public final k8.d k() {
        return this.e;
    }

    public abstract k8.i$b l(k8.i item);

    public final k8.i$b m(k8.d item) {
        this.e = item;
        return this;
    }
}
