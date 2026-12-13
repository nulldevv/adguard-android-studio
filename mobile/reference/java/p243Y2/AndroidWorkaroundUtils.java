package p243Y2;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import ch.qos.logback.core.CoreConstants;
import com.adguard.corelibs.network.CoreNetworkUtils;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Y2.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidWorkaroundUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LY2/b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Landroid/content/Context;)Z", "LC3/n;", "b", "LC3/n;", "LOG", "", "", "c", "Ljava/util/List;", "maximaNetworks", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidWorkaroundUtils {

    /* JADX INFO: renamed from: a */
    public static final AndroidWorkaroundUtils f12365a = new AndroidWorkaroundUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(AndroidWorkaroundUtils.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final List<String> maximaNetworks = Collections4.m28627p("MosMetro_Free", "MosGorTrans_Free", "MT_FREE", "MT_FREE_", "CPPK_Free", "Air_WiFi_Free");

    /* JADX INFO: renamed from: a */
    public final boolean m13789a(Context context) {
        WifiInfo connectionInfo;
        Intrinsics3.m34267g(context, "context");
        LOG.info("Request 'find Maxima Telecom networks' received");
        NetworkInfo currentConnection = CoreNetworkUtils.getCurrentConnection(context);
        if (currentConnection != null && currentConnection.isConnectedOrConnecting()) {
            String extraInfo = currentConnection.getExtraInfo();
            String strM9047d1 = extraInfo != null ? Strings2.m9047d1(extraInfo, '\"') : null;
            List<String> list = maximaNetworks;
            if (_Collections.m28197b0(list, strM9047d1)) {
                return true;
            }
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
                return false;
            }
            String ssid = connectionInfo.getSSID();
            if (_Collections.m28197b0(list, ssid != null ? Strings2.m9047d1(ssid, '\"') : null)) {
                return true;
            }
        }
        return false;
    }
}
