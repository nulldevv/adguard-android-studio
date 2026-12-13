package p192V2;

import android.content.Context;
import android.net.VpnService;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V2.b, reason: use source file name */
/* JADX INFO: compiled from: VpnCompanion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"LV2/b;", "", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface VpnCompanion {

    /* JADX INFO: renamed from: V2.b$a */
    /* JADX INFO: compiled from: VpnCompanion.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m6947a(VpnCompanion vpnCompanion, Context context) {
            Intrinsics.m19859f(context, "context");
            try {
                return VpnService.prepare(context) == null;
            } catch (Exception e9) {
                VpnCompanion2.f5918a.warn("Error while checking VPN service is prepared", e9);
                return false;
            }
        }
    }
}
