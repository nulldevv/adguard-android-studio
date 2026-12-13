package p036E;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.q, reason: use source file name */
/* JADX INFO: compiled from: TlsInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m19802d2 = {"LE/p;", "a", "(LE/p;)LE/p;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TlsInfo2 {
    /* JADX INFO: renamed from: a */
    public static final TlsInfo m1106a(TlsInfo tlsInfo) {
        if (tlsInfo == null || tlsInfo.getCert().equals(TlsInfo.INSTANCE.m1105c()) || tlsInfo.getTlsVersion() == -1 || Intrinsics.m19854a(tlsInfo.getCipher(), "")) {
            return null;
        }
        return new TlsInfo(tlsInfo.getCert(), tlsInfo.getTlsVersion(), tlsInfo.getCipher(), tlsInfo.getEch(), tlsInfo.getQuic());
    }
}
