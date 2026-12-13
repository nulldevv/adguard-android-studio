package p075I2;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.NetworkCapabilitiesExtensions;
import p003A2.ThreadExtensions;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidInternetChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u000bB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LI2/b;", "LI2/i;", "Landroid/net/ConnectivityManager;", "connectivityManager", "", "timeout", "<init>", "(Landroid/net/ConnectivityManager;J)V", "", "network", "", "a", "(Ljava/lang/Object;)Z", "Landroid/net/ConnectivityManager;", "b", "J", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidInternetChecker implements InternetChecker {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f2006d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AndroidInternetChecker.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long timeout;

    public AndroidInternetChecker(ConnectivityManager connectivityManager, long j9) {
        this.connectivityManager = connectivityManager;
        this.timeout = j9;
    }

    /* JADX INFO: renamed from: c */
    public static final void m2364c(AndroidInternetChecker this$0, Network androidNetwork, AtomicBoolean result) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(androidNetwork, "$androidNetwork");
        Intrinsics.m19859f(result, "$result");
        try {
            ConnectivityManager connectivityManager = this$0.connectivityManager;
            boolean z9 = false;
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(androidNetwork)) != null && NetworkCapabilitiesExtensions.m99a(networkCapabilities)) {
                z9 = true;
            }
            result.set(z9);
        } catch (Throwable unused) {
        }
    }

    @Override // p075I2.InternetChecker
    /* JADX INFO: renamed from: a */
    public boolean mo2365a(Object network) {
        Intrinsics.m19859f(network, "network");
        final Network network2 = (Network) network;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Thread thread = new Thread(Thread.currentThread().getThreadGroup(), new Runnable() { // from class: I2.a
            @Override // java.lang.Runnable
            public final void run() {
                AndroidInternetChecker.m2364c(this.f2002e, network2, atomicBoolean);
            }
        });
        thread.start();
        ThreadExtensions.m115b(thread, this.timeout);
        ThreadExtensions.m114a(thread);
        boolean z9 = atomicBoolean.get();
        f2006d.info("Internet is " + (z9 ? "available" : "not available"));
        return z9;
    }

    public /* synthetic */ AndroidInternetChecker(ConnectivityManager connectivityManager, long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i9 & 2) != 0 ? 4000L : j9);
    }
}
