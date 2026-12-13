package p060G;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.t, reason: use source file name */
/* JADX INFO: compiled from: TlsInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"LG/s;", "a", "(LG/s;)LG/s;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class TlsInfo2 {
    /* JADX INFO: renamed from: a */
    public static final TlsInfo m3659a(TlsInfo tlsInfo) {
        if (tlsInfo == null || tlsInfo.getCert().equals(TlsInfo.INSTANCE.m3658c()) || tlsInfo.getTlsVersion() == -1 || Intrinsics3.m34262b(tlsInfo.getCipher(), "")) {
            return null;
        }
        return new TlsInfo(tlsInfo.getCert(), tlsInfo.getTlsVersion(), tlsInfo.getCipher(), tlsInfo.getEch(), tlsInfo.getQuic());
    }
}
