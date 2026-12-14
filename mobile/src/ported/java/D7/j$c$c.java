package D7;

/** KCallableImpl.kt */
public final class j$c$c extends kotlin.jvm.internal.r implements t7.a {
    public final J7.b e;
    public final int i;

    public j$c$c(J7.b item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public final J7.S a() {
        J7.b item = this.e;
        java.util.List list = ((J7.a) item).i();
        int value = this.i;
        Object object = list.get(value);
        kotlin.jvm.internal.p.f(object, "get(...)");
        return (J7.S) object;
    }

    public Object invoke() {
        J7.S item = this.a();
        return item;
    }
}
