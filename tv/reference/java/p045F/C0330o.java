package p045F;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F.o */
/* JADX INFO: compiled from: FirewallStrategies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LF/o;", "LF/w;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "<init>", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C0330o extends AbstractC0338w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0330o(NetworkType networkType) {
        super(networkType, 8, "Traffic on Wi-Fi (or Bluetooth or Ethernet) during the device screen is turned off was blocked by custom rule for app", null);
        Intrinsics.m19859f(networkType, "networkType");
    }
}
