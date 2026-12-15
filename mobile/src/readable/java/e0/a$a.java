package e0;

import L.c;
import X3.a;
import com.adguard.android.storage.RoutingMode;
import f7.q;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ProtectionSettingsImpExData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"Le0/a$a;", "LX3/a;", "Le0/a;", "<init>", "()V", "c", "()Le0/a;", "Lc4/a;", "view", "b", "(Lc4/a;)Le0/a;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a$a implements a {
    public a$a() {
    }

    public a$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public e0.a b(c4.a view) {
        p.g(view, "view");
        List list = view.m(c.PortRanges.getIdentifier(), e0.a$a$a.e);
        List list2;
        if (list != null) {
            list2 = q.i0(list);
        } else {
            list2 = null;
        }

        Boolean value = view.g(c.RemovedHtmlLogEnabled.getIdentifier());
        Boolean value2 = view.g(c.ScriptletsDebuggingEnabled.getIdentifier());
        String text = view.p(c.ExcludedPackagesAndUids.getIdentifier());
        String text2 = view.p(c.ExcludedIPv4Routes.getIdentifier());
        String text3 = view.p(c.ExcludedIPv6Routes.getIdentifier());
        Boolean value3 = view.g(c.IPv6FilteringEnabled.getIdentifier());
        Boolean value4 = view.g(c.ReconfigureAutoProxyOnNetworkChange.getIdentifier());
        Integer integer = view.b(c.ProxyPort.getIdentifier());
        String text4 = view.p(c.RoutingMode.getIdentifier());
        RoutingMode routingMode;
        if (text4 != null) {
            RoutingMode[] values = RoutingMode.values();
            int number = values.length;
            int number2 = 0;

            while (true) {
                if (number2 >= number) {
                    routingMode = null;
                    break;
                }

                routingMode = values[number2];
                if (p.b(routingMode.name(), text4)) {
                    break;
                }

                number2++;
            }
        } else {
            routingMode = null;
        }

        return new e0.a(
            list2,
            value,
            value2,
            text,
            text2,
            text3,
            value3,
            value4,
            integer,
            routingMode,
            view.a(c.VpnRevocationRecoveryDelay.getIdentifier()),
            view.a(c.VpnRevocationRecoveryRescheduleDelay.getIdentifier()),
            view.p(c.QuicBypassPackages.getIdentifier()),
            view.g(c.TcpKeepAliveProbes.getIdentifier()),
            view.b(c.TcpKeepAliveIdleTimeSeconds.getIdentifier()),
            view.b(c.TcpKeepAliveTimeoutSeconds.getIdentifier())
        );
    }

    public final e0.a c() {
        return new e0.a(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
