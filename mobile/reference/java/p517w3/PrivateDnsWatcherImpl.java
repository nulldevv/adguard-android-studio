package p517w3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w3.m, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsWatcherImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0002\t\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u000f*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R0\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f0&j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010.R\u0014\u0010\u0010\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0016¨\u00061"}, m34209d2 = {"Lw3/m;", "Lw3/l;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lw3/k;", "listener", "Le7/E;", "a", "(Lw3/k;)V", "start", "()V", "Landroid/net/Network;", "network", "Lw3/j;", "state", "f", "(Landroid/net/Network;Lw3/j;)Lw3/j;", "h", "(Lw3/j;)V", "e", "()Lw3/j;", "Landroid/net/ConnectivityManager;", "g", "()Landroid/net/ConnectivityManager;", "Landroid/net/LinkProperties;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/net/LinkProperties;)Lw3/j;", "Landroid/content/Context;", "", "b", "Ljava/lang/Object;", "sync", "Ljava/util/concurrent/CopyOnWriteArraySet;", "c", "Ljava/util/concurrent/CopyOnWriteArraySet;", "listeners", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/HashMap;", "privateDnsNetworks", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "Lw3/j;", "lastState", "getState", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateDnsWatcherImpl implements PrivateDnsWatcher2 {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f41496h = LoggerFactory.f756a.m1215b(Reflection.m34216b(PrivateDnsWatcherImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CopyOnWriteArraySet<PrivateDnsWatcher> listeners;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HashMap<Network, PrivateDnsState> privateDnsNetworks;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback networkCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PrivateDnsState lastState;

    /* JADX INFO: renamed from: w3.m$b */
    /* JADX INFO: compiled from: PrivateDnsWatcherImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lw3/m$b;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "(Lw3/m;)V", "Landroid/net/Network;", "network", "Landroid/net/LinkProperties;", "linkProperties", "Le7/E;", "onLinkPropertiesChanged", "(Landroid/net/Network;Landroid/net/LinkProperties;)V", "onLost", "(Landroid/net/Network;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            Intrinsics3.m34267g(network, "network");
            Intrinsics3.m34267g(linkProperties, "linkProperties");
            super.onLinkPropertiesChanged(network, linkProperties);
            PrivateDnsWatcherImpl privateDnsWatcherImpl = PrivateDnsWatcherImpl.this;
            PrivateDnsState privateDnsStateM39521f = privateDnsWatcherImpl.m39521f(network, privateDnsWatcherImpl.m39524i(linkProperties));
            if (privateDnsStateM39521f != null) {
                PrivateDnsWatcherImpl.this.m39523h(privateDnsStateM39521f);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics3.m34267g(network, "network");
            super.onLost(network);
            PrivateDnsState privateDnsStateM39521f = PrivateDnsWatcherImpl.this.m39521f(network, null);
            if (privateDnsStateM39521f != null) {
                PrivateDnsWatcherImpl.this.m39523h(privateDnsStateM39521f);
            }
        }
    }

    public PrivateDnsWatcherImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.sync = new Object();
        this.listeners = new CopyOnWriteArraySet<>();
        this.privateDnsNetworks = new HashMap<>();
        this.lastState = PrivateDnsState.a.f41492a;
    }

    @Override // p517w3.PrivateDnsWatcher2
    /* JADX INFO: renamed from: a */
    public void mo39516a(PrivateDnsWatcher listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.listeners.add(listener);
    }

    /* JADX INFO: renamed from: e */
    public final PrivateDnsState m39520e() {
        Object next;
        Collection<PrivateDnsState> collectionValues = this.privateDnsNetworks.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((PrivateDnsState) next) instanceof PrivateDnsState.Strict));
        PrivateDnsState privateDnsState = (PrivateDnsState) next;
        if (privateDnsState == null) {
            Collection<PrivateDnsState> collectionValues2 = this.privateDnsNetworks.values();
            Intrinsics3.m34266f(collectionValues2, "<get-values>(...)");
            privateDnsState = (PrivateDnsState) _Collections.m28215m0(collectionValues2);
        }
        return privateDnsState == null ? PrivateDnsState.a.f41492a : privateDnsState;
    }

    /* JADX INFO: renamed from: f */
    public final PrivateDnsState m39521f(Network network, PrivateDnsState state) {
        PrivateDnsState privateDnsState;
        synchronized (this.sync) {
            try {
                privateDnsState = null;
                if (this.networkCallback != null) {
                    if (state == null || Intrinsics3.m34262b(state, PrivateDnsState.a.f41492a)) {
                        this.privateDnsNetworks.remove(network);
                    } else {
                        this.privateDnsNetworks.put(network, state);
                    }
                    PrivateDnsState privateDnsStateM39520e = m39520e();
                    if (!Intrinsics3.m34262b(privateDnsStateM39520e, this.lastState)) {
                        this.lastState = privateDnsStateM39520e;
                        privateDnsState = privateDnsStateM39520e;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return privateDnsState;
    }

    /* JADX INFO: renamed from: g */
    public final ConnectivityManager m39522g() {
        return (ConnectivityManager) ContextCompat.getSystemService(this.context, ConnectivityManager.class);
    }

    @Override // p517w3.PrivateDnsWatcher2
    public PrivateDnsState getState() {
        PrivateDnsState privateDnsStateM39520e;
        synchronized (this.sync) {
            privateDnsStateM39520e = m39520e();
        }
        return privateDnsStateM39520e;
    }

    /* JADX INFO: renamed from: h */
    public final void m39523h(PrivateDnsState state) {
        f41496h.debug("Private DNS state changed: " + state);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((PrivateDnsWatcher) it.next()).mo39505a(state);
        }
    }

    /* JADX INFO: renamed from: i */
    public final PrivateDnsState m39524i(LinkProperties linkProperties) {
        if (!linkProperties.isPrivateDnsActive()) {
            return PrivateDnsState.a.f41492a;
        }
        String privateDnsServerName = linkProperties.getPrivateDnsServerName();
        return privateDnsServerName != null ? new PrivateDnsState.Strict(privateDnsServerName) : PrivateDnsState.b.f41493a;
    }

    @Override // p517w3.PrivateDnsWatcher2
    public void start() {
        synchronized (this.sync) {
            try {
                AndroidVersion androidVersion = AndroidVersion.f36465a;
                if (!androidVersion.m33748e()) {
                    f41496h.info("Private DNS is not tracked on " + androidVersion.m33745b());
                } else if (this.networkCallback != null) {
                    f41496h.debug("Network callback has been registered, do nothing");
                } else {
                    ConnectivityManager connectivityManagerM39522g = m39522g();
                    if (connectivityManagerM39522g != null) {
                        try {
                            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(13).build();
                            b bVar = new b();
                            this.networkCallback = bVar;
                            Unit unit = Unit.f31232a;
                            connectivityManagerM39522g.registerNetworkCallback(networkRequestBuild, bVar);
                            f41496h.info("Private DNS watcher has started");
                        } catch (Throwable th) {
                            f41496h.warn("Failed to register network callback", th);
                            this.networkCallback = null;
                        }
                    }
                }
                Unit unit2 = Unit.f31232a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
