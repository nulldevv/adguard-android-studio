package p112L1;

import java.util.Iterator;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L1.i, reason: use source file name */
/* JADX INFO: compiled from: DnsServerType_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m34209d2 = {"LL1/i;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "Regular", "Encrypted", "DoH", "DoT", "DoQ", "Multitypes", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum DnsServerType_N93_3707ec4543 {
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

    /* JADX INFO: renamed from: L1.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServerType_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/i$a;", "", "<init>", "()V", "", "value", "LL1/i;", "a", "(Ljava/lang/String;)LL1/i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DnsServerType_N93_3707ec4543 m7449a(String value) {
            DnsServerType_N93_3707ec4543 next;
            DnsServerType_N93_3707ec4543 dnsServerType_N93_3707ec4543;
            Intrinsics3.m34267g(value, "value");
            Iterator<DnsServerType_N93_3707ec4543> it = DnsServerType_N93_3707ec4543.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                dnsServerType_N93_3707ec4543 = next;
                if (Intrinsics3.m34262b(dnsServerType_N93_3707ec4543.name(), value)) {
                    break;
                }
            } while (!Intrinsics3.m34262b(dnsServerType_N93_3707ec4543.getValue(), value));
            DnsServerType_N93_3707ec4543 dnsServerType_N93_3707ec4544 = next;
            return dnsServerType_N93_3707ec4544 == null ? DnsServerType_N93_3707ec4543.Regular : dnsServerType_N93_3707ec4544;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    DnsServerType_N93_3707ec4543(String str) {
        this.value = str;
    }

    public static EnumEntries<DnsServerType_N93_3707ec4543> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
