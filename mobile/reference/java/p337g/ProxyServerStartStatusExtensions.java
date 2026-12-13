package p337g;

import com.adguard.corelibs.proxy.ProxyServer;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.m, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerStartStatusExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "", "a", "(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)Ljava/lang/String;", "explanation", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ProxyServerStartStatusExtensions {

    /* JADX INFO: renamed from: g.m$a */
    /* JADX INFO: compiled from: ProxyServerStartStatusExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32015a;

        static {
            int[] iArr = new int[ProxyServer.StartStatus.values().length];
            try {
                iArr[ProxyServer.StartStatus.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProxyServer.StartStatus.INVALID_CA_CERT_OR_KEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProxyServer.StartStatus.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32015a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28750a(ProxyServer.StartStatus startStatus) {
        Intrinsics3.m34267g(startStatus, "<this>");
        int i10 = a.f32015a[startStatus.ordinal()];
        if (i10 == 1) {
            return "Started successfully";
        }
        if (i10 == 2) {
            return "Failed to start because the CA certificate of a key is invalid";
        }
        if (i10 == 3) {
            return "Failed to start with internal error";
        }
        throw new NoWhenBranchMatchedException();
    }
}
