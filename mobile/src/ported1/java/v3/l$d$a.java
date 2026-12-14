package v3;

/** DIScope.kt */
public final class l$d$a extends kotlin.jvm.internal.r implements t7.o {
    public static final v3.l$d$a e;

    static {
        v3.l$d$a item = new v3.l$d$a();
        e = item;
    }

    public l$d$a() {
        super(3);
    }

    public final t7.a a(int value, t7.a item, t7.a item2) {
        kotlin.jvm.internal.p.g((Object) item2, "new");
        if (item != null) {
            return item;
        }
        return item2;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Number number = (Number) object;
        int value = number.intValue();
        t7.a item = (t7.a) object2;
        t7.a item2 = (t7.a) object3;
        t7.a item3 = this.a(value, item, item2);
        return item3;
    }
}
