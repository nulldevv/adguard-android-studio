package p019C0;

import androidx.core.app.FrameMetricsAggregator;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.OutboundProxyMode;
import java.util.Iterator;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C0.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u00013B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J:\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b(\u0010,R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00064"}, m19802d2 = {"LC0/c;", "La3/b;", "La3/a;", "", "id", "", Action.NAME_ATTRIBUTE, "LC0/c$a;", "settings", "", "orbotIntegration", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;LC0/c$a;Z)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", DateTokenConverter.CONVERTER_KEY, "(Lf3/a;)LC0/c;", "b", "(Ljava/lang/Integer;Ljava/lang/String;LC0/c$a;Z)LC0/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "f", "setName", "(Ljava/lang/String;)V", "j", "LC0/c$a;", "h", "()LC0/c$a;", "(LC0/c$a;)V", "k", "Z", "g", "()Z", "setOrbotIntegration", "(Z)V", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class OutboundProxy implements JsonSerializable2, JsonDeserializable<OutboundProxy> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Settings settings;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public boolean orbotIntegration;

    /* JADX INFO: renamed from: C0.c$a, reason: from toString */
    /* JADX INFO: compiled from: OutboundProxy.kt */
    @Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019Jj\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010.\u001a\u0004\b)\u0010/\"\u0004\b0\u00101R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010%\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010(R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010%\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010(R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b2\u0010:\"\u0004\b>\u0010<R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00108\u001a\u0004\b5\u0010:\"\u0004\b@\u0010<R\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00108\u001a\u0004\b$\u0010:\"\u0004\bB\u0010<¨\u0006C"}, m19802d2 = {"LC0/c$a;", "La3/b;", "La3/a;", "", "proxyHost", "", "proxyPort", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "proxyMode", "username", "password", "", "filterDnsRequests", "trustAnyCertificate", "udpThroughSocks5Enabled", "fakeDnsEnabled", "<init>", "(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", DateTokenConverter.CONVERTER_KEY, "(Lf3/a;)LC0/c$a;", "b", "(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZ)LC0/c$a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "h", "setProxyHost", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "setProxyPort", "(I)V", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "()Lcom/adguard/corelibs/network/OutboundProxyMode;", "setProxyMode", "(Lcom/adguard/corelibs/network/OutboundProxyMode;)V", "k", "m", "setUsername", "l", "g", "setPassword", "Z", "f", "()Z", "setFilterDnsRequests", "(Z)V", "n", "setTrustAnyCertificate", "o", "setUdpThroughSocks5Enabled", "p", "setFakeDnsEnabled", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: C0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutboundProxy.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7656a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ EnumEntries<OutboundProxyMode> f398a = EnumEntries2.m25252a(OutboundProxyMode.values());
        }

        public Settings() {
            this(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
        }

        /* JADX INFO: renamed from: b */
        public final Settings m507b(String proxyHost, int proxyPort, OutboundProxyMode proxyMode, String username, String password, boolean filterDnsRequests, boolean trustAnyCertificate, boolean udpThroughSocks5Enabled, boolean fakeDnsEnabled) {
            Intrinsics.m19859f(proxyHost, "proxyHost");
            Intrinsics.m19859f(proxyMode, "proxyMode");
            Intrinsics.m19859f(username, "username");
            Intrinsics.m19859f(password, "password");
            return new Settings(proxyHost, proxyPort, proxyMode, username, password, filterDnsRequests, trustAnyCertificate, udpThroughSocks5Enabled, fakeDnsEnabled);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Settings mo7a(DeserializedJsonView view) {
            OutboundProxyMode outboundProxyMode;
            OutboundProxyMode next;
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o("proxyHost");
            String str = strMo10221o == null ? "" : strMo10221o;
            Integer numMo10208b = view.mo10208b("proxyPort");
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
            String strMo10221o2 = view.mo10221o("username");
            String str2 = strMo10221o2 == null ? "" : strMo10221o2;
            String strMo10221o3 = view.mo10221o("password");
            String str3 = strMo10221o3 == null ? "" : strMo10221o3;
            Boolean boolMo10213g = view.mo10213g("filterDnsRequests");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : true;
            Boolean boolMo10213g2 = view.mo10213g("trustAnyCertificate");
            boolean zBooleanValue2 = boolMo10213g2 != null ? boolMo10213g2.booleanValue() : false;
            Boolean boolMo10213g3 = view.mo10213g("udpThroughSocks5Enabled");
            boolean zBooleanValue3 = boolMo10213g3 != null ? boolMo10213g3.booleanValue() : false;
            Boolean boolMo10213g4 = view.mo10213g("fakeDnsEnabled");
            boolean zBooleanValue4 = boolMo10213g4 != null ? boolMo10213g4.booleanValue() : false;
            String strMo10221o4 = view.mo10221o("proxyMode");
            if (strMo10221o4 != null) {
                Iterator<OutboundProxyMode> it = C7656a.f398a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.m19854a(next.name(), strMo10221o4));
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
            return Intrinsics.m19854a(this.proxyHost, settings.proxyHost) && this.proxyPort == settings.proxyPort && this.proxyMode == settings.proxyMode && Intrinsics.m19854a(this.username, settings.username) && Intrinsics.m19854a(this.password, settings.password) && this.filterDnsRequests == settings.filterDnsRequests && this.trustAnyCertificate == settings.trustAnyCertificate && this.udpThroughSocks5Enabled == settings.udpThroughSocks5Enabled && this.fakeDnsEnabled == settings.fakeDnsEnabled;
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

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("proxyHost", this.proxyHost);
            view.mo10241g("proxyPort", Integer.valueOf(this.proxyPort));
            view.mo10236b("proxyMode", this.proxyMode.name());
            view.mo10236b("username", this.username);
            view.mo10236b("password", this.password);
            view.mo10246l("filterDnsRequests", Boolean.valueOf(this.filterDnsRequests));
            view.mo10246l("trustAnyCertificate", Boolean.valueOf(this.trustAnyCertificate));
            view.mo10246l("udpThroughSocks5Enabled", Boolean.valueOf(this.udpThroughSocks5Enabled));
            view.mo10246l("fakeDnsEnabled", Boolean.valueOf(this.fakeDnsEnabled));
        }

        public String toString() {
            return "Settings(proxyHost=" + this.proxyHost + ", proxyPort=" + this.proxyPort + ", proxyMode=" + this.proxyMode + ", username=" + this.username + ", password=" + this.password + ", filterDnsRequests=" + this.filterDnsRequests + ", trustAnyCertificate=" + this.trustAnyCertificate + ", udpThroughSocks5Enabled=" + this.udpThroughSocks5Enabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ")";
        }

        public Settings(String proxyHost, int i9, OutboundProxyMode proxyMode, String username, String password, boolean z9, boolean z10, boolean z11, boolean z12) {
            Intrinsics.m19859f(proxyHost, "proxyHost");
            Intrinsics.m19859f(proxyMode, "proxyMode");
            Intrinsics.m19859f(username, "username");
            Intrinsics.m19859f(password, "password");
            this.proxyHost = proxyHost;
            this.proxyPort = i9;
            this.proxyMode = proxyMode;
            this.username = username;
            this.password = password;
            this.filterDnsRequests = z9;
            this.trustAnyCertificate = z10;
            this.udpThroughSocks5Enabled = z11;
            this.fakeDnsEnabled = z12;
        }

        public /* synthetic */ Settings(String str, int i9, OutboundProxyMode outboundProxyMode, String str2, String str3, boolean z9, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? OutboundProxyMode.DIRECT : outboundProxyMode, (i10 & 8) != 0 ? "" : str2, (i10 & 16) == 0 ? str3 : "", (i10 & 32) != 0 ? true : z9, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? false : z11, (i10 & 256) == 0 ? z12 : false);
        }
    }

    public OutboundProxy() {
        this(null, null, null, false, 15, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ OutboundProxy m497c(OutboundProxy outboundProxy, Integer num, String str, Settings settings, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            num = outboundProxy.id;
        }
        if ((i9 & 2) != 0) {
            str = outboundProxy.name;
        }
        if ((i9 & 4) != 0) {
            settings = outboundProxy.settings;
        }
        if ((i9 & 8) != 0) {
            z9 = outboundProxy.orbotIntegration;
        }
        return outboundProxy.m498b(num, str, settings, z9);
    }

    /* JADX INFO: renamed from: b */
    public final OutboundProxy m498b(Integer id, String name, Settings settings, boolean orbotIntegration) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(settings, "settings");
        return new OutboundProxy(id, name, settings, orbotIntegration);
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public OutboundProxy mo7a(DeserializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        Integer numMo10208b = view.mo10208b("id");
        String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
        if (strMo10221o == null) {
            strMo10221o = "";
        }
        Settings settings = (Settings) view.mo10222p("settings", new Settings(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null));
        if (settings == null) {
            settings = new Settings(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
        }
        Boolean boolMo10213g = view.mo10213g("orbotIntegration");
        return new OutboundProxy(numMo10208b, strMo10221o, settings, boolMo10213g != null ? boolMo10213g.booleanValue() : false);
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
        return Intrinsics.m19854a(this.id, outboundProxy.id) && Intrinsics.m19854a(this.name, outboundProxy.name) && Intrinsics.m19854a(this.settings, outboundProxy.settings) && this.orbotIntegration == outboundProxy.orbotIntegration;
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
    public final void m504i(Integer num) {
        this.id = num;
    }

    /* JADX INFO: renamed from: j */
    public final void m505j(Settings settings) {
        Intrinsics.m19859f(settings, "<set-?>");
        this.settings = settings;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g("id", this.id);
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10248n("settings", this.settings);
        view.mo10246l("orbotIntegration", Boolean.valueOf(this.orbotIntegration));
    }

    public String toString() {
        return "OutboundProxy(id=" + this.id + ", name=" + this.name + ", settings=" + this.settings + ", orbotIntegration=" + this.orbotIntegration + ")";
    }

    public OutboundProxy(Integer num, String name, Settings settings, boolean z9) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(settings, "settings");
        this.id = num;
        this.name = name;
        this.settings = settings;
        this.orbotIntegration = z9;
    }

    public /* synthetic */ OutboundProxy(Integer num, String str, Settings settings, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : num, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? new Settings(null, 0, null, null, null, false, false, false, false, FrameMetricsAggregator.EVERY_DURATION, null) : settings, (i9 & 8) != 0 ? false : z9);
    }
}
