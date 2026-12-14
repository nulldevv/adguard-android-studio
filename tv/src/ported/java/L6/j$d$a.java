package L6;

/** KCallableImpl.kt */
public final class j$d$a extends kotlin.jvm.internal.r implements B6.a {
    public final L6.j e;

    public j$d$a(L6.j item) {
        super(0);
        this.e = item;
    }

    public final java.lang.reflect.Type a() {
        L6.j item = this.e;
        java.lang.reflect.Type type = L6.j.u(item);
        if (type != null) {
            return type;
        }
        L6.j item2 = this.e;
        M6.e item3 = item2.C();
        return item3.getReturnType();
    }

    public Object invoke() {
        java.lang.reflect.Type type = this.a();
        return type;
    }
}
