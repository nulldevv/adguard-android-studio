package p528x3;

import android.net.NetworkCapabilities;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.q, reason: use source file name */
/* JADX INFO: compiled from: NetworkCapabilitiesExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Landroid/net/NetworkCapabilities;", "", "a", "(Landroid/net/NetworkCapabilities;)Z", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class NetworkCapabilitiesExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m39830a(NetworkCapabilities networkCapabilities) {
        Intrinsics3.m34267g(networkCapabilities, "<this>");
        return networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(13);
    }
}
