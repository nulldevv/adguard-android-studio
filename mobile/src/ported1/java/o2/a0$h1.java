package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$h1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$h1(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o2.a0 item = this.e;
        l1.a item2 = o2.a0.q(item);
        boolean flag = item2.h4(it);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
