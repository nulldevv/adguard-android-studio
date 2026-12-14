package o2;
import y.c;
import t7.a;
import o2.a0;
import o2.F0;

/** LowLevelSettingsCatalog.kt */
public final class a0$y extends kotlin.jvm.internal.r implements a {
    public final a0 e;

    public a0$y(a0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        a0 item = this.e;
        c item2 = a0.i(item);
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = item2.m3();
        return a0.v(item, blockingMode);
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
