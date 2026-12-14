package y2;

/** DIScope.kt */
public final class l$d$a extends kotlin.jvm.internal.r implements B6.o {
    public static final y2.l$d$a e;

    static {
        y2.l$d$a item = new y2.l$d$a();
        e = item;
    }

    public l$d$a() {
        super(3);
    }

    public final B6.a a(int value, B6.a item, B6.a item2) {
        kotlin.jvm.internal.p.f((Object) item2, "new");
        if (item != null) {
            return item;
        }
        return item2;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Number number = (Number) object;
        int value = number.intValue();
        B6.a item = (B6.a) object2;
        B6.a item2 = (B6.a) object3;
        B6.a item3 = this.a(value, item, item2);
        return item3;
    }
}
