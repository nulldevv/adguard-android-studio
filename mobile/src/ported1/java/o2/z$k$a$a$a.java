package o2;

/** GeneralSettingsCatalog.kt */
public final class z$k$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z e;

    public z$k$a$a$a(o2.z item) {
        super(1);
        this.e = item;
    }

    public final void a(com.adguard.android.storage.Theme picked) {
        kotlin.jvm.internal.p.g((Object) picked, "picked");
        o2.o item = o2.o.a;
        m3.L item2 = item.b();
        o2.z item3 = this.e;
        o2.z$k$a$a$a$a item4 = new o2.z$k$a$a$a$a(item3, picked);
        ((m3.P) item2).d((t7.a) item4);
    }

    public Object invoke(Object object) {
        com.adguard.android.storage.Theme theme = (com.adguard.android.storage.Theme) object;
        this.a(theme);
        e7.E item = e7.E.a;
        return item;
    }
}
