package p309g;

import com.adguard.corelibs.proxy.ProxyServer;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.g, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerStartStatusExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "", "a", "(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)Ljava/lang/String;", "explanation", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ProxyServerStartStatusExtensions {

    /* JADX INFO: renamed from: g.g$a */
    /* JADX INFO: compiled from: ProxyServerStartStatusExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13279a;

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
            f13279a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m15001a(ProxyServer.StartStatus startStatus) {
        Intrinsics.m19859f(startStatus, "<this>");
        int i9 = a.f13279a[startStatus.ordinal()];
        if (i9 == 1) {
            return "Started successfully";
        }
        if (i9 == 2) {
            return "Failed to start because the CA certificate of a key is invalid";
        }
        if (i9 == 3) {
            return "Failed to start with internal error";
        }
        throw new NoWhenBranchMatchedException();
    }
}
