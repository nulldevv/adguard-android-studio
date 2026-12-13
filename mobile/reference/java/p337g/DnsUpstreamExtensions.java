package p337g;

import com.adguard.dnslibs.proxy.DnsStamp;
import java.util.List;
import p084I3.DnsServerType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.g, reason: use source file name */
/* JADX INFO: compiled from: DnsUpstreamExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"", "", "LI3/c;", "a", "(Ljava/util/List;)LI3/c;", "b", "(Ljava/lang/String;)LI3/c;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DnsUpstreamExtensions {

    /* JADX INFO: renamed from: g.g$a */
    /* JADX INFO: compiled from: DnsUpstreamExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32011a;

        static {
            int[] iArr = new int[DnsStamp.ProtoType.values().length];
            try {
                iArr[DnsStamp.ProtoType.DOH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DnsStamp.ProtoType.TLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DnsStamp.ProtoType.DOQ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DnsStamp.ProtoType.DNSCRYPT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DnsStamp.ProtoType.PLAIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f32011a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DnsServerType m28736a(List<String> list) {
        Intrinsics3.m34267g(list, "<this>");
        DnsServerType dnsServerType = null;
        for (String str : list) {
            DnsServerType dnsServerTypeM28737b = m28737b(str);
            if (dnsServerTypeM28737b == null) {
                dnsServerTypeM28737b = m28737b("udp://" + str);
                if (dnsServerTypeM28737b == null) {
                    return null;
                }
            }
            if (dnsServerType != null && dnsServerType != dnsServerTypeM28737b) {
                return DnsServerType.Multitypes;
            }
            dnsServerType = dnsServerTypeM28737b;
        }
        return dnsServerType;
    }

    /* JADX INFO: renamed from: b */
    public static final DnsServerType m28737b(String str) {
        DnsStamp.ProtoType proto;
        try {
            proto = DnsStamp.parse(str).getProto();
        } catch (IllegalArgumentException unused) {
            proto = null;
        }
        int i10 = proto == null ? -1 : a.f32011a[proto.ordinal()];
        if (i10 == 1) {
            return DnsServerType.DoH;
        }
        if (i10 == 2) {
            return DnsServerType.DoT;
        }
        if (i10 == 3) {
            return DnsServerType.DoQ;
        }
        if (i10 == 4) {
            return DnsServerType.Encrypted;
        }
        if (i10 != 5) {
            return null;
        }
        return DnsServerType.Regular;
    }
}
