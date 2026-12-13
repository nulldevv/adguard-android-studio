package p112L1;

import androidx.core.app.FrameMetricsAggregator;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L1.y, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxy_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u0000 02\u00020\u0001:\u000212B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m34209d2 = {"LL1/y;", "LX3/b;", "", "id", "", Action.NAME_ATTRIBUTE, "LL1/y$b;", "settings", "", "orbotIntegration", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;LL1/y$b;Z)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "j", "LL1/y$b;", "getSettings", "()LL1/y$b;", "setSettings", "(LL1/y$b;)V", "k", "Z", "getOrbotIntegration", "()Z", "setOrbotIntegration", "(Z)V", "l", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class OutboundProxy_N93_3707ec4543 implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Settings_3707ec4543 settings;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public boolean orbotIntegration;

    /* JADX INFO: renamed from: L1.y$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OutboundProxy_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/y$a;", "LX3/a;", "LL1/y;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/y;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<OutboundProxy_N93_3707ec4543> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutboundProxy_N93_3707ec4543 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            Settings_3707ec4543 settings_3707ec4543 = (Settings_3707ec4543) view.mo13979q("settings", Settings_3707ec4543.INSTANCE);
            Boolean boolMo13969g = view.mo13969g("orbotIntegration");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            if (settings_3707ec4543 == null) {
                settings_3707ec4543 = new Settings_3707ec4543(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
            }
            return new OutboundProxy_N93_3707ec4543(numMo13964b, strMo13978p, settings_3707ec4543, zBooleanValue);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: L1.y$b, reason: from toString */
    /* JADX INFO: compiled from: OutboundProxy_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b+\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001DBa\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u0010\"R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00105\u001a\u0004\b>\u00107\"\u0004\b?\u00109R\"\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00105\u001a\u0004\bA\u00107\"\u0004\bB\u00109¨\u0006E"}, m34209d2 = {"LL1/y$b;", "LX3/b;", "", "proxyHost", "", "proxyPort", "LL1/x;", "proxyMode", "username", "password", "", "filterDnsRequests", "trustAnyCertificate", "udpThroughSocks5Enabled", "fakeDnsEnabled", "<init>", "(Ljava/lang/String;ILL1/x;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "getProxyHost", "setProxyHost", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "I", "getProxyPort", "setProxyPort", "(I)V", "j", "LL1/x;", "getProxyMode", "()LL1/x;", "setProxyMode", "(LL1/x;)V", "k", "getUsername", "setUsername", "l", "getPassword", "setPassword", "m", "Z", "getFilterDnsRequests", "()Z", "setFilterDnsRequests", "(Z)V", "n", "getTrustAnyCertificate", "setTrustAnyCertificate", "o", "getUdpThroughSocks5Enabled", "setUdpThroughSocks5Enabled", "p", "getFakeDnsEnabled", "setFakeDnsEnabled", "q", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Settings_3707ec4543 implements JsonSerializable2 {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public String proxyHost;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public int proxyPort;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public OutboundProxyMode_N93_3707ec4543 proxyMode;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public String username;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public String password;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public boolean filterDnsRequests;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public boolean trustAnyCertificate;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public boolean udpThroughSocks5Enabled;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: L1.y$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: OutboundProxy_N93_3707ec4543.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/y$b$a;", "LX3/a;", "LL1/y$b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/y$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<Settings_3707ec4543> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Settings_3707ec4543 mo0a(DeserializedJsonView view) {
                OutboundProxyMode_N93_3707ec4543 outboundProxyMode_N93_3707ec4543ValueOf;
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("proxyHost");
                String str = strMo13978p == null ? "" : strMo13978p;
                Integer numMo13964b = view.mo13964b("proxyPort");
                int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
                String strMo13978p2 = view.mo13978p("proxyMode");
                if (strMo13978p2 == null || (outboundProxyMode_N93_3707ec4543ValueOf = OutboundProxyMode_N93_3707ec4543.valueOf(strMo13978p2)) == null) {
                    outboundProxyMode_N93_3707ec4543ValueOf = OutboundProxyMode_N93_3707ec4543.DIRECT;
                }
                OutboundProxyMode_N93_3707ec4543 outboundProxyMode_N93_3707ec4543 = outboundProxyMode_N93_3707ec4543ValueOf;
                String strMo13978p3 = view.mo13978p("username");
                String str2 = strMo13978p3 == null ? "" : strMo13978p3;
                String strMo13978p4 = view.mo13978p("password");
                String str3 = strMo13978p4 == null ? "" : strMo13978p4;
                Boolean boolMo13969g = view.mo13969g("filterDnsRequests");
                boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : true;
                Boolean boolMo13969g2 = view.mo13969g("trustAnyCertificate");
                boolean zBooleanValue2 = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false;
                Boolean boolMo13969g3 = view.mo13969g("udpThroughSocks5Enabled");
                boolean zBooleanValue3 = boolMo13969g3 != null ? boolMo13969g3.booleanValue() : false;
                Boolean boolMo13969g4 = view.mo13969g("fakeDnsEnabled");
                return new Settings_3707ec4543(str, iIntValue, outboundProxyMode_N93_3707ec4543, str2, str3, zBooleanValue, zBooleanValue2, zBooleanValue3, boolMo13969g4 != null ? boolMo13969g4.booleanValue() : false);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public Settings_3707ec4543() {
            this(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Settings_3707ec4543)) {
                return false;
            }
            Settings_3707ec4543 settings_3707ec4543 = (Settings_3707ec4543) other;
            return Intrinsics3.m34262b(this.proxyHost, settings_3707ec4543.proxyHost) && this.proxyPort == settings_3707ec4543.proxyPort && this.proxyMode == settings_3707ec4543.proxyMode && Intrinsics3.m34262b(this.username, settings_3707ec4543.username) && Intrinsics3.m34262b(this.password, settings_3707ec4543.password) && this.filterDnsRequests == settings_3707ec4543.filterDnsRequests && this.trustAnyCertificate == settings_3707ec4543.trustAnyCertificate && this.udpThroughSocks5Enabled == settings_3707ec4543.udpThroughSocks5Enabled && this.fakeDnsEnabled == settings_3707ec4543.fakeDnsEnabled;
        }

        public int hashCode() {
            return (((((((((((((((this.proxyHost.hashCode() * 31) + Integer.hashCode(this.proxyPort)) * 31) + this.proxyMode.hashCode()) * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.filterDnsRequests)) * 31) + Boolean.hashCode(this.trustAnyCertificate)) * 31) + Boolean.hashCode(this.udpThroughSocks5Enabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled);
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("proxyHost", this.proxyHost);
            view.mo14002j("proxyPort", Integer.valueOf(this.proxyPort));
            view.mo13997e("proxyMode", this.proxyMode.name());
            view.mo13997e("username", this.username);
            view.mo13997e("password", this.password);
            view.mo14007o("filterDnsRequests", Boolean.valueOf(this.filterDnsRequests));
            view.mo14007o("trustAnyCertificate", Boolean.valueOf(this.trustAnyCertificate));
            view.mo14007o("udpThroughSocks5Enabled", Boolean.valueOf(this.udpThroughSocks5Enabled));
            view.mo14007o("fakeDnsEnabled", Boolean.valueOf(this.fakeDnsEnabled));
        }

        public String toString() {
            return "Settings_3707ec4543(proxyHost=" + this.proxyHost + ", proxyPort=" + this.proxyPort + ", proxyMode=" + this.proxyMode + ", username=" + this.username + ", password=" + this.password + ", filterDnsRequests=" + this.filterDnsRequests + ", trustAnyCertificate=" + this.trustAnyCertificate + ", udpThroughSocks5Enabled=" + this.udpThroughSocks5Enabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ")";
        }

        public Settings_3707ec4543(String proxyHost, int i10, OutboundProxyMode_N93_3707ec4543 proxyMode, String username, String password, boolean z9, boolean z10, boolean z11, boolean z12) {
            Intrinsics3.m34267g(proxyHost, "proxyHost");
            Intrinsics3.m34267g(proxyMode, "proxyMode");
            Intrinsics3.m34267g(username, "username");
            Intrinsics3.m34267g(password, "password");
            this.proxyHost = proxyHost;
            this.proxyPort = i10;
            this.proxyMode = proxyMode;
            this.username = username;
            this.password = password;
            this.filterDnsRequests = z9;
            this.trustAnyCertificate = z10;
            this.udpThroughSocks5Enabled = z11;
            this.fakeDnsEnabled = z12;
        }

        public /* synthetic */ Settings_3707ec4543(String str, int i10, OutboundProxyMode_N93_3707ec4543 outboundProxyMode_N93_3707ec4543, String str2, String str3, boolean z9, boolean z10, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? OutboundProxyMode_N93_3707ec4543.DIRECT : outboundProxyMode_N93_3707ec4543, (i11 & 8) != 0 ? "" : str2, (i11 & 16) == 0 ? str3 : "", (i11 & 32) != 0 ? true : z9, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? false : z11, (i11 & 256) == 0 ? z12 : false);
        }
    }

    public OutboundProxy_N93_3707ec4543(Integer num, String name, Settings_3707ec4543 settings, boolean z9) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(settings, "settings");
        this.id = num;
        this.name = name;
        this.settings = settings;
        this.orbotIntegration = z9;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutboundProxy_N93_3707ec4543)) {
            return false;
        }
        OutboundProxy_N93_3707ec4543 outboundProxy_N93_3707ec4543 = (OutboundProxy_N93_3707ec4543) other;
        return Intrinsics3.m34262b(this.id, outboundProxy_N93_3707ec4543.id) && Intrinsics3.m34262b(this.name, outboundProxy_N93_3707ec4543.name) && Intrinsics3.m34262b(this.settings, outboundProxy_N93_3707ec4543.settings) && this.orbotIntegration == outboundProxy_N93_3707ec4543.orbotIntegration;
    }

    public int hashCode() {
        Integer num = this.id;
        return ((((((num == null ? 0 : num.hashCode()) * 31) + this.name.hashCode()) * 31) + this.settings.hashCode()) * 31) + Boolean.hashCode(this.orbotIntegration);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", this.id);
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13995c("settings", this.settings);
        view.mo14007o("orbotIntegration", Boolean.valueOf(this.orbotIntegration));
    }

    public String toString() {
        return "OutboundProxy_N93_3707ec4543(id=" + this.id + ", name=" + this.name + ", settings=" + this.settings + ", orbotIntegration=" + this.orbotIntegration + ")";
    }
}
