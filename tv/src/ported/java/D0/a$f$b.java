package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$f$b extends kotlin.jvm.internal.r implements B6.a {
    public final e1.d e;

    public a$f$b(e1.d item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        e1.d item = this.e;
        boolean flag = ((P2.c) item).a("userscripts");
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
