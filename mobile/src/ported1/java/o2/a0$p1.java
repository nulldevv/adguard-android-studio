package o2;
import y.c;
import t7.a;
import o2.a0;
import o2.F0;

/** LowLevelSettingsCatalog.kt */
public final class a0$p1 extends kotlin.jvm.internal.r implements a {
    public final a0 e;

    public a0$p1(a0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        a0 item = this.e;
        c item2 = a0.i(item);
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = item2.A0();
        a0 item3 = this.e;
        c item4 = a0.i(item3);
        java.util.List list = item4.L();
        return a0.s(item, dnsBootstrapUpstreamsType, list);
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
