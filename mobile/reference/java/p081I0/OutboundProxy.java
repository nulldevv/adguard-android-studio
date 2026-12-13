package p081I0;

import androidx.core.app.FrameMetricsAggregator;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.OutboundProxyMode;
import java.util.Iterator;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I0.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u00012B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J:\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b-\u00101¨\u00063"}, m34209d2 = {"LI0/c;", "LX3/b;", "LX3/a;", "", "id", "", Action.NAME_ATTRIBUTE, "LI0/c$a;", "settings", "", "orbotIntegration", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;Z)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", DateTokenConverter.CONVERTER_KEY, "(Lc4/a;)LI0/c;", "b", "(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;Z)LI0/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "f", "j", "(Ljava/lang/String;)V", "LI0/c$a;", "h", "()LI0/c$a;", "l", "(LI0/c$a;)V", "k", "Z", "g", "()Z", "(Z)V", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class OutboundProxy implements JsonSerializable2, JsonDeserializable<OutboundProxy> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Settings settings;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public boolean orbotIntegration;

    /* JADX INFO: renamed from: I0.c$a, reason: from toString */
    /* JADX INFO: compiled from: OutboundProxy.kt */
    @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019Jj\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010.\u001a\u0004\b)\u0010/\"\u0004\b0\u00101R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010%\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010(R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010%\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010(R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b2\u0010:\"\u0004\b>\u0010<R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00108\u001a\u0004\b5\u0010:\"\u0004\b?\u0010<R\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b$\u0010:\"\u0004\b=\u0010<¨\u0006@"}, m34209d2 = {"LI0/c$a;", "LX3/b;", "LX3/a;", "", "proxyHost", "", "proxyPort", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "proxyMode", "username", "password", "", "filterDnsRequests", "trustAnyCertificate", "udpThroughSocks5Enabled", "fakeDnsEnabled", "<init>", "(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", DateTokenConverter.CONVERTER_KEY, "(Lc4/a;)LI0/c$a;", "b", "(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZ)LI0/c$a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "h", "q", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "s", "(I)V", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "()Lcom/adguard/corelibs/network/OutboundProxyMode;", "r", "(Lcom/adguard/corelibs/network/OutboundProxyMode;)V", "k", "m", "v", "l", "g", "p", "Z", "f", "()Z", "o", "(Z)V", "n", "t", "u", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Settings implements JsonSerializable2, JsonDeserializable<Settings> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public String proxyHost;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public int proxyPort;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public OutboundProxyMode proxyMode;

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

        /* JADX INFO: renamed from: I0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutboundProxy.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C10901a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ EnumEntries<OutboundProxyMode> f3419a = EnumEntries2.m35125a(OutboundProxyMode.values());
        }

        public Settings() {
            this(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
        }

        /* JADX INFO: renamed from: b */
        public final Settings m4541b(String proxyHost, int proxyPort, OutboundProxyMode proxyMode, String username, String password, boolean filterDnsRequests, boolean trustAnyCertificate, boolean udpThroughSocks5Enabled, boolean fakeDnsEnabled) {
            Intrinsics3.m34267g(proxyHost, "proxyHost");
            Intrinsics3.m34267g(proxyMode, "proxyMode");
            Intrinsics3.m34267g(username, "username");
            Intrinsics3.m34267g(password, "password");
            return new Settings(proxyHost, proxyPort, proxyMode, username, password, filterDnsRequests, trustAnyCertificate, udpThroughSocks5Enabled, fakeDnsEnabled);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Settings mo0a(DeserializedJsonView view) {
            OutboundProxyMode outboundProxyMode;
            OutboundProxyMode next;
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("proxyHost");
            String str = strMo13978p == null ? "" : strMo13978p;
            Integer numMo13964b = view.mo13964b("proxyPort");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            String strMo13978p2 = view.mo13978p("username");
            String str2 = strMo13978p2 == null ? "" : strMo13978p2;
            String strMo13978p3 = view.mo13978p("password");
            String str3 = strMo13978p3 == null ? "" : strMo13978p3;
            Boolean boolMo13969g = view.mo13969g("filterDnsRequests");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : true;
            Boolean boolMo13969g2 = view.mo13969g("trustAnyCertificate");
            boolean zBooleanValue2 = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false;
            Boolean boolMo13969g3 = view.mo13969g("udpThroughSocks5Enabled");
            boolean zBooleanValue3 = boolMo13969g3 != null ? boolMo13969g3.booleanValue() : false;
            Boolean boolMo13969g4 = view.mo13969g("fakeDnsEnabled");
            boolean zBooleanValue4 = boolMo13969g4 != null ? boolMo13969g4.booleanValue() : false;
            String strMo13978p4 = view.mo13978p("proxyMode");
            if (strMo13978p4 != null) {
                Iterator<OutboundProxyMode> it = C10901a.f3419a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics3.m34262b(next.name(), strMo13978p4));
                OutboundProxyMode outboundProxyMode2 = next;
                if (outboundProxyMode2 == null) {
                    outboundProxyMode = OutboundProxyMode.DIRECT;
                } else {
                    outboundProxyMode = outboundProxyMode2;
                }
            } else {
                outboundProxyMode = OutboundProxyMode.DIRECT;
            }
            return new Settings(str, iIntValue, outboundProxyMode, str2, str3, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFakeDnsEnabled() {
            return this.fakeDnsEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Settings)) {
                return false;
            }
            Settings settings = (Settings) other;
            return Intrinsics3.m34262b(this.proxyHost, settings.proxyHost) && this.proxyPort == settings.proxyPort && this.proxyMode == settings.proxyMode && Intrinsics3.m34262b(this.username, settings.username) && Intrinsics3.m34262b(this.password, settings.password) && this.filterDnsRequests == settings.filterDnsRequests && this.trustAnyCertificate == settings.trustAnyCertificate && this.udpThroughSocks5Enabled == settings.udpThroughSocks5Enabled && this.fakeDnsEnabled == settings.fakeDnsEnabled;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getFilterDnsRequests() {
            return this.filterDnsRequests;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getProxyHost() {
            return this.proxyHost;
        }

        public int hashCode() {
            return (((((((((((((((this.proxyHost.hashCode() * 31) + Integer.hashCode(this.proxyPort)) * 31) + this.proxyMode.hashCode()) * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.filterDnsRequests)) * 31) + Boolean.hashCode(this.trustAnyCertificate)) * 31) + Boolean.hashCode(this.udpThroughSocks5Enabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final OutboundProxyMode getProxyMode() {
            return this.proxyMode;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getProxyPort() {
            return this.proxyPort;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getTrustAnyCertificate() {
            return this.trustAnyCertificate;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getUdpThroughSocks5Enabled() {
            return this.udpThroughSocks5Enabled;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: n */
        public final void m4552n(boolean z9) {
            this.fakeDnsEnabled = z9;
        }

        /* JADX INFO: renamed from: o */
        public final void m4553o(boolean z9) {
            this.filterDnsRequests = z9;
        }

        /* JADX INFO: renamed from: p */
        public final void m4554p(String str) {
            Intrinsics3.m34267g(str, "<set-?>");
            this.password = str;
        }

        /* JADX INFO: renamed from: q */
        public final void m4555q(String str) {
            Intrinsics3.m34267g(str, "<set-?>");
            this.proxyHost = str;
        }

        /* JADX INFO: renamed from: r */
        public final void m4556r(OutboundProxyMode outboundProxyMode) {
            Intrinsics3.m34267g(outboundProxyMode, "<set-?>");
            this.proxyMode = outboundProxyMode;
        }

        /* JADX INFO: renamed from: s */
        public final void m4557s(int i10) {
            this.proxyPort = i10;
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

        /* JADX INFO: renamed from: t */
        public final void m4558t(boolean z9) {
            this.trustAnyCertificate = z9;
        }

        public String toString() {
            return "Settings(proxyHost=" + this.proxyHost + ", proxyPort=" + this.proxyPort + ", proxyMode=" + this.proxyMode + ", username=" + this.username + ", password=" + this.password + ", filterDnsRequests=" + this.filterDnsRequests + ", trustAnyCertificate=" + this.trustAnyCertificate + ", udpThroughSocks5Enabled=" + this.udpThroughSocks5Enabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ")";
        }

        /* JADX INFO: renamed from: u */
        public final void m4559u(boolean z9) {
            this.udpThroughSocks5Enabled = z9;
        }

        /* JADX INFO: renamed from: v */
        public final void m4560v(String str) {
            Intrinsics3.m34267g(str, "<set-?>");
            this.username = str;
        }

        public Settings(String proxyHost, int i10, OutboundProxyMode proxyMode, String username, String password, boolean z9, boolean z10, boolean z11, boolean z12) {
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

        public /* synthetic */ Settings(String str, int i10, OutboundProxyMode outboundProxyMode, String str2, String str3, boolean z9, boolean z10, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? OutboundProxyMode.DIRECT : outboundProxyMode, (i11 & 8) != 0 ? "" : str2, (i11 & 16) == 0 ? str3 : "", (i11 & 32) != 0 ? true : z9, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? false : z11, (i11 & 256) == 0 ? z12 : false);
        }
    }

    public OutboundProxy() {
        this(null, null, null, false, 15, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ OutboundProxy m4529c(OutboundProxy outboundProxy, Integer num, String str, Settings settings, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = outboundProxy.id;
        }
        if ((i10 & 2) != 0) {
            str = outboundProxy.name;
        }
        if ((i10 & 4) != 0) {
            settings = outboundProxy.settings;
        }
        if ((i10 & 8) != 0) {
            z9 = outboundProxy.orbotIntegration;
        }
        return outboundProxy.m4530b(num, str, settings, z9);
    }

    /* JADX INFO: renamed from: b */
    public final OutboundProxy m4530b(Integer id, String name, Settings settings, boolean orbotIntegration) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(settings, "settings");
        return new OutboundProxy(id, name, settings, orbotIntegration);
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public OutboundProxy mo0a(DeserializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        Integer numMo13964b = view.mo13964b("id");
        String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
        if (strMo13978p == null) {
            strMo13978p = "";
        }
        Settings settings = (Settings) view.mo13979q("settings", new Settings(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null));
        if (settings == null) {
            settings = new Settings(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
        }
        Boolean boolMo13969g = view.mo13969g("orbotIntegration");
        return new OutboundProxy(numMo13964b, strMo13978p, settings, boolMo13969g != null ? boolMo13969g.booleanValue() : false);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutboundProxy)) {
            return false;
        }
        OutboundProxy outboundProxy = (OutboundProxy) other;
        return Intrinsics3.m34262b(this.id, outboundProxy.id) && Intrinsics3.m34262b(this.name, outboundProxy.name) && Intrinsics3.m34262b(this.settings, outboundProxy.settings) && this.orbotIntegration == outboundProxy.orbotIntegration;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getOrbotIntegration() {
        return this.orbotIntegration;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Settings getSettings() {
        return this.settings;
    }

    public int hashCode() {
        Integer num = this.id;
        return ((((((num == null ? 0 : num.hashCode()) * 31) + this.name.hashCode()) * 31) + this.settings.hashCode()) * 31) + Boolean.hashCode(this.orbotIntegration);
    }

    /* JADX INFO: renamed from: i */
    public final void m4536i(Integer num) {
        this.id = num;
    }

    /* JADX INFO: renamed from: j */
    public final void m4537j(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.name = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m4538k(boolean z9) {
        this.orbotIntegration = z9;
    }

    /* JADX INFO: renamed from: l */
    public final void m4539l(Settings settings) {
        Intrinsics3.m34267g(settings, "<set-?>");
        this.settings = settings;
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
        return "OutboundProxy(id=" + this.id + ", name=" + this.name + ", settings=" + this.settings + ", orbotIntegration=" + this.orbotIntegration + ")";
    }

    public OutboundProxy(Integer num, String name, Settings settings, boolean z9) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(settings, "settings");
        this.id = num;
        this.name = name;
        this.settings = settings;
        this.orbotIntegration = z9;
    }

    public /* synthetic */ OutboundProxy(Integer num, String str, Settings settings, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? new Settings(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null) : settings, (i10 & 8) != 0 ? false : z9);
    }
}
