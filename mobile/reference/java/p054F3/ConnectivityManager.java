package p054F3;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p528x3.EnumExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F3.e, reason: use source file name */
/* JADX INFO: compiled from: ConnectivityManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003%')B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R$\u0010<\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R*\u0010G\u001a\u00020A2\u0006\u0010B\u001a\u00020A8\u0016@RX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010C\u001a\u0004\b%\u0010D\"\u0004\bE\u0010F¨\u0006H"}, m34209d2 = {"LF3/e;", "LF3/h;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "LF3/i;", "internetChecker", "Lm3/P;", "scheduler", "Lm3/L;", "serialForConnectivityState", "<init>", "(Landroid/content/Context;Lm3/e;LF3/i;Lm3/P;Lm3/L;)V", "Lm3/N;", "threading", "(Landroid/content/Context;Lm3/e;Lm3/N;LF3/i;)V", "", "k", "()Ljava/lang/String;", "LF3/e$c;", "j", "()LF3/e$c;", "Le7/E;", "n", "()V", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "", "l", "(Landroid/net/NetworkCapabilities;)Z", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "activeTypes", "currentNetworkType", "m", "(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "a", "Landroid/content/Context;", "b", "Lm3/e;", "c", "LF3/i;", DateTokenConverter.CONVERTER_KEY, "Lm3/P;", "e", "Lm3/L;", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "androidManager", "Landroid/net/wifi/WifiManager;", "g", "Landroid/net/wifi/WifiManager;", "wifiManager", "Ljava/util/ArrayList;", "LF3/k;", "Lkotlin/collections/ArrayList;", "h", "Ljava/util/ArrayList;", "networkConnectivityCheckers", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "connectivitySync", "LF3/f;", "value", "LF3/f;", "()LF3/f;", "o", "(LF3/f;)V", "connectivityState", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConnectivityManager implements ConnectivityStateProvider {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f2032l = LoggerFactory.f756a.m1215b(Reflection.m34216b(ConnectivityManager.class));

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

    /* JADX INFO: renamed from: F3.e$b */
    /* JADX INFO: compiled from: ConnectivityManager.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LF3/e$b;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "(LF3/e;)V", "Landroid/net/Network;", "network", "Le7/E;", "onLost", "(Landroid/net/Network;)V", "onAvailable", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends android.net.ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: F3.e$b$a */
        /* JADX INFO: compiled from: ConnectivityManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConnectivityManager f2044e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConnectivityManager connectivityManager) {
                super(0);
                this.f2044e = connectivityManager;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f2044e.m3134n();
            }
        }

        /* JADX INFO: renamed from: F3.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConnectivityManager.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF3/k;", "it", "", "a", "(LF3/k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10881b extends Lambda implements Function1<NetworkConnectivityChecker, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Network f2045e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10881b(Network network) {
                super(1);
                this.f2045e = network;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(NetworkConnectivityChecker it) {
                Intrinsics3.m34267g(it, "it");
                boolean zM34262b = Intrinsics3.m34262b(it.getNetwork(), this.f2045e);
                if (zM34262b) {
                    it.m3151i();
                }
                return Boolean.valueOf(zM34262b);
            }
        }

        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics3.m34267g(network, "network");
            super.onAvailable(network);
            ConnectivityManager.f2032l.debug("Network available: " + network);
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                NetworkConnectivityChecker networkConnectivityChecker = new NetworkConnectivityChecker(network, InternetState.Connecting, NetworkType.None, false, connectivityManager.internetChecker, connectivityManager.scheduler, 0, 0L, new a(connectivityManager), 192, null);
                networkConnectivityChecker.m3159q(10L);
                connectivityManager.networkConnectivityCheckers.add(networkConnectivityChecker);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics3.m34267g(network, "network");
            Intrinsics3.m34267g(networkCapabilities, "networkCapabilities");
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                try {
                    ArrayList arrayList2 = connectivityManager.networkConnectivityCheckers;
                    ArrayList<NetworkConnectivityChecker> arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (Intrinsics3.m34262b(((NetworkConnectivityChecker) obj).getNetwork(), network)) {
                            arrayList3.add(obj);
                        }
                    }
                    for (NetworkConnectivityChecker networkConnectivityChecker : arrayList3) {
                        networkConnectivityChecker.m3158p(connectivityManager.m3132l(networkCapabilities));
                        if (networkConnectivityChecker.getNetworkType() == NetworkType.None) {
                            networkConnectivityChecker.m3157o(networkCapabilities.hasTransport(0) ? NetworkType.Cellular : NetworkType.WiFi);
                        }
                        if (networkCapabilities.hasCapability(17)) {
                            networkConnectivityChecker.m3151i();
                            networkConnectivityChecker.m3156n(InternetState.Unavailable);
                        } else if (networkConnectivityChecker.m3152j() == InternetState.Unavailable) {
                            networkConnectivityChecker.m3159q(10L);
                        }
                        connectivityManager.m3134n();
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics3.m34267g(network, "network");
            super.onLost(network);
            ConnectivityManager.f2032l.debug("Network lost: " + network);
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                if (MutableCollections.m28646I(connectivityManager.networkConnectivityCheckers, new C10881b(network))) {
                    connectivityManager.m3134n();
                }
            }
        }
    }

    /* JADX INFO: renamed from: F3.e$c, reason: from toString */
    /* JADX INFO: compiled from: ConnectivityManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LF3/e$c;", "", "LF3/f;", "connectivityState", "<init>", "(LF3/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LF3/f;", "()LF3/f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForNetworkEnvironment {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ConnectivityState3 connectivityState;

        public ParamsForNetworkEnvironment(ConnectivityState3 connectivityState) {
            Intrinsics3.m34267g(connectivityState, "connectivityState");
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
            return (other instanceof ParamsForNetworkEnvironment) && Intrinsics3.m34262b(this.connectivityState, ((ParamsForNetworkEnvironment) other).connectivityState);
        }

        public int hashCode() {
            return this.connectivityState.hashCode();
        }

        public String toString() {
            return "ParamsForNetworkEnvironment(connectivityState=" + this.connectivityState + ")";
        }
    }

    /* JADX INFO: renamed from: F3.e$d */
    /* JADX INFO: compiled from: ConnectivityManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: F3.e$d$a */
        /* JADX INFO: compiled from: ConnectivityManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2048a;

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
                f2048a = iArr;
            }
        }

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj;
            Object next;
            InternetState internetStateM3152j;
            NetworkType networkTypeM3133m;
            ConnectivityState3 connectivityState4;
            ArrayList arrayList = ConnectivityManager.this.networkConnectivityCheckers;
            ConnectivityManager connectivityManager = ConnectivityManager.this;
            synchronized (arrayList) {
                try {
                    ConnectivityManager.f2032l.debug("Let's configure the new Connectivity state, the current networks size: " + connectivityManager.networkConnectivityCheckers.size());
                    Iterator it = connectivityManager.networkConnectivityCheckers.iterator();
                    do {
                        obj = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((NetworkConnectivityChecker) next).m3152j() != InternetState.Available);
                    NetworkConnectivityChecker networkConnectivityChecker = (NetworkConnectivityChecker) next;
                    if (networkConnectivityChecker == null || (internetStateM3152j = networkConnectivityChecker.m3152j()) == null) {
                        for (Object obj2 : connectivityManager.networkConnectivityCheckers) {
                            if (((NetworkConnectivityChecker) obj2).m3152j() == InternetState.Connecting) {
                                obj = obj2;
                                break;
                            }
                        }
                        NetworkConnectivityChecker networkConnectivityChecker2 = (NetworkConnectivityChecker) obj;
                        internetStateM3152j = networkConnectivityChecker2 != null ? networkConnectivityChecker2.m3152j() : InternetState.Unavailable;
                    }
                    Ref ref = new Ref();
                    ArrayList arrayList2 = connectivityManager.networkConnectivityCheckers;
                    ArrayList<NetworkConnectivityChecker> arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        NetworkConnectivityChecker networkConnectivityChecker3 = (NetworkConnectivityChecker) obj3;
                        if (EnumExtensions.m39821a(networkConnectivityChecker3.m3152j(), InternetState.Available, InternetState.Connecting) && networkConnectivityChecker3.m3152j() == internetStateM3152j) {
                            arrayList3.add(obj3);
                        }
                    }
                    Logger2 logger2 = ConnectivityManager.f2032l;
                    ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                    for (NetworkConnectivityChecker networkConnectivityChecker4 : arrayList3) {
                        arrayList4.add(networkConnectivityChecker4.getNetworkType() + ": " + networkConnectivityChecker4.m3152j());
                    }
                    logger2.debug("Using the following checkers for state aggregation: " + _Collections.m28223u0(arrayList4, ",", "[", "]", 0, null, null, 56, null));
                    ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(Boolean.valueOf(((NetworkConnectivityChecker) it2.next()).getRoaming()));
                    }
                    ref.f36704e = arrayList5.contains(Boolean.TRUE);
                    ArrayList arrayList6 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList6.add(((NetworkConnectivityChecker) it3.next()).getNetworkType());
                    }
                    if (arrayList6.isEmpty()) {
                        networkTypeM3133m = connectivityManager.networkConnectivityCheckers.isEmpty() ? NetworkType.None : ((NetworkConnectivityChecker) _Collections.m28225w0(connectivityManager.networkConnectivityCheckers)).getNetworkType();
                    } else if (_Collections.m28202d1(arrayList6).size() == 1) {
                        networkTypeM3133m = (NetworkType) arrayList6.get(0);
                    } else {
                        networkTypeM3133m = connectivityManager.m3133m(arrayList6, connectivityManager.getConnectivityState().getNetworkType());
                        ConnectivityManager.f2032l.debug("Multiple network types detected: " + arrayList6 + ", keeping current: " + networkTypeM3133m);
                    }
                    int i10 = a.f2048a[networkTypeM3133m.ordinal()];
                    if (i10 == 1) {
                        connectivityState4 = new ConnectivityState4();
                    } else if (i10 == 2) {
                        connectivityState4 = new ConnectivityState2(internetStateM3152j, ref.f36704e);
                    } else if (i10 == 3) {
                        connectivityState4 = new ConnectivityState(internetStateM3152j, connectivityManager.m3131k(), ref.f36704e);
                    } else {
                        if (i10 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        connectivityState4 = new ConnectivityState5(internetStateM3152j, connectivityManager.m3131k());
                    }
                    connectivityManager.m3135o(connectivityState4);
                    Unit unit = Unit.f31232a;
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
        Logger2 logger2 = f2032l;
        logger2.info("Connectivity manager is initializing...");
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), new b());
                logger2.info("Connectivity manager registered the network callback successful");
            } catch (Exception e10) {
                f2032l.error("Error occurred while Connectivity manager registering", e10);
            }
        } else {
            logger2.error("Can't register a network callback, this Android version doesn't have the Connectivity manager, current: " + AndroidVersion.f36465a.m33745b());
        }
        f2032l.info("Connectivity manager is initialized");
    }

    @Override // p054F3.ConnectivityStateProvider
    /* JADX INFO: renamed from: a, reason: from getter */
    public ConnectivityState3 getConnectivityState() {
        return this.connectivityState;
    }

    /* JADX INFO: renamed from: j */
    public final ParamsForNetworkEnvironment m3130j() {
        return new ParamsForNetworkEnvironment(getConnectivityState());
    }

    /* JADX INFO: renamed from: k */
    public final String m3131k() {
        WifiInfo connectionInfo;
        String ssid;
        try {
            WifiManager wifiManager = this.wifiManager;
            if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || (ssid = connectionInfo.getSSID()) == null || !(!Intrinsics3.m34262b(ssid, "<unknown ssid>"))) {
                return null;
            }
            return ssid;
        } catch (Throwable th) {
            f2032l.warn("Failed to get Wi-Fi connection info", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3132l(NetworkCapabilities networkCapabilities) {
        return !networkCapabilities.hasCapability(18);
    }

    /* JADX INFO: renamed from: m */
    public final NetworkType m3133m(List<? extends NetworkType> activeTypes, NetworkType currentNetworkType) {
        if (!CollectionExtensions.m39814a(activeTypes)) {
            activeTypes = null;
        }
        if (activeTypes != null) {
            if (!activeTypes.contains(currentNetworkType)) {
                currentNetworkType = (NetworkType) _Collections.m28214l0(activeTypes);
            }
            if (currentNetworkType != null) {
                return currentNetworkType;
            }
        }
        return NetworkType.None;
    }

    /* JADX INFO: renamed from: n */
    public final void m3134n() {
        this.serialForConnectivityState.mo34931d(new d());
    }

    /* JADX INFO: renamed from: o */
    public final void m3135o(ConnectivityState3 connectivityState3) {
        synchronized (this.connectivitySync) {
            if (Intrinsics3.m34262b(this.connectivityState, connectivityState3)) {
                f2032l.debug("Network information hasn't been changed, let's do not notify about the network is changed to anybody");
                return;
            }
            f2032l.info("Network info changed, old: " + this.connectivityState + ", new: " + connectivityState3);
            this.bus.mo35001a(Reflection.m34216b(ConnectivityState3.class), connectivityState3);
            this.bus.mo35001a(Reflection.m34216b(ConnectivityStateChanged.class), new ConnectivityStateChanged(this.connectivityState, connectivityState3));
            this.connectivityState = connectivityState3;
            Unit unit = Unit.f31232a;
        }
    }

    public /* synthetic */ ConnectivityManager(Context context, Bus bus, Threading threading, InternetChecker internetChecker, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, bus, threading, (i10 & 8) != 0 ? new AndroidInternetChecker((android.net.ConnectivityManager) ContextCompat.getSystemService(context, android.net.ConnectivityManager.class), 0L, 2, null) : internetChecker);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectivityManager(Context context, Bus bus, Threading threading, InternetChecker internetChecker) {
        this(context, bus, internetChecker, threading.getBackground(), threading.mo34954b("connectivity-state-update"));
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(internetChecker, "internetChecker");
    }
}
