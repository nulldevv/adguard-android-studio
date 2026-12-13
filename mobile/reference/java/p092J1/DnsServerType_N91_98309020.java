package p092J1;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J1.a, reason: use source file name */
/* JADX INFO: compiled from: DnsServerType_N91_98309020.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m34209d2 = {"LJ1/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "Regular", "Encrypted", "DoH", "DoT", "DoQ", "Multitypes", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum DnsServerType_N91_98309020 {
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

    /* JADX INFO: renamed from: J1.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsServerType_N91_98309020.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LJ1/a$a;", "", "<init>", "()V", "", "value", "LJ1/a;", "a", "(Ljava/lang/String;)LJ1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        public final DnsServerType_N91_98309020 m6723a(String value) {
            Intrinsics3.m34267g(value, "value");
            switch (value.hashCode()) {
                case -1543850116:
                    if (value.equals("Regular")) {
                        return DnsServerType_N91_98309020.Regular;
                    }
                    break;
                case -1032340736:
                    if (value.equals("Multitypes")) {
                        return DnsServerType_N91_98309020.Multitypes;
                    }
                    break;
                case -677226076:
                    if (value.equals("Encrypted")) {
                        return DnsServerType_N91_98309020.Encrypted;
                    }
                    break;
                case 68861:
                    if (value.equals("DoH")) {
                        return DnsServerType_N91_98309020.DoH;
                    }
                    break;
                case 68870:
                    if (value.equals("DoQ")) {
                        return DnsServerType_N91_98309020.DoQ;
                    }
                    break;
                case 68873:
                    if (value.equals("DoT")) {
                        return DnsServerType_N91_98309020.DoT;
                    }
                    break;
                case 99625:
                    if (value.equals("dns")) {
                        return DnsServerType_N91_98309020.Regular;
                    }
                    break;
                case 99645:
                    if (value.equals("doh")) {
                        return DnsServerType_N91_98309020.DoH;
                    }
                    break;
                case 99654:
                    if (value.equals("doq")) {
                        return DnsServerType_N91_98309020.DoQ;
                    }
                    break;
                case 99657:
                    if (value.equals("dot")) {
                        return DnsServerType_N91_98309020.DoT;
                    }
                    break;
                case 104256825:
                    if (value.equals("multi")) {
                        return DnsServerType_N91_98309020.Multitypes;
                    }
                    break;
                case 415828453:
                    if (value.equals("dnscrypt")) {
                        return DnsServerType_N91_98309020.Encrypted;
                    }
                    break;
            }
            return DnsServerType_N91_98309020.Regular;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    DnsServerType_N91_98309020(String str) {
        this.value = str;
    }

    public static EnumEntries<DnsServerType_N91_98309020> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
