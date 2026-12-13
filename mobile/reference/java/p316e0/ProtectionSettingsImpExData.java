package p316e0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7._Collections;
import p546z1.PortRange;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: ProtectionSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b%\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001 B\u00ad\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJÖ\u0001\u0010 \u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00104\u001a\u0004\b*\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b6\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b7\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b5\u0010AR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b?\u0010DR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bB\u0010DR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\b.\u0010#R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bG\u0010/\u001a\u0004\b:\u00101R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bH\u0010<\u001a\u0004\b8\u0010>R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\b;\u0010>¨\u0006K"}, m34209d2 = {"Le0/a;", "LX3/b;", "", "Lz1/o;", "portRanges", "", "removedHtmlLogEnabled", "scriptletsDebuggingEnabled", "", "excludedPackagesAndUids", "excludedIPv4Routes", "excludedIPv6Routes", "ipv6FilteringEnabled", "reconfigureAutoProxyOnNetworkChange", "", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "", "vpnRevocationRecoveryDelay", "vpnRevocationRecoveryRescheduleDelay", "quicBypassPackages", "tcpKeepAliveProbes", "tcpKeepAliveIdleTimeSeconds", "tcpKeepAliveTimeoutSeconds", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Le0/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "g", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "j", "m", "Ljava/lang/String;", "l", "c", DateTokenConverter.CONVERTER_KEY, "n", "f", "o", "p", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "q", "Lcom/adguard/android/storage/RoutingMode;", "()Lcom/adguard/android/storage/RoutingMode;", "r", "Ljava/lang/Long;", "()Ljava/lang/Long;", "s", "t", "u", "v", "w", "x", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ProtectionSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<PortRange> portRanges;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean removedHtmlLogEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean scriptletsDebuggingEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String excludedPackagesAndUids;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String excludedIPv4Routes;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String excludedIPv6Routes;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean ipv6FilteringEnabled;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Boolean reconfigureAutoProxyOnNetworkChange;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Integer proxyPort;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final RoutingMode routingMode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Long vpnRevocationRecoveryDelay;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final Long vpnRevocationRecoveryRescheduleDelay;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final String quicBypassPackages;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Boolean tcpKeepAliveProbes;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Integer tcpKeepAliveIdleTimeSeconds;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Integer tcpKeepAliveTimeoutSeconds;

    /* JADX INFO: renamed from: e0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProtectionSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Le0/a$a;", "LX3/a;", "Le0/a;", "<init>", "()V", "c", "()Le0/a;", "Lc4/a;", "view", "b", "(Lc4/a;)Le0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ProtectionSettingsImpExData> {

        /* JADX INFO: renamed from: e0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtectionSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lz1/o;", "a", "(Lc4/a;)Lz1/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11562a extends Lambda implements Function1<DeserializedJsonView, PortRange> {

            /* JADX INFO: renamed from: e */
            public static final C11562a f31117e = new C11562a();

            public C11562a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PortRange invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (PortRange) arrayView.mo13977o(PortRange.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProtectionSettingsImpExData mo0a(DeserializedJsonView view) {
            RoutingMode routingMode;
            RoutingMode routingMode2;
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m(DataKey.PortRanges.getIdentifier(), C11562a.f31117e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            Boolean boolMo13969g = view.mo13969g(DataKey.RemovedHtmlLogEnabled.getIdentifier());
            Boolean boolMo13969g2 = view.mo13969g(DataKey.ScriptletsDebuggingEnabled.getIdentifier());
            String strMo13978p = view.mo13978p(DataKey.ExcludedPackagesAndUids.getIdentifier());
            String strMo13978p2 = view.mo13978p(DataKey.ExcludedIPv4Routes.getIdentifier());
            String strMo13978p3 = view.mo13978p(DataKey.ExcludedIPv6Routes.getIdentifier());
            Boolean boolMo13969g3 = view.mo13969g(DataKey.IPv6FilteringEnabled.getIdentifier());
            Boolean boolMo13969g4 = view.mo13969g(DataKey.ReconfigureAutoProxyOnNetworkChange.getIdentifier());
            Integer numMo13964b = view.mo13964b(DataKey.ProxyPort.getIdentifier());
            String strMo13978p4 = view.mo13978p(DataKey.RoutingMode.getIdentifier());
            if (strMo13978p4 != null) {
                RoutingMode[] routingModeArrValues = RoutingMode.values();
                int length = routingModeArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        routingMode2 = null;
                        break;
                    }
                    RoutingMode routingMode3 = routingModeArrValues[i10];
                    if (Intrinsics3.m34262b(routingMode3.name(), strMo13978p4)) {
                        routingMode2 = routingMode3;
                        break;
                    }
                    i10++;
                }
                routingMode = routingMode2;
            } else {
                routingMode = null;
            }
            return new ProtectionSettingsImpExData(listM28211i0, boolMo13969g, boolMo13969g2, strMo13978p, strMo13978p2, strMo13978p3, boolMo13969g3, boolMo13969g4, numMo13964b, routingMode, view.mo13963a(DataKey.VpnRevocationRecoveryDelay.getIdentifier()), view.mo13963a(DataKey.VpnRevocationRecoveryRescheduleDelay.getIdentifier()), view.mo13978p(DataKey.QuicBypassPackages.getIdentifier()), view.mo13969g(DataKey.TcpKeepAliveProbes.getIdentifier()), view.mo13964b(DataKey.TcpKeepAliveIdleTimeSeconds.getIdentifier()), view.mo13964b(DataKey.TcpKeepAliveTimeoutSeconds.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final ProtectionSettingsImpExData m27570c() {
            return new ProtectionSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ProtectionSettingsImpExData(List<PortRange> list, Boolean bool, Boolean bool2, String str, String str2, String str3, Boolean bool3, Boolean bool4, Integer num, RoutingMode routingMode, Long l10, Long l11, String str4, Boolean bool5, Integer num2, Integer num3) {
        this.portRanges = list;
        this.removedHtmlLogEnabled = bool;
        this.scriptletsDebuggingEnabled = bool2;
        this.excludedPackagesAndUids = str;
        this.excludedIPv4Routes = str2;
        this.excludedIPv6Routes = str3;
        this.ipv6FilteringEnabled = bool3;
        this.reconfigureAutoProxyOnNetworkChange = bool4;
        this.proxyPort = num;
        this.routingMode = routingMode;
        this.vpnRevocationRecoveryDelay = l10;
        this.vpnRevocationRecoveryRescheduleDelay = l11;
        this.quicBypassPackages = str4;
        this.tcpKeepAliveProbes = bool5;
        this.tcpKeepAliveIdleTimeSeconds = num2;
        this.tcpKeepAliveTimeoutSeconds = num3;
    }

    /* JADX INFO: renamed from: a */
    public final ProtectionSettingsImpExData m27552a(List<PortRange> portRanges, Boolean removedHtmlLogEnabled, Boolean scriptletsDebuggingEnabled, String excludedPackagesAndUids, String excludedIPv4Routes, String excludedIPv6Routes, Boolean ipv6FilteringEnabled, Boolean reconfigureAutoProxyOnNetworkChange, Integer proxyPort, RoutingMode routingMode, Long vpnRevocationRecoveryDelay, Long vpnRevocationRecoveryRescheduleDelay, String quicBypassPackages, Boolean tcpKeepAliveProbes, Integer tcpKeepAliveIdleTimeSeconds, Integer tcpKeepAliveTimeoutSeconds) {
        return new ProtectionSettingsImpExData(portRanges, removedHtmlLogEnabled, scriptletsDebuggingEnabled, excludedPackagesAndUids, excludedIPv4Routes, excludedIPv6Routes, ipv6FilteringEnabled, reconfigureAutoProxyOnNetworkChange, proxyPort, routingMode, vpnRevocationRecoveryDelay, vpnRevocationRecoveryRescheduleDelay, quicBypassPackages, tcpKeepAliveProbes, tcpKeepAliveIdleTimeSeconds, tcpKeepAliveTimeoutSeconds);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExcludedIPv4Routes() {
        return this.excludedIPv4Routes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExcludedIPv6Routes() {
        return this.excludedIPv6Routes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExcludedPackagesAndUids() {
        return this.excludedPackagesAndUids;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProtectionSettingsImpExData)) {
            return false;
        }
        ProtectionSettingsImpExData protectionSettingsImpExData = (ProtectionSettingsImpExData) other;
        return Intrinsics3.m34262b(this.portRanges, protectionSettingsImpExData.portRanges) && Intrinsics3.m34262b(this.removedHtmlLogEnabled, protectionSettingsImpExData.removedHtmlLogEnabled) && Intrinsics3.m34262b(this.scriptletsDebuggingEnabled, protectionSettingsImpExData.scriptletsDebuggingEnabled) && Intrinsics3.m34262b(this.excludedPackagesAndUids, protectionSettingsImpExData.excludedPackagesAndUids) && Intrinsics3.m34262b(this.excludedIPv4Routes, protectionSettingsImpExData.excludedIPv4Routes) && Intrinsics3.m34262b(this.excludedIPv6Routes, protectionSettingsImpExData.excludedIPv6Routes) && Intrinsics3.m34262b(this.ipv6FilteringEnabled, protectionSettingsImpExData.ipv6FilteringEnabled) && Intrinsics3.m34262b(this.reconfigureAutoProxyOnNetworkChange, protectionSettingsImpExData.reconfigureAutoProxyOnNetworkChange) && Intrinsics3.m34262b(this.proxyPort, protectionSettingsImpExData.proxyPort) && this.routingMode == protectionSettingsImpExData.routingMode && Intrinsics3.m34262b(this.vpnRevocationRecoveryDelay, protectionSettingsImpExData.vpnRevocationRecoveryDelay) && Intrinsics3.m34262b(this.vpnRevocationRecoveryRescheduleDelay, protectionSettingsImpExData.vpnRevocationRecoveryRescheduleDelay) && Intrinsics3.m34262b(this.quicBypassPackages, protectionSettingsImpExData.quicBypassPackages) && Intrinsics3.m34262b(this.tcpKeepAliveProbes, protectionSettingsImpExData.tcpKeepAliveProbes) && Intrinsics3.m34262b(this.tcpKeepAliveIdleTimeSeconds, protectionSettingsImpExData.tcpKeepAliveIdleTimeSeconds) && Intrinsics3.m34262b(this.tcpKeepAliveTimeoutSeconds, protectionSettingsImpExData.tcpKeepAliveTimeoutSeconds);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIpv6FilteringEnabled() {
        return this.ipv6FilteringEnabled;
    }

    /* JADX INFO: renamed from: g */
    public final List<PortRange> m27557g() {
        return this.portRanges;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getProxyPort() {
        return this.proxyPort;
    }

    public int hashCode() {
        List<PortRange> list = this.portRanges;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.removedHtmlLogEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.scriptletsDebuggingEnabled;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.excludedPackagesAndUids;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.excludedIPv4Routes;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.excludedIPv6Routes;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.ipv6FilteringEnabled;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.reconfigureAutoProxyOnNetworkChange;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.proxyPort;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        RoutingMode routingMode = this.routingMode;
        int iHashCode10 = (iHashCode9 + (routingMode == null ? 0 : routingMode.hashCode())) * 31;
        Long l10 = this.vpnRevocationRecoveryDelay;
        int iHashCode11 = (iHashCode10 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.vpnRevocationRecoveryRescheduleDelay;
        int iHashCode12 = (iHashCode11 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str4 = this.quicBypassPackages;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool5 = this.tcpKeepAliveProbes;
        int iHashCode14 = (iHashCode13 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num2 = this.tcpKeepAliveIdleTimeSeconds;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.tcpKeepAliveTimeoutSeconds;
        return iHashCode15 + (num3 != null ? num3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getQuicBypassPackages() {
        return this.quicBypassPackages;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getReconfigureAutoProxyOnNetworkChange() {
        return this.reconfigureAutoProxyOnNetworkChange;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getRemovedHtmlLogEnabled() {
        return this.removedHtmlLogEnabled;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final RoutingMode getRoutingMode() {
        return this.routingMode;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getScriptletsDebuggingEnabled() {
        return this.scriptletsDebuggingEnabled;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Integer getTcpKeepAliveIdleTimeSeconds() {
        return this.tcpKeepAliveIdleTimeSeconds;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getTcpKeepAliveProbes() {
        return this.tcpKeepAliveProbes;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Integer getTcpKeepAliveTimeoutSeconds() {
        return this.tcpKeepAliveTimeoutSeconds;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Long getVpnRevocationRecoveryDelay() {
        return this.vpnRevocationRecoveryDelay;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Long getVpnRevocationRecoveryRescheduleDelay() {
        return this.vpnRevocationRecoveryRescheduleDelay;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.RemovedHtmlLogEnabled.getIdentifier(), this.removedHtmlLogEnabled);
        view.mo14007o(DataKey.ScriptletsDebuggingEnabled.getIdentifier(), this.scriptletsDebuggingEnabled);
        view.mo13997e(DataKey.ExcludedPackagesAndUids.getIdentifier(), this.excludedPackagesAndUids);
        view.mo13997e(DataKey.ExcludedIPv4Routes.getIdentifier(), this.excludedIPv4Routes);
        view.mo13997e(DataKey.ExcludedIPv6Routes.getIdentifier(), this.excludedIPv6Routes);
        view.mo14007o(DataKey.IPv6FilteringEnabled.getIdentifier(), this.ipv6FilteringEnabled);
        view.mo14007o(DataKey.ReconfigureAutoProxyOnNetworkChange.getIdentifier(), this.reconfigureAutoProxyOnNetworkChange);
        view.mo14002j(DataKey.ProxyPort.getIdentifier(), this.proxyPort);
        view.mo13998f(DataKey.VpnRevocationRecoveryDelay.getIdentifier(), this.vpnRevocationRecoveryDelay);
        view.mo13998f(DataKey.VpnRevocationRecoveryRescheduleDelay.getIdentifier(), this.vpnRevocationRecoveryRescheduleDelay);
        view.mo13997e(DataKey.QuicBypassPackages.getIdentifier(), this.quicBypassPackages);
        view.mo14007o(DataKey.TcpKeepAliveProbes.getIdentifier(), this.tcpKeepAliveProbes);
        view.mo14002j(DataKey.TcpKeepAliveIdleTimeSeconds.getIdentifier(), this.tcpKeepAliveIdleTimeSeconds);
        view.mo14002j(DataKey.TcpKeepAliveTimeoutSeconds.getIdentifier(), this.tcpKeepAliveTimeoutSeconds);
        RoutingMode routingMode = this.routingMode;
        if (routingMode != null) {
            view.mo13997e(DataKey.RoutingMode.getIdentifier(), routingMode.name());
        }
        List<PortRange> list = this.portRanges;
        if (list != null) {
            view.mo14008p(DataKey.PortRanges.getIdentifier(), list);
        }
    }

    public String toString() {
        return "ProtectionSettingsImpExData(portRanges=" + this.portRanges + ", removedHtmlLogEnabled=" + this.removedHtmlLogEnabled + ", scriptletsDebuggingEnabled=" + this.scriptletsDebuggingEnabled + ", excludedPackagesAndUids=" + this.excludedPackagesAndUids + ", excludedIPv4Routes=" + this.excludedIPv4Routes + ", excludedIPv6Routes=" + this.excludedIPv6Routes + ", ipv6FilteringEnabled=" + this.ipv6FilteringEnabled + ", reconfigureAutoProxyOnNetworkChange=" + this.reconfigureAutoProxyOnNetworkChange + ", proxyPort=" + this.proxyPort + ", routingMode=" + this.routingMode + ", vpnRevocationRecoveryDelay=" + this.vpnRevocationRecoveryDelay + ", vpnRevocationRecoveryRescheduleDelay=" + this.vpnRevocationRecoveryRescheduleDelay + ", quicBypassPackages=" + this.quicBypassPackages + ", tcpKeepAliveProbes=" + this.tcpKeepAliveProbes + ", tcpKeepAliveIdleTimeSeconds=" + this.tcpKeepAliveIdleTimeSeconds + ", tcpKeepAliveTimeoutSeconds=" + this.tcpKeepAliveTimeoutSeconds + ")";
    }
}
