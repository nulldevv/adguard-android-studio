package androidx.work.impl.constraints.trackers;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ConnectivityManager.NetworkCallback;
import androidx.work.Logger;
import kotlin.jvm.internal.p;

/** NetworkStateTracker.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"androidx/work/impl/constraints/trackers/NetworkStateTracker24$networkCallback$1", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", "Lm6/E;", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", "work-runtime_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class NetworkStateTracker24$networkCallback$1 extends NetworkCallback {
    final NetworkStateTracker24 this$0;

    public NetworkStateTracker24$networkCallback$1(NetworkStateTracker24 this$0) {
        this.this$0 = this$0;
    }

    public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        p.f(network, "network");
        p.f(capabilities, "capabilities");
        Logger logger = Logger.get();
        String text = NetworkStateTrackerKt.access$getTAG$p();
        StringBuilder builder = new StringBuilder();
        builder.append("Network capabilities changed: ");
        builder.append(capabilities);
        logger.debug(text, builder.toString());
        NetworkStateTracker24 networkStateTracker24 = this.this$0;
        networkStateTracker24.setState(NetworkStateTrackerKt.getActiveNetworkState(NetworkStateTracker24.access$getConnectivityManager$p(networkStateTracker24)));
    }

    public void onLost(Network network) {
        p.f(network, "network");
        Logger.get().debug(NetworkStateTrackerKt.access$getTAG$p(), "Network connection lost");
        NetworkStateTracker24 networkStateTracker24 = this.this$0;
        networkStateTracker24.setState(NetworkStateTrackerKt.getActiveNetworkState(NetworkStateTracker24.access$getConnectivityManager$p(networkStateTracker24)));
    }
}
