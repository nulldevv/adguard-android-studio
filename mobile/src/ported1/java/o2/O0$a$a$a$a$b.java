package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$a$a$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final a1.a e;

    public O0$a$a$a$a$b(a1.a item) {
        super(2);
        this.e = item;
    }

    public final void a(com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) autoUpdatePeriod, "autoUpdatePeriod");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        o2.o item = o2.o.a;
        m3.L item2 = item.b();
        a1.a item3 = this.e;
        o2.O0$a$a$a$a$b$a item4 = new o2.O0$a$a$a$a$b$a(item3, autoUpdatePeriod);
        ((m3.P) item2).d((t7.a) item4);
        ((y4.d) dialog).dismiss();
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = (com.adguard.android.storage.AutoUpdatePeriod) object;
        y4.b item = (y4.b) object2;
        this.a(autoUpdatePeriod, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
