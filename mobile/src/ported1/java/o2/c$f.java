package o2;
import o2.c;
import o2.F0$g;
import o2.F0;
import f7.q;
import e7.n;
import e.l;
import b2.l0;
import a1.a;

/** AdvancedSettingsCatalog.kt */
public final class c$f extends kotlin.jvm.internal.r implements t7.a {
    public final c e;

    public c$f(c item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        int value = l.ph;
        c item = this.e;
        a item2 = c.f(item);
        com.adguard.android.storage.LogLevel logLevel = item2.l1();
        n item3 = l0.a(logLevel);
        Object object = item3.c();
        Number number = (Number) object;
        int value2 = number.intValue();
        F0$g item4 = new F0$g(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        java.util.List list = q.e((Object) item4);
        F0$g item5 = new F0$g(value, list);
        return item5;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
