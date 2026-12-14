package D7;

/** KPropertyImpl.kt */
public abstract class A$a extends D7.j implements A7.f, A7.k$a {
    public A$a() {
        super();
    }

    public D7.n D() {
        D7.A item = this.K();
        return item.D();
    }

    public E7.e E() {
        return null;
    }

    public boolean I() {
        D7.A item = this.K();
        return item.I();
    }

    public abstract J7.U J();

    public abstract D7.A K();

    public boolean isExternal() {
        J7.U item = this.J();
        return ((J7.D) item).isExternal();
    }

    public boolean isInfix() {
        J7.U item = this.J();
        return ((J7.y) item).isInfix();
    }

    public boolean isInline() {
        J7.U item = this.J();
        return ((J7.y) item).isInline();
    }

    public boolean isOperator() {
        J7.U item = this.J();
        return ((J7.y) item).isOperator();
    }

    public boolean isSuspend() {
        J7.U item = this.J();
        return ((J7.y) item).isSuspend();
    }
}
