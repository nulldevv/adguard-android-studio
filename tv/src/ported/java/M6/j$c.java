package M6;

/** ValueClassAwareCaller.kt */
public final class j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final M6.j$c e;

    static {
        M6.j$c item = new M6.j$c();
        e = item;
    }

    public j$c() {
        super(1);
    }

    public final Boolean a(R6.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$makeKotlinParameterTypes");
        boolean flag = u7.h.g((R6.m) item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        R6.e item = (R6.e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
