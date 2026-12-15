package lowered.d2;

/** AndroidWorkaroundUtils.kt (d2.b) */
public final class AndroidWorkaroundUtils {
    /** Ld2/b; */
    public static Object a;
    /** LF2/n; */
    public static Object LOG;
    /** Ljava/util/List; */
    public static Object maximaNetworks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = api.d2.AndroidWorkaroundUtils.$allocate();
        ((api.d2.AndroidWorkaroundUtils) o0).$init();
        api.d2.AndroidWorkaroundUtils.a = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.d2.AndroidWorkaroundUtils.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.d2.AndroidWorkaroundUtils.LOG = o0;
        o5 = "CPPK_Free";
        o6 = "Air_WiFi_Free";
        o1 = "MosMetro_Free";
        o2 = "MosGorTrans_Free";
        o3 = "MT_FREE";
        o4 = "MT_FREE_";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
        o0 = api.n6.q.p(o0);
        api.d2.AndroidWorkaroundUtils.maximaNetworks = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)Z */
    public static int a(Object self, Object context) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o1);
                    o1 = api.d2.AndroidWorkaroundUtils.LOG;
                    o2 = "Request \'find Maxima Telecom networks\' received";
                    ((api.F2.Logger) o1).info(o2);
                    o1 = api.com.adguard.corelibs.network.CoreNetworkUtils.getCurrentConnection(context);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 19; continue; }
                case 1:
                    i3 = ((api.android.net.NetworkInfo) o1).isConnectedOrConnecting();
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    o1 = ((api.android.net.NetworkInfo) o1).getExtraInfo();
                    i3 = 34;
                    i4 = 0;
                    o4 = null;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o5 = new char[i0];
                    ((char[]) o5)[i2] = (char) i3;
                    o1 = api.V7.o.d1(o1, o5);
                    block = 6; continue;
                case 5:
                    o1 = o4;
                case 6:
                    o5 = api.d2.AndroidWorkaroundUtils.maximaNetworks;
                    i1 = api.n6.q.b0(o5, o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    context = ((api.android.content.Context) context).getApplicationContext();
                    o1 = "wifi";
                    context = ((api.android.content.Context) context).getSystemService(o1);
                    i1 = (context instanceof api.android.net.wifi.WifiManager ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    context = bridge.Runtime.cast(context, api.android.net.wifi.WifiManager.class);
                    block = 11; continue;
                case 10:
                    context = o4;
                case 11:
                    if (context != null) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    context = ((api.android.net.wifi.WifiManager) context).getConnectionInfo();
                    if (context != null) { block = 15; continue; }
                case 14:
                    return i2;
                case 15:
                    context = ((api.android.net.wifi.WifiInfo) context).getSSID();
                    if (context == null) { block = 17; continue; }
                case 16:
                    o1 = new char[i0];
                    ((char[]) o1)[i2] = (char) i3;
                    o4 = api.V7.o.d1(context, o1);
                case 17:
                    iA1 = api.n6.q.b0(o5, o4);
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    return i0;
                case 19:
                    return i2;
            }
        }
    }
}
