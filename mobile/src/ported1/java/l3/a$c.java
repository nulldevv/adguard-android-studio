package l3;

/** KitDIRuntime.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l3.a$c e;

    static {
        l3.a$c item = new l3.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final t7.a a(Object value) {
        kotlin.jvm.internal.p.g(value, "value");
        C5.c item = new C5.c(value);
        l3.a$c$a item2 = new l3.a$c$a(item);
        return item2;
    }

    public Object invoke(Object object) {
        t7.a item = this.a(object);
        return item;
    }
}
