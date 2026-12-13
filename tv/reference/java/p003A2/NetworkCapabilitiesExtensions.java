package p003A2;

import android.net.NetworkCapabilities;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.p, reason: use source file name */
/* JADX INFO: compiled from: NetworkCapabilitiesExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Landroid/net/NetworkCapabilities;", "", "a", "(Landroid/net/NetworkCapabilities;)Z", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class NetworkCapabilitiesExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m99a(NetworkCapabilities networkCapabilities) {
        Intrinsics.m19859f(networkCapabilities, "<this>");
        return networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(13);
    }
}
