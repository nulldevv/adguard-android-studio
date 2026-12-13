package p075I2;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.CollectionExtensions;
import p003A2.EnumExtensions;
import p016B6.InterfaceC0107a;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.e, reason: use source file name */
/* JADX INFO: compiled from: ConnectivityManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003%')B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R$\u0010<\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R*\u0010G\u001a\u00020A2\u0006\u0010B\u001a\u00020A8\u0016@RX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010C\u001a\u0004\b%\u0010D\"\u0004\bE\u0010F¨\u0006H"}, m19802d2 = {"LI2/e;", "LI2/h;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "LI2/i;", "internetChecker", "Lp2/O;", "scheduler", "Lp2/K;", "serialForConnectivityState", "<init>", "(Landroid/content/Context;Lp2/e;LI2/i;Lp2/O;Lp2/K;)V", "Lp2/M;", "threading", "(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;)V", "", "k", "()Ljava/lang/String;", "LI2/e$c;", "j", "()LI2/e$c;", "Lm6/E;", "n", "()V", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "", "l", "(Landroid/net/NetworkCapabilities;)Z", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "activeTypes", "currentNetworkType", "m", "(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "a", "Landroid/content/Context;", "b", "Lp2/e;", "c", "LI2/i;", DateTokenConverter.CONVERTER_KEY, "Lp2/O;", "e", "Lp2/K;", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "androidManager", "Landroid/net/wifi/WifiManager;", "g", "Landroid/net/wifi/WifiManager;", "wifiManager", "Ljava/util/ArrayList;", "LI2/k;", "Lkotlin/collections/ArrayList;", "h", "Ljava/util/ArrayList;", "networkConnectivityCheckers", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "connectivitySync", "LI2/f;", "value", "LI2/f;", "()LI2/f;", "o", "(LI2/f;)V", "connectivityState", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConnectivityManager implements ConnectivityStateProvider {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f2011l = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ConnectivityManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InternetChecker internetChecker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final WorkExecutor scheduler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor serialForConnectivityState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final android.net.ConnectivityManager androidManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final WifiManager wifiManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayList<NetworkConnectivityChecker> networkConnectivityCheckers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object connectivitySync;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile ConnectivityState3 connectivityState;

    /* JADX INFO: renamed from: I2.e$b */
    /* JADX INFO: compiled from: ConnectivityManager.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LI2/e$b;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "(LI2/e;)V", "Landroid/net/Network;", "network", "Lm6/E;", "onLost", "(Landroid/net/Network;)V", "onAvailable", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class b extends android.net.ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: I2.e$b$a */
        /* JADX INFO: compiled from: ConnectivityManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConnectivityManager f2023e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConnectivityManager connectivityManager) {
                super(0);
                this.f2023e = connectivityManager;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f2023e.m2379n();
            }
        }

        /* JADX INFO: renamed from: I2.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConnectivityManager.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LI2/k;", "it", "", "a", "(LI2/k;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7682b extends Lambda implements Function1<NetworkConnectivityChecker, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Network f2024e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7682b(Network network) {
                super(1);
                this.f2024e = network;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(NetworkConnectivityChecker it) {
                Intrinsics.m19859f(it, "it");
                boolean zM19854a = Intrinsics.m19854a(it.getNetwork(), this.f2024e);
                if (zM19854a) {
                    it.m2396i();
                }
                return Boolean.valueOf(zM19854a);
            }
        }

        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.m19859f(network, "network");
            super.onAvailable(network);
            ConnectivityManager.f2011l.debug("Network available: " + network);
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                NetworkConnectivityChecker networkConnectivityChecker = new NetworkConnectivityChecker(network, InternetState.Connecting, NetworkType.None, false, connectivityManager.internetChecker, connectivityManager.scheduler, 0, 0L, new a(connectivityManager), 192, null);
                networkConnectivityChecker.m2404q(10L);
                connectivityManager.networkConnectivityCheckers.add(networkConnectivityChecker);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.m19859f(network, "network");
            Intrinsics.m19859f(networkCapabilities, "networkCapabilities");
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                try {
                    ArrayList arrayList2 = connectivityManager.networkConnectivityCheckers;
                    ArrayList<NetworkConnectivityChecker> arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (Intrinsics.m19854a(((NetworkConnectivityChecker) obj).getNetwork(), network)) {
                            arrayList3.add(obj);
                        }
                    }
                    for (NetworkConnectivityChecker networkConnectivityChecker : arrayList3) {
                        networkConnectivityChecker.m2403p(connectivityManager.m2377l(networkCapabilities));
                        if (networkConnectivityChecker.getNetworkType() == NetworkType.None) {
                            networkConnectivityChecker.m2402o(networkCapabilities.hasTransport(0) ? NetworkType.Cellular : NetworkType.WiFi);
                        }
                        if (networkCapabilities.hasCapability(17)) {
                            networkConnectivityChecker.m2396i();
                            networkConnectivityChecker.m2401n(InternetState.Unavailable);
                        } else if (networkConnectivityChecker.m2397j() == InternetState.Unavailable) {
                            networkConnectivityChecker.m2404q(10L);
                        }
                        connectivityManager.m2379n();
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.m19859f(network, "network");
            super.onLost(network);
            ConnectivityManager.f2011l.debug("Network lost: " + network);
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                if (MutableCollections.m22347I(connectivityManager.networkConnectivityCheckers, new C7682b(network))) {
                    connectivityManager.m2379n();
                }
            }
        }
    }

    /* JADX INFO: renamed from: I2.e$c, reason: from toString */
    /* JADX INFO: compiled from: ConnectivityManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LI2/e$c;", "", "LI2/f;", "connectivityState", "<init>", "(LI2/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI2/f;", "()LI2/f;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForNetworkEnvironment {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ConnectivityState3 connectivityState;

        public ParamsForNetworkEnvironment(ConnectivityState3 connectivityState) {
            Intrinsics.m19859f(connectivityState, "connectivityState");
            this.connectivityState = connectivityState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ConnectivityState3 getConnectivityState() {
            return this.connectivityState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForNetworkEnvironment) && Intrinsics.m19854a(this.connectivityState, ((ParamsForNetworkEnvironment) other).connectivityState);
        }

        public int hashCode() {
            return this.connectivityState.hashCode();
        }

        public String toString() {
            return "ParamsForNetworkEnvironment(connectivityState=" + this.connectivityState + ")";
        }
    }

    /* JADX INFO: renamed from: I2.e$d */
    /* JADX INFO: compiled from: ConnectivityManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: I2.e$d$a */
        /* JADX INFO: compiled from: ConnectivityManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2027a;

            static {
                int[] iArr = new int[NetworkType.values().length];
                try {
                    iArr[NetworkType.None.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NetworkType.Cellular.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NetworkType.Any.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[NetworkType.WiFi.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f2027a = iArr;
            }
        }

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj;
            Object next;
            InternetState internetStateM2397j;
            NetworkType networkTypeM2378m;
            ConnectivityState3 connectivityState4;
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                try {
                    ConnectivityManager.f2011l.debug("Let's configure the new Connectivity state, the current networks size: " + connectivityManager.networkConnectivityCheckers.size());
                    Iterator it = connectivityManager.networkConnectivityCheckers.iterator();
                    do {
                        obj = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((NetworkConnectivityChecker) next).m2397j() != InternetState.Available);
                    NetworkConnectivityChecker networkConnectivityChecker = (NetworkConnectivityChecker) next;
                    if (networkConnectivityChecker == null || (internetStateM2397j = networkConnectivityChecker.m2397j()) == null) {
                        for (Object obj2 : connectivityManager.networkConnectivityCheckers) {
                            if (((NetworkConnectivityChecker) obj2).m2397j() == InternetState.Connecting) {
                                obj = obj2;
                                break;
                            }
                        }
                        NetworkConnectivityChecker networkConnectivityChecker2 = (NetworkConnectivityChecker) obj;
                        internetStateM2397j = networkConnectivityChecker2 != null ? networkConnectivityChecker2.m2397j() : InternetState.Unavailable;
                    }
                    Ref ref = new Ref();
                    ArrayList arrayList2 = connectivityManager.networkConnectivityCheckers;
                    ArrayList<NetworkConnectivityChecker> arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        NetworkConnectivityChecker networkConnectivityChecker3 = (NetworkConnectivityChecker) obj3;
                        if (EnumExtensions.m91a(networkConnectivityChecker3.m2397j(), InternetState.Available, InternetState.Connecting) && networkConnectivityChecker3.m2397j() == internetStateM2397j) {
                            arrayList3.add(obj3);
                        }
                    }
                    Logger2 logger2 = ConnectivityManager.f2011l;
                    ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(arrayList3, 10));
                    for (NetworkConnectivityChecker networkConnectivityChecker4 : arrayList3) {
                        arrayList4.add(networkConnectivityChecker4.getNetworkType() + ": " + networkConnectivityChecker4.m2397j());
                    }
                    logger2.debug("Using the following checkers for state aggregation: " + _Collections.m21932v0(arrayList4, ",", "[", "]", 0, null, null, 56, null));
                    ArrayList arrayList5 = new ArrayList(Iterables2.m22336x(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(Boolean.valueOf(((NetworkConnectivityChecker) it2.next()).getRoaming()));
                    }
                    ref.f16743e = arrayList5.contains(Boolean.TRUE);
                    ArrayList arrayList6 = new ArrayList(Iterables2.m22336x(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList6.add(((NetworkConnectivityChecker) it3.next()).getNetworkType());
                    }
                    if (arrayList6.isEmpty()) {
                        networkTypeM2378m = connectivityManager.networkConnectivityCheckers.isEmpty() ? NetworkType.None : ((NetworkConnectivityChecker) _Collections.m21934x0(connectivityManager.networkConnectivityCheckers)).getNetworkType();
                    } else if (_Collections.m21910d1(arrayList6).size() == 1) {
                        networkTypeM2378m = (NetworkType) arrayList6.get(0);
                    } else {
                        networkTypeM2378m = connectivityManager.m2378m(arrayList6, connectivityManager.getConnectivityState().getNetworkType());
                        ConnectivityManager.f2011l.debug("Multiple network types detected: " + arrayList6 + ", keeping current: " + networkTypeM2378m);
                    }
                    int i9 = a.f2027a[networkTypeM2378m.ordinal()];
                    if (i9 == 1) {
                        connectivityState4 = new ConnectivityState4();
                    } else if (i9 == 2) {
                        connectivityState4 = new ConnectivityState2(internetStateM2397j, ref.f16743e);
                    } else if (i9 == 3) {
                        connectivityState4 = new ConnectivityState(internetStateM2397j, connectivityManager.m2376k(), ref.f16743e);
                    } else {
                        if (i9 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        connectivityState4 = new ConnectivityState5(internetStateM2397j, connectivityManager.m2376k());
                    }
                    connectivityManager.m2380o(connectivityState4);
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConnectivityManager(Context context, Bus bus, InternetChecker internetChecker, WorkExecutor workExecutor, SerialWorkExecutor serialWorkExecutor) {
        this.context = context;
        this.bus = bus;
        this.internetChecker = internetChecker;
        this.scheduler = workExecutor;
        this.serialForConnectivityState = serialWorkExecutor;
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) ContextCompat.getSystemService(context, android.net.ConnectivityManager.class);
        this.androidManager = connectivityManager;
        this.wifiManager = (WifiManager) ContextCompat.getSystemService(context, WifiManager.class);
        this.networkConnectivityCheckers = new ArrayList<>();
        this.connectivitySync = new Object();
        this.connectivityState = new ConnectivityState4();
        Logger2 logger2 = f2011l;
        logger2.info("Connectivity manager is initializing...");
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), new b());
                logger2.info("Connectivity manager registered the network callback successful");
            } catch (Exception e9) {
                f2011l.error("Error occurred while Connectivity manager registering", e9);
            }
        } else {
            logger2.error("Can't register a network callback, this Android version doesn't have the Connectivity manager, current: " + AndroidVersion.f18740a.m21829b());
        }
        f2011l.info("Connectivity manager is initialized");
    }

    @Override // p075I2.ConnectivityStateProvider
    /* JADX INFO: renamed from: a, reason: from getter */
    public ConnectivityState3 getConnectivityState() {
        return this.connectivityState;
    }

    /* JADX INFO: renamed from: j */
    public final ParamsForNetworkEnvironment m2375j() {
        return new ParamsForNetworkEnvironment(getConnectivityState());
    }

    /* JADX INFO: renamed from: k */
    public final String m2376k() {
        WifiInfo connectionInfo;
        String ssid;
        try {
            WifiManager wifiManager = this.wifiManager;
            if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || (ssid = connectionInfo.getSSID()) == null || !(!Intrinsics.m19854a(ssid, "<unknown ssid>"))) {
                return null;
            }
            return ssid;
        } catch (Throwable th) {
            f2011l.warn("Failed to get Wi-Fi connection info", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2377l(NetworkCapabilities networkCapabilities) {
        return !networkCapabilities.hasCapability(18);
    }

    /* JADX INFO: renamed from: m */
    public final NetworkType m2378m(List<? extends NetworkType> activeTypes, NetworkType currentNetworkType) {
        if (!CollectionExtensions.m85a(activeTypes)) {
            activeTypes = null;
        }
        if (activeTypes != null) {
            if (!activeTypes.contains(currentNetworkType)) {
                currentNetworkType = (NetworkType) _Collections.m21923m0(activeTypes);
            }
            if (currentNetworkType != null) {
                return currentNetworkType;
            }
        }
        return NetworkType.None;
    }

    /* JADX INFO: renamed from: n */
    public final void m2379n() {
        this.serialForConnectivityState.mo22949a(new d());
    }

    /* JADX INFO: renamed from: o */
    public final void m2380o(ConnectivityState3 connectivityState3) {
        synchronized (this.connectivitySync) {
            if (Intrinsics.m19854a(this.connectivityState, connectivityState3)) {
                f2011l.debug("Network information hasn't been changed, let's do not notify about the network is changed to anybody");
                return;
            }
            f2011l.info("Network info changed, old: " + this.connectivityState + ", new: " + connectivityState3);
            this.bus.mo23020b(Reflection.m19809b(ConnectivityState3.class), connectivityState3);
            this.bus.mo23020b(Reflection.m19809b(ConnectivityStateChanged.class), new ConnectivityStateChanged(this.connectivityState, connectivityState3));
            this.connectivityState = connectivityState3;
            Unit unit = Unit.f18551a;
        }
    }

    public /* synthetic */ ConnectivityManager(Context context, Bus bus, Threading threading, InternetChecker internetChecker, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, bus, threading, (i9 & 8) != 0 ? new AndroidInternetChecker((android.net.ConnectivityManager) ContextCompat.getSystemService(context, android.net.ConnectivityManager.class), 0L, 2, null) : internetChecker);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectivityManager(Context context, Bus bus, Threading threading, InternetChecker internetChecker) {
        this(context, bus, internetChecker, threading.getBackground(), threading.mo22973b("connectivity-state-update"));
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        Intrinsics.m19859f(internetChecker, "internetChecker");
    }
}
