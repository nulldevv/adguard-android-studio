package p060G;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: G.q, reason: use source file name */
/* JADX INFO: compiled from: ProxyRequestType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LG/q;", "", "<init>", "(Ljava/lang/String;I)V", "WebRequest", "TunnelRequest", "Connection", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum ProxyRequestType {
    WebRequest,
    TunnelRequest,
    Connection;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<ProxyRequestType> getEntries() {
        return $ENTRIES;
    }
}
