package o2;

/** LowLevelSettingActions.kt */
public final class O$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.O$j e;

    static {
        o2.O$j item = new o2.O$j();
        e = item;
    }

    public O$j() {
        super(1);
    }

    public final Integer a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return N8.o.m(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Integer integer = this.a(text);
        return integer;
    }
}
