package p111L0;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: L0.d, reason: use source file name */
/* JADX INFO: compiled from: MobileLicenseType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m34209d2 = {"LL0/d;", "", "", "wire", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getWire", "()Ljava/lang/String;", "Companion", "a", "Standard", "Premium", "Mobile", "Beta", "Bonus", "Personal", "Family", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum MobileLicenseType {
    Standard("STANDARD"),
    Premium("PREMIUM"),
    Mobile("MOBILE"),
    Beta("BETA"),
    Bonus("BONUS"),
    Personal("PERSONAL"),
    Family("FAMILY");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: L0.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileLicenseType.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL0/d$a;", "", "<init>", "()V", "", "value", "LL0/d;", "a", "(Ljava/lang/String;)LL0/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        public final MobileLicenseType m7376a(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -2015525726:
                        if (value.equals("MOBILE")) {
                            return MobileLicenseType.Mobile;
                        }
                        break;
                    case 2035184:
                        if (value.equals("BETA")) {
                            return MobileLicenseType.Beta;
                        }
                        break;
                    case 63383551:
                        if (value.equals("BONUS")) {
                            return MobileLicenseType.Bonus;
                        }
                        break;
                    case 399530551:
                        if (value.equals("PREMIUM")) {
                            return MobileLicenseType.Premium;
                        }
                        break;
                    case 1225791040:
                        if (value.equals("PERSONAL")) {
                            return MobileLicenseType.Personal;
                        }
                        break;
                    case 2066435940:
                        if (value.equals("FAMILY")) {
                            return MobileLicenseType.Family;
                        }
                        break;
                    case 2095255229:
                        if (value.equals("STANDARD")) {
                            return MobileLicenseType.Standard;
                        }
                        break;
                }
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    MobileLicenseType(String str) {
        this.wire = str;
    }

    public static EnumEntries<MobileLicenseType> getEntries() {
        return $ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
