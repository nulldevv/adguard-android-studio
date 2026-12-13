package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.dnslibs.proxy.DnsStamp;
import p016B6.InterfaceC0107a;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p197V7.StringsJVM;
import p263c4.RealTimeLiveData;
import p311g1.DnsFilterMeta;
import p311g1.DnsFilterWithMeta;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p469w.DnsFilteringManager;
import p494y4.OptionalHolder;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.v, reason: use source file name */
/* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0003\u001e\"(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m19802d2 = {"Lb2/v;", "Landroidx/lifecycle/ViewModel;", "Lw/b;", "dnsFilteringManager", "Lp2/M;", "threading", "<init>", "(Lw/b;Lp2/M;)V", "Lm6/E;", "j", "()V", IntegerTokenConverter.CONVERTER_KEY, "", "state", "l", "(Z)V", "enabled", "m", "k", "", "stamp", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Lb2/v$c;", "h", "()Lb2/v$c;", "scheme", "upstream", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Lw/b;", "Lc4/h;", "Lb2/v$b;", "b", "Lc4/h;", "g", "()Lc4/h;", "liveData", "Lp2/K;", "c", "Lp2/K;", "singleThread", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDnsProtectionViewModel extends ViewModel {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f8205e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvDnsProtectionViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> liveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.v$b, reason: from toString */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"Lb2/v$b;", "", "", "dnsProtectionEnabled", "basicDnsProtectionEnabled", "dnsUserRulesEnabled", "Lb2/v$c;", "selectedServer", "<init>", "(ZZZLb2/v$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/v$c;", "()Lb2/v$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean basicDnsProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean dnsUserRulesEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final c selectedServer;

        public Configuration(boolean z9, boolean z10, boolean z11, c selectedServer) {
            Intrinsics.m19859f(selectedServer, "selectedServer");
            this.dnsProtectionEnabled = z9;
            this.basicDnsProtectionEnabled = z10;
            this.dnsUserRulesEnabled = z11;
            this.selectedServer = selectedServer;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBasicDnsProtectionEnabled() {
            return this.basicDnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDnsUserRulesEnabled() {
            return this.dnsUserRulesEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getSelectedServer() {
            return this.selectedServer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.basicDnsProtectionEnabled == configuration.basicDnsProtectionEnabled && this.dnsUserRulesEnabled == configuration.dnsUserRulesEnabled && Intrinsics.m19854a(this.selectedServer, configuration.selectedServer);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.dnsProtectionEnabled) * 31) + Boolean.hashCode(this.basicDnsProtectionEnabled)) * 31) + Boolean.hashCode(this.dnsUserRulesEnabled)) * 31) + this.selectedServer.hashCode();
        }

        public String toString() {
            return "Configuration(dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", basicDnsProtectionEnabled=" + this.basicDnsProtectionEnabled + ", dnsUserRulesEnabled=" + this.dnsUserRulesEnabled + ", selectedServer=" + this.selectedServer + ")";
        }
    }

    /* JADX INFO: renamed from: b2.v$c */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lb2/v$c;", "", "a", "b", "c", "Lb2/v$c$a;", "Lb2/v$c$b;", "Lb2/v$c$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: b2.v$c$a */
        /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lb2/v$c$a;", "Lb2/v$c;", "LL2/b;", "server", "<init>", "(LL2/b;)V", "a", "LL2/b;", "()LL2/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            public a(DnsServer server) {
                Intrinsics.m19859f(server, "server");
                this.server = server;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DnsServer getServer() {
                return this.server;
            }
        }

        /* JADX INFO: renamed from: b2.v$c$b */
        /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lb2/v$c$b;", "Lb2/v$c;", "LL2/b;", "server", "LL2/a;", "dnsProvider", "<init>", "(LL2/b;LL2/a;)V", "a", "LL2/b;", "b", "()LL2/b;", "LL2/a;", "()LL2/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final DnsProvider dnsProvider;

            public b(DnsServer server, DnsProvider dnsProvider) {
                Intrinsics.m19859f(server, "server");
                Intrinsics.m19859f(dnsProvider, "dnsProvider");
                this.server = server;
                this.dnsProvider = dnsProvider;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DnsProvider getDnsProvider() {
                return this.dnsProvider;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final DnsServer getServer() {
                return this.server;
            }
        }

        /* JADX INFO: renamed from: b2.v$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/v$c$c;", "Lb2/v$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7767c implements c {

            /* JADX INFO: renamed from: a */
            public static final C7767c f8216a = new C7767c();

            public boolean equals(Object other) {
                return this == other || (other instanceof C7767c);
            }

            public int hashCode() {
                return 1969368792;
            }

            public String toString() {
                return "SystemServer";
            }
        }
    }

    /* JADX INFO: renamed from: b2.v$d */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ly4/b;", "", "a", "()Ly4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<OptionalHolder<String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8217e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDnsProtectionViewModel f8218i;

        /* JADX INFO: renamed from: b2.v$d$a */
        /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f8219a;

            static {
                int[] iArr = new int[DnsStamp.ProtoType.values().length];
                try {
                    iArr[DnsStamp.ProtoType.PLAIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DnsStamp.ProtoType.DNSCRYPT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DnsStamp.ProtoType.DOH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DnsStamp.ProtoType.TLS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DnsStamp.ProtoType.DOQ.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f8219a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, TvDnsProtectionViewModel tvDnsProtectionViewModel) {
            super(0);
            this.f8217e = str;
            this.f8218i = tvDnsProtectionViewModel;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<String> invoke() {
            Logger2 logger2 = TvDnsProtectionViewModel.f8205e;
            String serverAddr = this.f8217e;
            TvDnsProtectionViewModel tvDnsProtectionViewModel = this.f8218i;
            String str = null;
            try {
                DnsStamp dnsStamp = DnsStamp.parse(serverAddr);
                DnsStamp.ProtoType proto = dnsStamp != null ? dnsStamp.getProto() : null;
                int i9 = proto == null ? -1 : a.f8219a[proto.ordinal()];
                if (i9 == 1) {
                    serverAddr = dnsStamp.getServerAddr();
                } else if (i9 != 2) {
                    if (i9 == 3) {
                        serverAddr = tvDnsProtectionViewModel.m9943e("https://", dnsStamp.getProviderName() + dnsStamp.getPath());
                    } else if (i9 == 4) {
                        serverAddr = tvDnsProtectionViewModel.m9943e("tls://", dnsStamp.getProviderName());
                    } else {
                        if (i9 != 5) {
                            throw new IllegalArgumentException("Invalid proto type " + tvDnsProtectionViewModel);
                        }
                        serverAddr = tvDnsProtectionViewModel.m9943e("quic://", dnsStamp.getProviderName());
                    }
                }
                str = serverAddr;
            } catch (Throwable th) {
                logger2.error("Failed to parse SDNS stamp " + serverAddr, th);
            }
            return new OptionalHolder<>(str);
        }
    }

    /* JADX INFO: renamed from: b2.v$e */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDnsProtectionViewModel.this.m9942j();
        }
    }

    /* JADX INFO: renamed from: b2.v$f */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f8222i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f8222i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterWithMeta dnsFilterWithMetaMo25507u0 = TvDnsProtectionViewModel.this.dnsFilteringManager.mo25507u0(1);
            if (dnsFilterWithMetaMo25507u0 != null) {
                TvDnsProtectionViewModel tvDnsProtectionViewModel = TvDnsProtectionViewModel.this;
                tvDnsProtectionViewModel.dnsFilteringManager.mo25484F1(dnsFilterWithMetaMo25507u0, this.f8222i);
            }
        }
    }

    /* JADX INFO: renamed from: b2.v$g */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f8224i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f8224i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDnsProtectionViewModel.this.dnsFilteringManager.mo25495W0(this.f8224i);
        }
    }

    /* JADX INFO: renamed from: b2.v$h */
    /* JADX INFO: compiled from: TvDnsProtectionViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f8226i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9) {
            super(0);
            this.f8226i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDnsProtectionViewModel.this.dnsFilteringManager.mo25494U(this.f8226i);
        }
    }

    public TvDnsProtectionViewModel(DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-dns-protection-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m9942j() {
        DnsFilterMeta meta;
        c cVarM9946h = m9946h();
        DnsFilterWithMeta dnsFilterWithMetaMo25507u0 = this.dnsFilteringManager.mo25507u0(1);
        this.liveData.postValue(new Configuration(this.dnsFilteringManager.mo25492R(), (dnsFilterWithMetaMo25507u0 == null || (meta = dnsFilterWithMetaMo25507u0.getMeta()) == null || !meta.getEnabled()) ? false : true, this.dnsFilteringManager.mo25498d(), cVarM9946h));
    }

    /* JADX INFO: renamed from: e */
    public final String m9943e(String scheme, String upstream) {
        if (scheme == null) {
            throw new IllegalArgumentException("Proto is empty");
        }
        if (upstream == null) {
            throw new IllegalArgumentException("Upstream is empty");
        }
        if (StringsJVM.m7134K(upstream, scheme, false, 2, null)) {
            return upstream;
        }
        return scheme + upstream;
    }

    /* JADX INFO: renamed from: f */
    public final String m9944f(String stamp) {
        Intrinsics.m19859f(stamp, "stamp");
        return (String) ((OptionalHolder) this.singleThread.mo22968b(new d(stamp, this))).m26196a();
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<Configuration> m9945g() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: h */
    public final c m9946h() {
        DnsServer dnsServerMo25499g1 = this.dnsFilteringManager.mo25499g1();
        if (dnsServerMo25499g1 == null) {
            return c.C7767c.f8216a;
        }
        if (this.dnsFilteringManager.mo25493R0(dnsServerMo25499g1)) {
            return new c.a(dnsServerMo25499g1);
        }
        DnsProvider dnsProviderMo25500i1 = this.dnsFilteringManager.mo25500i1(dnsServerMo25499g1);
        return dnsProviderMo25500i1 == null ? new c.a(dnsServerMo25499g1) : new c.b(dnsServerMo25499g1, dnsProviderMo25500i1);
    }

    /* JADX INFO: renamed from: i */
    public final void m9947i() {
        this.singleThread.mo22949a(new e());
    }

    /* JADX INFO: renamed from: k */
    public final void m9948k(boolean enabled) {
        this.singleThread.mo22949a(new f(enabled));
    }

    /* JADX INFO: renamed from: l */
    public final void m9949l(boolean state) {
        this.singleThread.mo22949a(new g(state));
    }

    /* JADX INFO: renamed from: m */
    public final void m9950m(boolean enabled) {
        this.singleThread.mo22949a(new h(enabled));
    }
}
