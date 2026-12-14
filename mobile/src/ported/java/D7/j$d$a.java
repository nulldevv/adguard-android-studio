package D7;

/** KCallableImpl.kt */
public final class j$d$a extends kotlin.jvm.internal.r implements t7.a {
    public final D7.j e;

    public j$d$a(D7.j item) {
        super(0);
        this.e = item;
    }

    public final java.lang.reflect.Type a() {
        D7.j item = this.e;
        java.lang.reflect.Type type = D7.j.u(item);
        if (type != null) {
            return type;
        }
        D7.j item2 = this.e;
        E7.e item3 = item2.C();
        return item3.getReturnType();
    }

    public Object invoke() {
        java.lang.reflect.Type type = this.a();
        return type;
    }
}
