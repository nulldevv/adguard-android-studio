package p084I3;

import java.util.Iterator;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I3.c, reason: use source file name */
/* JADX INFO: compiled from: DnsServerType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m34209d2 = {"LI3/c;", "", "LX3/b;", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Ljava/lang/String;", "Companion", "a", "Regular", "Encrypted", "DoH", "DoT", "DoQ", "Multitypes", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum DnsServerType implements JsonSerializable2 {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: I3.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServerType.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LI3/c$a;", "", "<init>", "()V", "", "value", "LI3/c;", "a", "(Ljava/lang/String;)LI3/c;", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DnsServerType m6269a(String value) {
            DnsServerType dnsServerType;
            DnsServerType next;
            Intrinsics3.m34267g(value, "value");
            Iterator<DnsServerType> it = DnsServerType.getEntries().iterator();
            do {
                dnsServerType = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(next.value, value));
            DnsServerType dnsServerType2 = next;
            if (dnsServerType2 != null) {
                return dnsServerType2;
            }
            for (DnsServerType dnsServerType3 : DnsServerType.getEntries()) {
                if (Intrinsics3.m34262b(dnsServerType3.name(), value)) {
                    dnsServerType = dnsServerType3;
                    break;
                }
            }
            return dnsServerType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    DnsServerType(String str) {
        this.value = str;
    }

    public static EnumEntries<DnsServerType> getEntries() {
        return $ENTRIES;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14003k(this.value);
    }
}
