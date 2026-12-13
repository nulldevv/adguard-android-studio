package p093K2;

import ch.qos.logback.core.joran.action.Action;
import p102L2.DnsServerType;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: K2.c, reason: use source file name */
/* JADX INFO: compiled from: DnsServersDataResolverImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LK2/c;", "LK2/b;", "<init>", "()V", "", Action.NAME_ATTRIBUTE, "LL2/c;", "a", "(Ljava/lang/String;)LL2/c;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsServersDataResolverImpl implements DnsServersDataResolver {

    /* JADX INFO: renamed from: K2.c$a */
    /* JADX INFO: compiled from: DnsServersDataResolverImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\f"}, m19802d2 = {"LK2/c$a;", "", "<init>", "()V", "LL2/c;", "b", "LL2/c;", "a", "()LL2/c;", "ABSENT_SERVER_TYPE", "c", "UNDECODABLE_SERVER_TYPE", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f2574a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final DnsServerType ABSENT_SERVER_TYPE;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final DnsServerType UNDECODABLE_SERVER_TYPE;

        static {
            DnsServerType dnsServerType = DnsServerType.Regular;
            ABSENT_SERVER_TYPE = dnsServerType;
            UNDECODABLE_SERVER_TYPE = dnsServerType;
        }

        /* JADX INFO: renamed from: a */
        public final DnsServerType m3266a() {
            return ABSENT_SERVER_TYPE;
        }

        /* JADX INFO: renamed from: b */
        public final DnsServerType m3267b() {
            return UNDECODABLE_SERVER_TYPE;
        }
    }

    @Override // p093K2.DnsServersDataResolver
    /* JADX INFO: renamed from: a */
    public DnsServerType mo3265a(String name) {
        if (name != null) {
            DnsServerType dnsServerTypeM3498a = DnsServerType.INSTANCE.m3498a(name);
            if (dnsServerTypeM3498a == null) {
                dnsServerTypeM3498a = a.f2574a.m3267b();
            }
            if (dnsServerTypeM3498a != null) {
                return dnsServerTypeM3498a;
            }
        }
        return a.f2574a.m3266a();
    }
}
