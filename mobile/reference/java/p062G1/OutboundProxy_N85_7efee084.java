package p062G1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G1.q, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxy_N85_7efee084.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u0000 02\u00020\u0001:\u000212B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m34209d2 = {"LG1/q;", "LX3/b;", "", "id", "", Action.NAME_ATTRIBUTE, "LG1/q$b;", "settings", "", "orbotIntegration", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;LG1/q$b;Z)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "j", "LG1/q$b;", "getSettings", "()LG1/q$b;", "setSettings", "(LG1/q$b;)V", "k", "Z", "getOrbotIntegration", "()Z", "setOrbotIntegration", "(Z)V", "l", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class OutboundProxy_N85_7efee084 implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Settings_7efee084 settings;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public boolean orbotIntegration;

    /* JADX INFO: renamed from: G1.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OutboundProxy_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LG1/q$a;", "LX3/a;", "LG1/q;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LG1/q;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<OutboundProxy_N85_7efee084> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutboundProxy_N85_7efee084 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            Settings_7efee084 settings_7efee084 = (Settings_7efee084) view.mo13979q("settings", Settings_7efee084.INSTANCE);
            if (settings_7efee084 == null) {
                settings_7efee084 = new Settings_7efee084(null, 0, null, null, null, false, false, false, 255, null);
            }
            Boolean boolMo13969g = view.mo13969g("orbotIntegration");
            return new OutboundProxy_N85_7efee084(numMo13964b, strMo13978p, settings_7efee084, boolMo13969g != null ? boolMo13969g.booleanValue() : false);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G1.q$b, reason: from toString */
    /* JADX INFO: compiled from: OutboundProxy_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b(\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001@BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010!R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010!R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108R\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00104\u001a\u0004\b=\u00106\"\u0004\b>\u00108¨\u0006A"}, m34209d2 = {"LG1/q$b;", "LX3/b;", "", "proxyHost", "", "proxyPort", "LG1/p;", "proxyMode", "username", "password", "", "filterDnsRequests", "trustAnyCertificate", "udpThroughSocks5Enabled", "<init>", "(Ljava/lang/String;ILG1/p;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "getProxyHost", "setProxyHost", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "I", "getProxyPort", "setProxyPort", "(I)V", "j", "LG1/p;", "getProxyMode", "()LG1/p;", "setProxyMode", "(LG1/p;)V", "k", "getUsername", "setUsername", "l", "getPassword", "setPassword", "m", "Z", "getFilterDnsRequests", "()Z", "setFilterDnsRequests", "(Z)V", "n", "getTrustAnyCertificate", "setTrustAnyCertificate", "o", "getUdpThroughSocks5Enabled", "setUdpThroughSocks5Enabled", "p", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Settings_7efee084 implements JsonSerializable2 {

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public String proxyHost;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public int proxyPort;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public OutboundProxyMode_N85_7efee084 proxyMode;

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

        /* JADX INFO: renamed from: G1.q$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: OutboundProxy_N85_7efee084.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LG1/q$b$a;", "LX3/a;", "LG1/q$b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LG1/q$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<Settings_7efee084> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Settings_7efee084 mo0a(DeserializedJsonView view) {
                OutboundProxyMode_N85_7efee084 outboundProxyMode_N85_7efee084ValueOf;
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("proxyHost");
                String str = strMo13978p == null ? "" : strMo13978p;
                Integer numMo13964b = view.mo13964b("proxyPort");
                int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
                String strMo13978p2 = view.mo13978p("proxyMode");
                if (strMo13978p2 == null || (outboundProxyMode_N85_7efee084ValueOf = OutboundProxyMode_N85_7efee084.valueOf(strMo13978p2)) == null) {
                    outboundProxyMode_N85_7efee084ValueOf = OutboundProxyMode_N85_7efee084.DIRECT;
                }
                OutboundProxyMode_N85_7efee084 outboundProxyMode_N85_7efee084 = outboundProxyMode_N85_7efee084ValueOf;
                String strMo13978p3 = view.mo13978p("username");
                String str2 = strMo13978p3 == null ? "" : strMo13978p3;
                String strMo13978p4 = view.mo13978p("password");
                String str3 = strMo13978p4 == null ? "" : strMo13978p4;
                Boolean boolMo13969g = view.mo13969g("filterDnsRequests");
                boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : true;
                Boolean boolMo13969g2 = view.mo13969g("trustAnyCertificate");
                boolean zBooleanValue2 = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false;
                Boolean boolMo13969g3 = view.mo13969g("udpThroughSocks5Enabled");
                return new Settings_7efee084(str, iIntValue, outboundProxyMode_N85_7efee084, str2, str3, zBooleanValue, zBooleanValue2, boolMo13969g3 != null ? boolMo13969g3.booleanValue() : false);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public Settings_7efee084() {
            this(null, 0, null, null, null, false, false, false, 255, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Settings_7efee084)) {
                return false;
            }
            Settings_7efee084 settings_7efee084 = (Settings_7efee084) other;
            return Intrinsics3.m34262b(this.proxyHost, settings_7efee084.proxyHost) && this.proxyPort == settings_7efee084.proxyPort && this.proxyMode == settings_7efee084.proxyMode && Intrinsics3.m34262b(this.username, settings_7efee084.username) && Intrinsics3.m34262b(this.password, settings_7efee084.password) && this.filterDnsRequests == settings_7efee084.filterDnsRequests && this.trustAnyCertificate == settings_7efee084.trustAnyCertificate && this.udpThroughSocks5Enabled == settings_7efee084.udpThroughSocks5Enabled;
        }

        public int hashCode() {
            return (((((((((((((this.proxyHost.hashCode() * 31) + Integer.hashCode(this.proxyPort)) * 31) + this.proxyMode.hashCode()) * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.filterDnsRequests)) * 31) + Boolean.hashCode(this.trustAnyCertificate)) * 31) + Boolean.hashCode(this.udpThroughSocks5Enabled);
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
        }

        public String toString() {
            return "Settings_7efee084(proxyHost=" + this.proxyHost + ", proxyPort=" + this.proxyPort + ", proxyMode=" + this.proxyMode + ", username=" + this.username + ", password=" + this.password + ", filterDnsRequests=" + this.filterDnsRequests + ", trustAnyCertificate=" + this.trustAnyCertificate + ", udpThroughSocks5Enabled=" + this.udpThroughSocks5Enabled + ")";
        }

        public Settings_7efee084(String proxyHost, int i10, OutboundProxyMode_N85_7efee084 proxyMode, String username, String password, boolean z9, boolean z10, boolean z11) {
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
        }

        public /* synthetic */ Settings_7efee084(String str, int i10, OutboundProxyMode_N85_7efee084 outboundProxyMode_N85_7efee084, String str2, String str3, boolean z9, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? OutboundProxyMode_N85_7efee084.DIRECT : outboundProxyMode_N85_7efee084, (i11 & 8) != 0 ? "" : str2, (i11 & 16) == 0 ? str3 : "", (i11 & 32) != 0 ? true : z9, (i11 & 64) != 0 ? false : z10, (i11 & 128) == 0 ? z11 : false);
        }
    }

    public OutboundProxy_N85_7efee084(Integer num, String name, Settings_7efee084 settings, boolean z9) {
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
        if (!(other instanceof OutboundProxy_N85_7efee084)) {
            return false;
        }
        OutboundProxy_N85_7efee084 outboundProxy_N85_7efee084 = (OutboundProxy_N85_7efee084) other;
        return Intrinsics3.m34262b(this.id, outboundProxy_N85_7efee084.id) && Intrinsics3.m34262b(this.name, outboundProxy_N85_7efee084.name) && Intrinsics3.m34262b(this.settings, outboundProxy_N85_7efee084.settings) && this.orbotIntegration == outboundProxy_N85_7efee084.orbotIntegration;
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
        return "OutboundProxy_N85_7efee084(id=" + this.id + ", name=" + this.name + ", settings=" + this.settings + ", orbotIntegration=" + this.orbotIntegration + ")";
    }
}
