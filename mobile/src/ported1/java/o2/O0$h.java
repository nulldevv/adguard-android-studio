package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.O0 e;

    public O0$h(o2.O0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        o2.O0 item = this.e;
        a1.a item2 = o2.O0.c(item);
        item2.Ja(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
