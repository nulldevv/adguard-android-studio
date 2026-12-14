package o2;

/** AdvancedSettingsCatalog.kt */
public final class c$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.c e;

    public c$e(o2.c item) {
        super(2);
        this.e = item;
    }

    public final o2.N0 a(boolean flag, o2.z0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        o2.c item2 = this.e;
        o2.c$e$a item3 = new o2.c$e$a(flag, item2);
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
