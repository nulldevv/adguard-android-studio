package p074H3;

import ch.qos.logback.core.joran.action.Action;
import p084I3.DnsServerType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: H3.c, reason: use source file name */
/* JADX INFO: compiled from: DnsServersDataResolverImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH3/c;", "LH3/b;", "<init>", "()V", "", Action.NAME_ATTRIBUTE, "LI3/c;", "a", "(Ljava/lang/String;)LI3/c;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsServersDataResolverImpl implements DnsServersDataResolver {

    /* JADX INFO: renamed from: H3.c$a */
    /* JADX INFO: compiled from: DnsServersDataResolverImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\f"}, m34209d2 = {"LH3/c$a;", "", "<init>", "()V", "LI3/c;", "b", "LI3/c;", "a", "()LI3/c;", "ABSENT_SERVER_TYPE", "c", "UNDECODABLE_SERVER_TYPE", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f3182a = new a();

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
        public final DnsServerType m4361a() {
            return ABSENT_SERVER_TYPE;
        }

        /* JADX INFO: renamed from: b */
        public final DnsServerType m4362b() {
            return UNDECODABLE_SERVER_TYPE;
        }
    }

    @Override // p074H3.DnsServersDataResolver
    /* JADX INFO: renamed from: a */
    public DnsServerType mo4360a(String name) {
        if (name != null) {
            DnsServerType dnsServerTypeM6269a = DnsServerType.INSTANCE.m6269a(name);
            if (dnsServerTypeM6269a == null) {
                dnsServerTypeM6269a = a.f3182a.m4362b();
            }
            if (dnsServerTypeM6269a != null) {
                return dnsServerTypeM6269a;
            }
        }
        return a.f3182a.m4361a();
    }
}
