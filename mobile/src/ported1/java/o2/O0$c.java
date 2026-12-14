package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.O0 e;

    public O0$c(o2.O0 item) {
        super(2);
        this.e = item;
    }

    public final o2.N0 a(boolean flag, o2.z0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        o2.O0 item2 = this.e;
        o2.O0$c$a item3 = new o2.O0$c$a(item2, flag);
        return o2.c0.d((t7.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        o2.z0 item2 = (o2.z0) object2;
        o2.N0 item3 = this.a(flag, item2);
        return item3;
    }
}
