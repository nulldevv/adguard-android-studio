package E7;

/** ValueClassAwareCaller.kt */
public final class j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E7.j$c e;

    static {
        E7.j$c item = new E7.j$c();
        e = item;
    }

    public j$c() {
        super(1);
    }

    public final Boolean a(J7.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$makeKotlinParameterTypes");
        boolean flag = m8.h.g((J7.m) item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.e item = (J7.e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
