package J0;

/** PeriodicUpdateJobFactory.kt */
public final class a$g$b extends kotlin.jvm.internal.r implements t7.a {
    public final k1.d e;

    public a$g$b(k1.d item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        k1.d item = this.e;
        boolean flag = ((M3.c) item).a("filters");
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
