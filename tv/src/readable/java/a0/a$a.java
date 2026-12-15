package a0;

import J.b;
import a3.a;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import n6.q;

/** ProtectionSettingsImpExData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"La0/a$a;", "La3/a;", "La0/a;", "<init>", "()V", "c", "()La0/a;", "Lf3/a;", "view", "b", "(Lf3/a;)La0/a;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a$a implements a {
    public a$a() {
    }

    public a$a(h value) {
        this();
    }

    public Object a(f3.a value) {
        return this.b(value);
    }

    public a0.a b(f3.a view) {
        p.f(view, "view");
        List list = view.m(b.PortRanges.getIdentifier(), a0.a$a$a.e);
        List list2;
        if (list != null) {
            list2 = q.j0(list);
        } else {
            list2 = null;
        }

        Boolean value = view.g(b.RemovedHtmlLogEnabled.getIdentifier());
        Boolean value2 = view.g(b.ScriptletsDebuggingEnabled.getIdentifier());
        String text = view.o(b.ExcludedPackagesAndUids.getIdentifier());
        String text2 = view.o(b.ExcludedIPv4Routes.getIdentifier());
        String text3 = view.o(b.ExcludedIPv6Routes.getIdentifier());
        Boolean value3 = view.g(b.IPv6FilteringEnabled.getIdentifier());
        Boolean value4 = view.g(b.ReconfigureAutoProxyOnNetworkChange.getIdentifier());
        Integer integer = view.b(b.ProxyPort.getIdentifier());
        String text4 = view.o(b.RoutingMode.getIdentifier());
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
                if (p.a(routingMode.name(), text4)) {
                    break;
                }

                number2++;
            }
        } else {
            routingMode = null;
        }

        return new a0.a(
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
            view.a(b.VpnRevocationRecoveryDelay.getIdentifier()),
            view.a(b.VpnRevocationRecoveryRescheduleDelay.getIdentifier()),
            view.o(b.QuicBypassPackages.getIdentifier()),
            view.g(b.TcpKeepAliveProbes.getIdentifier()),
            view.b(b.TcpKeepAliveIdleTimeSeconds.getIdentifier()),
            view.b(b.TcpKeepAliveTimeoutSeconds.getIdentifier())
        );
    }

    public final a0.a c() {
        return new a0.a(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
