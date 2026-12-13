package p102L2;

import java.util.Iterator;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L2.c, reason: use source file name */
/* JADX INFO: compiled from: DnsServerType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m19802d2 = {"LL2/c;", "", "La3/b;", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Ljava/lang/String;", "Companion", "a", "Regular", "Encrypted", "DoH", "DoT", "DoQ", "Multitypes", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum DnsServerType implements JsonSerializable2 {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: L2.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServerType.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LL2/c$a;", "", "<init>", "()V", "", "value", "LL2/c;", "a", "(Ljava/lang/String;)LL2/c;", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DnsServerType m3498a(String value) {
            DnsServerType dnsServerType;
            DnsServerType next;
            Intrinsics.m19859f(value, "value");
            Iterator<DnsServerType> it = DnsServerType.getEntries().iterator();
            do {
                dnsServerType = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m19854a(next.value, value));
            DnsServerType dnsServerType2 = next;
            if (dnsServerType2 != null) {
                return dnsServerType2;
            }
            for (DnsServerType dnsServerType3 : DnsServerType.getEntries()) {
                if (Intrinsics.m19854a(dnsServerType3.name(), value)) {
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

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10242h(this.value);
    }
}
