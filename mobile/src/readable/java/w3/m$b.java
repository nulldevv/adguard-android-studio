package w3;

import android.net.LinkProperties;
import android.net.Network;
import android.net.ConnectivityManager.NetworkCallback;
import kotlin.jvm.internal.p;

/** PrivateDnsWatcherImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"},
    d2 = {"Lw3/m$b;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "(Lw3/m;)V", "Landroid/net/Network;", "network", "Landroid/net/LinkProperties;", "linkProperties", "Le7/E;", "onLinkPropertiesChanged", "(Landroid/net/Network;Landroid/net/LinkProperties;)V", "onLost", "(Landroid/net/Network;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class m$b extends NetworkCallback {
    public final m a;

    public m$b(m value) {
        this.a = value;
    }

    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        p.g(network, "network");
        p.g(linkProperties, "linkProperties");
        super.onLinkPropertiesChanged(network, linkProperties);
        m value = this.a;
        j value2 = m.b(value, network, m.d(value, linkProperties));
        if (value2 != null) {
            m.c(this.a, value2);
        }
    }

    public void onLost(Network network) {
        p.g(network, "network");
        super.onLost(network);
        j value = m.b(this.a, network, null);
        if (value != null) {
            m.c(this.a, value);
        }
    }
}
