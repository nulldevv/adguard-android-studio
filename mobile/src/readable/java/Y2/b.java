package Y2;

import C3.n;
import C3.q;
import N8.o;
import android.content.Context;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.adguard.corelibs.network.CoreNetworkUtils;
import java.util.List;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.p;

/** AndroidWorkaroundUtils.kt */
@kotlin.Metadata(
    d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"},
    d2 = {"LY2/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)Z", "LC3/n;", "b", "LC3/n;", "LOG", "", "", "c", "Ljava/util/List;", "maximaNetworks", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b {
    public static final b a = new b();
    public static final n b = q.a.b(H.b(b.class));
    public static final List c = f7.q.p(new String[]{"MosMetro_Free", "MosGorTrans_Free", "MT_FREE", "MT_FREE_", "CPPK_Free", "Air_WiFi_Free"});

    public final boolean a(Context context) {
        p.g(context, "context");
        b.info("Request 'find Maxima Telecom networks' received");
        NetworkInfo currentConnection = CoreNetworkUtils.getCurrentConnection(context);
        if (currentConnection != null && currentConnection.isConnectedOrConnecting()) {
            String extraInfo = currentConnection.getExtraInfo();
            Object value = null;
            String text;
            if (extraInfo != null) {
                text = o.d1(extraInfo, new char[]{'"'});
            } else {
                text = null;
            }

            List list = c;
            if (f7.q.b0(list, text)) {
                return true;
            }

            WifiManager wifiManager = (WifiManager)context.getApplicationContext().getSystemService("wifi");
            if (wifiManager instanceof WifiManager) {
                wifiManager = wifiManager;
            } else {
                wifiManager = null;
            }

            if (wifiManager == null) {
                return false;
            }

            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo == null) {
                return false;
            }

            String sSID = connectionInfo.getSSID();
            String text2 = (String)value;
            if (sSID != null) {
                text2 = o.d1(sSID, new char[]{'"'});
            }

            if (f7.q.b0(list, text2)) {
                return true;
            }
        }

        return false;
    }
}
