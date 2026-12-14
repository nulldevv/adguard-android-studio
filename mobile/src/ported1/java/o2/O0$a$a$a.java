package o2;
import o2.O0$a$a$a$a;
import i5.d;
import e7.E;
import e.l;
import C4.k;
import C4.a;

/** UpdatesSettingsCatalog.kt */
public final class O0$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.AutoUpdatePeriod e;
    public final a1.a i;

    public O0$a$a$a(com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod, a1.a item) {
        super(1);
        this.e = autoUpdatePeriod;
        this.i = item;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.E4;
        item2.h(value);
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = this.e;
        a1.a item3 = this.i;
        O0$a$a$a$a item4 = new O0$a$a$a$a(autoUpdatePeriod, item3);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
