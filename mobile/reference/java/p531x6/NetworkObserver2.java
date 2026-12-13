package p531x6;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x6.b, reason: use source file name */
/* JADX INFO: compiled from: NetworkObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lx6/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "a", "b", "Landroid/content/Context;", "", "Lx6/b$a;", "Ljava/util/List;", "c", "()Ljava/util/List;", "listeners", "Lx6/a;", "Lx6/a;", "networkBroadcastReceiver", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NetworkObserver2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<a> listeners;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public NetworkObserver networkBroadcastReceiver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback networkCallback;

    /* JADX INFO: renamed from: x6.b$a */
    /* JADX INFO: compiled from: NetworkObserver.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"Lx6/b$a;", "", "Le7/E;", "a", "()V", "b", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo39979a();

        /* JADX INFO: renamed from: b */
        void mo39980b();
    }

    /* JADX INFO: renamed from: x6.b$b */
    /* JADX INFO: compiled from: NetworkObserver.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"x6/b$b", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Le7/E;", "onAvailable", "(Landroid/net/Network;)V", "onLost", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "mainThreadHandler", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

        public b() {
        }

        /* JADX INFO: renamed from: c */
        public static final void m39983c(NetworkObserver2 this$0) {
            Intrinsics3.m34267g(this$0, "this$0");
            Iterator<T> it = this$0.m39977c().iterator();
            while (it.hasNext()) {
                ((a) it.next()).mo39979a();
            }
        }

        /* JADX INFO: renamed from: d */
        public static final void m39984d(NetworkObserver2 this$0) {
            Intrinsics3.m34267g(this$0, "this$0");
            Iterator<T> it = this$0.m39977c().iterator();
            while (it.hasNext()) {
                ((a) it.next()).mo39980b();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics3.m34267g(network, "network");
            Handler handler = this.mainThreadHandler;
            final NetworkObserver2 networkObserver2 = NetworkObserver2.this;
            handler.post(new Runnable() { // from class: x6.c
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkObserver2.b.m39983c(networkObserver2);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics3.m34267g(network, "network");
            Handler handler = this.mainThreadHandler;
            final NetworkObserver2 networkObserver2 = NetworkObserver2.this;
            handler.post(new Runnable() { // from class: x6.d
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkObserver2.b.m39984d(networkObserver2);
                }
            });
        }
    }

    public NetworkObserver2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.listeners = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m39975a() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback == null) {
            return;
        }
        Object systemService = this.context.getSystemService("connectivity");
        Intrinsics3.m34265e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).unregisterNetworkCallback(networkCallback);
        this.listeners.clear();
        this.networkCallback = null;
    }

    @RequiresApi(24)
    /* JADX INFO: renamed from: b */
    public final void m39976b(Context context) {
        b bVar = new b();
        this.networkCallback = bVar;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics3.m34265e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).registerDefaultNetworkCallback(bVar);
    }

    /* JADX INFO: renamed from: c */
    public final List<a> m39977c() {
        return this.listeners;
    }

    /* JADX INFO: renamed from: d */
    public final void m39978d() {
        m39976b(this.context);
    }
}
