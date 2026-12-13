package p309g;

import com.adguard.dnslibs.proxy.DnsStamp;
import java.util.List;
import p102L2.DnsServerType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.d, reason: use source file name */
/* JADX INFO: compiled from: DnsUpstreamExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "", "LL2/c;", "a", "(Ljava/util/List;)LL2/c;", "b", "(Ljava/lang/String;)LL2/c;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DnsUpstreamExtensions {

    /* JADX INFO: renamed from: g.d$a */
    /* JADX INFO: compiled from: DnsUpstreamExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13278a;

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
            f13278a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DnsServerType m14997a(List<String> list) {
        Intrinsics.m19859f(list, "<this>");
        DnsServerType dnsServerType = null;
        for (String str : list) {
            DnsServerType dnsServerTypeM14998b = m14998b(str);
            if (dnsServerTypeM14998b == null) {
                dnsServerTypeM14998b = m14998b("udp://" + str);
                if (dnsServerTypeM14998b == null) {
                    return null;
                }
            }
            if (dnsServerType != null && dnsServerType != dnsServerTypeM14998b) {
                return DnsServerType.Multitypes;
            }
            dnsServerType = dnsServerTypeM14998b;
        }
        return dnsServerType;
    }

    /* JADX INFO: renamed from: b */
    public static final DnsServerType m14998b(String str) {
        DnsStamp.ProtoType proto;
        try {
            proto = DnsStamp.parse(str).getProto();
        } catch (IllegalArgumentException unused) {
            proto = null;
        }
        int i9 = proto == null ? -1 : a.f13278a[proto.ordinal()];
        if (i9 == 1) {
            return DnsServerType.DoH;
        }
        if (i9 == 2) {
            return DnsServerType.DoT;
        }
        if (i9 == 3) {
            return DnsServerType.DoQ;
        }
        if (i9 == 4) {
            return DnsServerType.Encrypted;
        }
        if (i9 != 5) {
            return null;
        }
        return DnsServerType.Regular;
    }
}
