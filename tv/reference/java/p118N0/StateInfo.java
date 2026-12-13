package p118N0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import p330i0.ProtectionFunctionalityState;
import p376m6.NoWhenBranchMatchedException;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N0.i, reason: use source file name */
/* JADX INFO: compiled from: StateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0004\u0016\u001f\"%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006+"}, m19802d2 = {"LN0/i;", "", "LN0/i$d;", "state", "<init>", "(LN0/i$d;)V", "LN0/i$a;", "action", "g", "(LN0/i$a;)LN0/i;", "LN0/i$c;", "pauseReason", IntegerTokenConverter.CONVERTER_KEY, "(LN0/i$c;)LN0/i;", "LN0/i$b;", "cause", "h", "(LN0/i$b;)LN0/i;", "Li0/e;", "functionalityState", "j", "(Li0/e;)LN0/i;", "a", "()LN0/i;", "", "toString", "()Ljava/lang/String;", "LN0/i$d;", "f", "()LN0/i$d;", "<set-?>", "b", "LN0/i$a;", "()LN0/i$a;", "c", "LN0/i$b;", "()LN0/i$b;", DateTokenConverter.CONVERTER_KEY, "LN0/i$c;", "e", "()LN0/i$c;", "Li0/e;", "()Li0/e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StateInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final d state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public a action;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public b cause;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public c pauseReason;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ProtectionFunctionalityState functionalityState;

    /* JADX INFO: renamed from: N0.i$a */
    /* JADX INFO: compiled from: StateInfo.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"LN0/i$a;", "", "<init>", "(Ljava/lang/String;I)V", "None", "NotifyAboutAppliedSettings", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        None,
        NotifyAboutAppliedSettings;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: N0.i$b */
    /* JADX INFO: compiled from: StateInfo.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m19802d2 = {"LN0/i$b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NoCause", "ConfigurationIsNull", "VpnConfigurationIsNull", "UserCanceledVpnProfileCreation", "FirmwareDoesNotSupportVpn", "SystemRoutesNotConfigured", "SystemVpnDialogDoesNotSupportByFirmware", "VpnProfileNotCreatedByUnknownReason", "VpnServiceNotCreated", "VpnServiceNotStarted", "VpnServiceRevoked", "VpnProfileRemoved", "VpnServiceNotStopped", "VpnServiceStoppedDuringStart", "ProxyServerNotStarted", "DnsProxyNotStarted", "DnsProxyIsNull", "InappropriateRoutingMode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        NoCause,
        ConfigurationIsNull,
        VpnConfigurationIsNull,
        UserCanceledVpnProfileCreation,
        FirmwareDoesNotSupportVpn,
        SystemRoutesNotConfigured,
        SystemVpnDialogDoesNotSupportByFirmware,
        VpnProfileNotCreatedByUnknownReason,
        VpnServiceNotCreated,
        VpnServiceNotStarted,
        VpnServiceRevoked,
        VpnProfileRemoved,
        VpnServiceNotStopped,
        VpnServiceStoppedDuringStart,
        ProxyServerNotStarted,
        DnsProxyNotStarted,
        DnsProxyIsNull,
        InappropriateRoutingMode;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: N0.i$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: StateInfo.kt */
        @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LN0/i$b$a;", "", "<init>", "()V", "LN0/j;", "vpnPrepareState", "LN0/i$b;", "a", "(LN0/j;)LN0/i$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion {

            /* JADX INFO: renamed from: N0.i$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StateInfo.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7700a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f3758a;

                static {
                    int[] iArr = new int[VpnPrepareState.values().length];
                    try {
                        iArr[VpnPrepareState.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[VpnPrepareState.NoFirmwareSupport.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[VpnPrepareState.SystemDialogDoesNotSupport.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[VpnPrepareState.Canceled.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[VpnPrepareState.NotReady.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[VpnPrepareState.Fail.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    f3758a = iArr;
                }
            }

            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final b m4503a(VpnPrepareState vpnPrepareState) {
                Intrinsics.m19859f(vpnPrepareState, "vpnPrepareState");
                switch (C7700a.f3758a[vpnPrepareState.ordinal()]) {
                    case 1:
                        return b.NoCause;
                    case 2:
                        return b.FirmwareDoesNotSupportVpn;
                    case 3:
                        return b.SystemVpnDialogDoesNotSupportByFirmware;
                    case 4:
                    case 5:
                        return b.UserCanceledVpnProfileCreation;
                    case 6:
                        return b.VpnProfileNotCreatedByUnknownReason;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: N0.i$c */
    /* JADX INFO: compiled from: StateInfo.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"LN0/i$c;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LN0/i$c$a;", "LN0/i$c$b;", "LN0/i$c$c;", "LN0/i$c$d;", "LN0/i$c$e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: N0.i$c$a */
        /* JADX INFO: compiled from: StateInfo.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LN0/i$c$a;", "LN0/i$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a implements c {

            /* JADX INFO: renamed from: a */
            public static final a f3759a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 1074855868;
            }

            public String toString() {
                return "Automation";
            }
        }

        /* JADX INFO: renamed from: N0.i$c$b */
        /* JADX INFO: compiled from: StateInfo.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LN0/i$c$b;", "LN0/i$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b implements c {

            /* JADX INFO: renamed from: a */
            public static final b f3760a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1619567024;
            }

            public String toString() {
                return "Notification";
            }
        }

        /* JADX INFO: renamed from: N0.i$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StateInfo.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LN0/i$c$c;", "LN0/i$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7701c implements c {

            /* JADX INFO: renamed from: a */
            public static final C7701c f3761a = new C7701c();

            public boolean equals(Object other) {
                return this == other || (other instanceof C7701c);
            }

            public int hashCode() {
                return -381328871;
            }

            public String toString() {
                return "Revoked";
            }
        }

        /* JADX INFO: renamed from: N0.i$c$d */
        /* JADX INFO: compiled from: StateInfo.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LN0/i$c$d;", "LN0/i$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class d implements c {

            /* JADX INFO: renamed from: a */
            public static final d f3762a = new d();

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -492132109;
            }

            public String toString() {
                return "SamsungPay";
            }
        }

        /* JADX INFO: renamed from: N0.i$c$e, reason: from toString */
        /* JADX INFO: compiled from: StateInfo.kt */
        @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m19802d2 = {"LN0/i$c$e;", "LN0/i$c;", "", "deadlineMillis", "Lcom/adguard/android/management/protection/PauseDuration;", "duration", "<init>", "(JLcom/adguard/android/management/protection/PauseDuration;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getDeadlineMillis", "()J", "b", "Lcom/adguard/android/management/protection/PauseDuration;", "()Lcom/adguard/android/management/protection/PauseDuration;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Timer implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long deadlineMillis;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final PauseDuration duration;

            public Timer(long j9, PauseDuration duration) {
                Intrinsics.m19859f(duration, "duration");
                this.deadlineMillis = j9;
                this.duration = duration;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final PauseDuration getDuration() {
                return this.duration;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Timer)) {
                    return false;
                }
                Timer timer = (Timer) other;
                return this.deadlineMillis == timer.deadlineMillis && this.duration == timer.duration;
            }

            public int hashCode() {
                return (Long.hashCode(this.deadlineMillis) * 31) + this.duration.hashCode();
            }

            public String toString() {
                return "Timer(deadlineMillis=" + this.deadlineMillis + ", duration=" + this.duration + ")";
            }
        }
    }

    /* JADX INFO: renamed from: N0.i$d */
    /* JADX INFO: compiled from: StateInfo.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m19802d2 = {"LN0/i$d;", "", "<init>", "(Ljava/lang/String;I)V", "Stopped", "Starting", "Started", "Restarting", "Paused", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum d {
        Stopped,
        Starting,
        Started,
        Restarting,
        Paused;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    public StateInfo(d state) {
        Intrinsics.m19859f(state, "state");
        this.state = state;
        this.action = a.None;
        this.cause = b.NoCause;
    }

    /* JADX INFO: renamed from: a */
    public final StateInfo m4493a() {
        c cVar;
        StateInfo stateInfoM4499g = new StateInfo(this.state).m4500h(this.cause).m4502j(this.functionalityState).m4499g(this.action);
        if (this.state == d.Paused && (cVar = this.pauseReason) != null) {
            stateInfoM4499g.m4501i(cVar);
        }
        return stateInfoM4499g;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ProtectionFunctionalityState getFunctionalityState() {
        return this.functionalityState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getPauseReason() {
        return this.pauseReason;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final d getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: g */
    public final StateInfo m4499g(a action) {
        Intrinsics.m19859f(action, "action");
        this.action = action;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final StateInfo m4500h(b cause) {
        Intrinsics.m19859f(cause, "cause");
        this.cause = cause;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final StateInfo m4501i(c pauseReason) {
        Intrinsics.m19859f(pauseReason, "pauseReason");
        this.pauseReason = pauseReason;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final StateInfo m4502j(ProtectionFunctionalityState functionalityState) {
        this.functionalityState = functionalityState;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    public String toString() {
        String str;
        d dVar = this.state;
        a aVar = this.action;
        b bVar = this.cause;
        ProtectionFunctionalityState protectionFunctionalityState = this.functionalityState;
        c cVar = this.pauseReason;
        if (cVar != null) {
            str = ", pause reason=" + cVar;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return "[state=" + dVar + " action=" + aVar + " cause=" + bVar + " functionalityState=(" + protectionFunctionalityState + ")" + str + "]";
    }
}
