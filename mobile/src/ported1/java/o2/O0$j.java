package o2;
import o2.P0;
import o2.O0;
import o2.F0$g;
import o2.F0;
import f7.q;
import e.l;
import a1.a;

/** UpdatesSettingsCatalog.kt */
public final class O0$j extends kotlin.jvm.internal.r implements t7.a {
    public final O0 e;

    public O0$j(O0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        int value = l.X4;
        O0 item = this.e;
        a item2 = O0.c(item);
        com.adguard.android.storage.UpdateChannel updateChannel = item2.k2();
        int value2 = P0.c(updateChannel);
        F0$g item3 = new F0$g(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        java.util.List list = q.e((Object) item3);
        F0$g item4 = new F0$g(value, list);
        return item4;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
