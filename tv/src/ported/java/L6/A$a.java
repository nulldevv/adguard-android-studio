package L6;

/** KPropertyImpl.kt */
public abstract class A$a extends L6.j implements I6.f, I6.k$a {
    public A$a() {
        super();
    }

    public L6.n D() {
        L6.A item = this.K();
        return item.D();
    }

    public M6.e E() {
        return null;
    }

    public boolean I() {
        L6.A item = this.K();
        return item.I();
    }

    public abstract R6.U J();

    public abstract L6.A K();

    public boolean isExternal() {
        R6.U item = this.J();
        return ((R6.D) item).isExternal();
    }

    public boolean isInfix() {
        R6.U item = this.J();
        return ((R6.y) item).isInfix();
    }

    public boolean isInline() {
        R6.U item = this.J();
        return ((R6.y) item).isInline();
    }

    public boolean isOperator() {
        R6.U item = this.J();
        return ((R6.y) item).isOperator();
    }

    public boolean isSuspend() {
        R6.U item = this.J();
        return ((R6.y) item).isSuspend();
    }
}
