package p070H;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H.t */
/* JADX INFO: compiled from: FirewallStrategies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LH/t;", "LH/w;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "<init>", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0709t extends AbstractC0712w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0709t(NetworkType networkType) {
        super(networkType, 4, "Traffic on Wi-Fi (or Bluetooth or Ethernet) during the device screen is turned off was blocked by global rule", null);
        Intrinsics3.m34267g(networkType, "networkType");
    }
}
