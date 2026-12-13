package p113L2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p084I3.DnsServer;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L2.b, reason: use source file name */
/* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001*B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J+\u0010#\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b#\u0010\u001bJ?\u0010&\u001a\u00020\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.R#\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000/8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00109R$\u0010?\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010>¨\u0006@"}, m34209d2 = {"LL2/b;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "f", "(Lw3/e;)V", "onCleared", "()V", "", "serverId", "", "serverName", "serverUpstream", "g", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "LI3/b;", "server", DateTokenConverter.CONVERTER_KEY, "(LI3/b;)V", "id", "j", "(I)V", "k", "Lw3/c;", "privateDnsConflict", "h", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lw3/c;)V", "a", "Ly/c;", "b", "Lw3/f;", "c", "LY0/c;", "Lm3/e;", "Lg5/l;", "LC5/b;", "LL2/b$b;", "e", "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsCustomServerDetailsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: L2.b$a */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, DnsCustomServerDetailsViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7528b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsCustomServerDetailsViewModel) this.receiver).m7520f(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m7528b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.b$b */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"LL2/b$b;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LL2/b$b$a;", "LL2/b$b$b;", "LL2/b$b$c;", "LL2/b$b$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: L2.b$b$a */
        /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u000e\u0010\u001bR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"LL2/b$b$a;", "LL2/b$b;", "", "serverId", "", "serverName", "", "serverUpstreams", "", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "<init>", "(ILjava/lang/String;Ljava/util/List;ZZZ)V", "a", "I", DateTokenConverter.CONVERTER_KEY, "()I", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int serverId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final String serverName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final List<String> serverUpstreams;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean dnsProtectionEnabled;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public final boolean manualProxyEnabled;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final boolean privateDnsEnabled;

            public a(int i10, String str, List<String> list, boolean z9, boolean z10, boolean z11) {
                this.serverId = i10;
                this.serverName = str;
                this.serverUpstreams = list;
                this.dnsProtectionEnabled = z9;
                this.manualProxyEnabled = z10;
                this.privateDnsEnabled = z11;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getDnsProtectionEnabled() {
                return this.dnsProtectionEnabled;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getManualProxyEnabled() {
                return this.manualProxyEnabled;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getPrivateDnsEnabled() {
                return this.privateDnsEnabled;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getServerId() {
                return this.serverId;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getServerName() {
                return this.serverName;
            }

            /* JADX INFO: renamed from: f */
            public final List<String> m7534f() {
                return this.serverUpstreams;
            }
        }

        /* JADX INFO: renamed from: L2.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LL2/b$b$b;", "LL2/b$b;", "LI3/b;", "server", "", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "<init>", "(LI3/b;ZZZ)V", "a", "LI3/b;", DateTokenConverter.CONVERTER_KEY, "()LI3/b;", "b", "Z", "()Z", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10952b implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final boolean dnsProtectionEnabled;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final boolean manualProxyEnabled;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean privateDnsEnabled;

            public C10952b(DnsServer server, boolean z9, boolean z10, boolean z11) {
                Intrinsics3.m34267g(server, "server");
                this.server = server;
                this.dnsProtectionEnabled = z9;
                this.manualProxyEnabled = z10;
                this.privateDnsEnabled = z11;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getDnsProtectionEnabled() {
                return this.dnsProtectionEnabled;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getManualProxyEnabled() {
                return this.manualProxyEnabled;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getPrivateDnsEnabled() {
                return this.privateDnsEnabled;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final DnsServer getServer() {
                return this.server;
            }
        }

        /* JADX INFO: renamed from: L2.b$b$c */
        /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LL2/b$b$c;", "LL2/b$b;", "LI3/b;", "server", "<init>", "(LI3/b;)V", "a", "LI3/b;", "getServer", "()LI3/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            public c(DnsServer server) {
                Intrinsics3.m34267g(server, "server");
                this.server = server;
            }
        }

        /* JADX INFO: renamed from: L2.b$b$d */
        /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LL2/b$b$d;", "LL2/b$b;", "LI3/b;", "server", "<init>", "(LI3/b;)V", "a", "LI3/b;", "getServer", "()LI3/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            public d(DnsServer server) {
                Intrinsics3.m34267g(server, "server");
                this.server = server;
            }
        }
    }

    /* JADX INFO: renamed from: L2.b$c */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f6477i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DnsServer dnsServer) {
            super(0);
            this.f6477i = dnsServer;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServer dnsServerMo40129r8 = DnsCustomServerDetailsViewModel.this.dnsFilteringManager.mo40129r8(this.f6477i);
            DnsCustomServerDetailsViewModel.this.configurationHolder.m1367e(dnsServerMo40129r8 != null ? new b.d(dnsServerMo40129r8) : new b.c(this.f6477i));
            DnsCustomServerDetailsViewModel.this.m7523e().postValue(DnsCustomServerDetailsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: L2.b$d */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f6479i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f6479i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsViewModel.m7521i(DnsCustomServerDetailsViewModel.this, null, null, null, this.f6479i.getConflict(), 7, null);
        }
    }

    /* JADX INFO: renamed from: L2.b$e */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f6481i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f6482j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f6483k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Integer num, String str, String str2) {
            super(0);
            this.f6481i = num;
            this.f6482j = str;
            this.f6483k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsViewModel.m7521i(DnsCustomServerDetailsViewModel.this, this.f6481i, this.f6482j, this.f6483k, null, 8, null);
        }
    }

    /* JADX INFO: renamed from: L2.b$f */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f6485i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(0);
            this.f6485i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsViewModel.this.dnsFilteringManager.mo40118n8(this.f6485i);
        }
    }

    /* JADX INFO: renamed from: L2.b$g */
    /* JADX INFO: compiled from: DnsCustomServerDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f6487i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f6488j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f6489k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Integer num, String str, String str2) {
            super(0);
            this.f6487i = num;
            this.f6488j = str;
            this.f6489k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsViewModel.this.dnsFilteringManager.mo40053L6(true);
            DnsCustomServerDetailsViewModel.m7521i(DnsCustomServerDetailsViewModel.this, this.f6487i, this.f6488j, this.f6489k, null, 8, null);
        }
    }

    public DnsCustomServerDetailsViewModel(DnsFilteringManager dnsFilteringManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("dns-custom-server-details-vm");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m7520f(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new d(event));
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m7521i(DnsCustomServerDetailsViewModel dnsCustomServerDetailsViewModel, Integer num, String str, String str2, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            privateDnsConflict = null;
        }
        dnsCustomServerDetailsViewModel.m7525h(num, str, str2, privateDnsConflict);
    }

    /* JADX INFO: renamed from: d */
    public final void m7522d(DnsServer server) {
        Intrinsics3.m34267g(server, "server");
        this.singleThread.mo34931d(new c(server));
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<OptionalHolder<b>> m7523e() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m7524g(Integer serverId, String serverName, String serverUpstream) {
        this.singleThread.mo34931d(new e(serverId, serverName, serverUpstream));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX INFO: renamed from: h */
    public final void m7525h(Integer serverId, String serverName, String serverUpstream, PrivateDnsConflict privateDnsConflict) {
        boolean z9;
        List listM28616e;
        b aVar;
        boolean z10 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        if (privateDnsConflict == null) {
            privateDnsConflict = PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null);
        }
        if (privateDnsConflict instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else {
            if (!(privateDnsConflict instanceof PrivateDnsConflict.Detected)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = true;
        }
        if (serverId != null) {
            DnsServer dnsServerMo40066R3 = this.dnsFilteringManager.mo40066R3(serverId.intValue());
            if (dnsServerMo40066R3 != null) {
                aVar = new b.C10952b(dnsServerMo40066R3, zMo40089d2, z10, z9);
            } else {
                if (serverUpstream != null) {
                    listM28616e = CollectionsJVM.m28616e(serverUpstream);
                } else {
                    listM28616e = null;
                }
                aVar = new b.a(0, serverName, listM28616e, zMo40089d2, z10, z9);
            }
        } else {
            if (serverUpstream != null) {
                listM28616e = CollectionsJVM.m28616e(serverUpstream);
            } else {
                listM28616e = null;
            }
            aVar = new b.a(0, serverName, listM28616e, zMo40089d2, z10, z9);
        }
        this.configurationHolder.m1367e(aVar);
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: j */
    public final void m7526j(int id) {
        WorkExecutor2.m34992a(this.singleThread, new f(id)).m35048c();
    }

    /* JADX INFO: renamed from: k */
    public final void m7527k(Integer serverId, String serverName, String serverUpstream) {
        this.singleThread.mo34931d(new g(serverId, serverName, serverUpstream));
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }
}
