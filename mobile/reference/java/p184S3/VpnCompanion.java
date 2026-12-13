package p184S3;

import android.content.Context;
import android.net.VpnService;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S3.b, reason: use source file name */
/* JADX INFO: compiled from: VpnCompanion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"LS3/b;", "", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface VpnCompanion {

    /* JADX INFO: renamed from: S3.b$a */
    /* JADX INFO: compiled from: VpnCompanion.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m10777a(VpnCompanion vpnCompanion, Context context) {
            Intrinsics3.m34267g(context, "context");
            try {
                return VpnService.prepare(context) == null;
            } catch (Exception e10) {
                VpnCompanion2.f9328a.warn("Error while checking VPN service is prepared", e10);
                return false;
            }
        }
    }
}
