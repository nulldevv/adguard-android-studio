package L6;

/** KCallableImpl.kt */
public final class j$c$c extends kotlin.jvm.internal.r implements B6.a {
    public final R6.b e;
    public final int i;

    public j$c$c(R6.b item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public final R6.S a() {
        R6.b item = this.e;
        java.util.List list = ((R6.a) item).i();
        int value = this.i;
        Object object = list.get(value);
        kotlin.jvm.internal.p.e(object, "get(...)");
        return (R6.S) object;
    }

    public Object invoke() {
        R6.S item = this.a();
        return item;
    }
}
