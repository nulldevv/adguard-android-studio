package p241Y0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Y0.b, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsFromLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LY0/b;", "", "<init>", "()V", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "(Ljava/lang/Integer;)V", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "b", "Lcom/adguard/android/storage/RoutingMode;", "()Lcom/adguard/android/storage/RoutingMode;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionSettingsFromLink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Integer proxyPort;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public RoutingMode routingMode;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getProxyPort() {
        return this.proxyPort;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RoutingMode getRoutingMode() {
        return this.routingMode;
    }

    /* JADX INFO: renamed from: c */
    public final void m13676c(Integer num) {
        this.proxyPort = num;
    }

    /* JADX INFO: renamed from: d */
    public final void m13677d(RoutingMode routingMode) {
        this.routingMode = routingMode;
    }
}
