package p251b2;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p093K2.DnsServersManager;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p102L2.FeaturedDnsServer;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p432s2.Subscription2;
import p469w.DnsFilteringManager;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.o, reason: use source file name */
/* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0004$&+0B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010;R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010@¨\u0006B"}, m19802d2 = {"Lb2/o;", "Landroidx/lifecycle/ViewModel;", "Lw/b;", "dnsFilteringManager", "LK2/d;", "dnsServersManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lw/b;LK2/d;Lp2/e;Lp2/M;)V", "Lm6/E;", "k", "()V", "onCleared", "j", "LL2/a;", "provider", "l", "(LL2/a;)V", "n", "LL2/b;", "server", "m", "(LL2/b;)V", "Lb2/h$b;", NotificationCompat.CATEGORY_EVENT, IntegerTokenConverter.CONVERTER_KEY, "(Lb2/h$b;)V", "selectedServer", "", "g", "(LL2/a;LL2/b;)Z", "a", "Lw/b;", "b", "LK2/d;", "c", "Lp2/e;", "Lc4/h;", "Ly4/b;", "Lb2/o$c;", DateTokenConverter.CONVERTER_KEY, "Lc4/h;", "h", "()Lc4/h;", "configurationLiveData", "e", "Ly4/b;", "configurationHolder", "Lp2/K;", "f", "Lp2/K;", "singleThread", "", "", "Ljava/util/List;", "adGuardDnsProvidersIds", "LL2/b;", "newCustomDnsServer", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogDnsServersListViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsServersManager dnsServersManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List<Integer> adGuardDnsProvidersIds;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DnsServer newCustomDnsServer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: b2.o$a */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<TvDialogAddCustomServerViewModel.b, Unit> {
        public a(Object obj) {
            super(1, obj, TvDialogDnsServersListViewModel.class, "onNewCustomDnsServerAddedEvent", "onNewCustomDnsServerAddedEvent(Lcom/adguard/android/ui/viewmodel/tv/TvDialogAddCustomServerViewModel$NewCustomDnsServerAddedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogAddCustomServerViewModel.b bVar) {
            m9850t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m9850t(TvDialogAddCustomServerViewModel.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvDialogDnsServersListViewModel) this.receiver).m9845i(p9);
        }
    }

    /* JADX INFO: renamed from: b2.o$b, reason: from toString */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lb2/o$b;", "", "", "selected", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class AutomaticDnsServerItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean selected;

        public AutomaticDnsServerItem(boolean z9) {
            this.selected = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AutomaticDnsServerItem) && this.selected == ((AutomaticDnsServerItem) other).selected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.selected);
        }

        public String toString() {
            return "AutomaticDnsServerItem(selected=" + this.selected + ")";
        }
    }

    /* JADX INFO: renamed from: b2.o$c, reason: from toString */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b!\u0010$¨\u0006&"}, m19802d2 = {"Lb2/o$c;", "", "Lb2/o$b;", "automaticDnsServerItem", "", "Lb2/o$e;", "adGuardProviders", "popularProviders", "Lb2/o$d;", "customServers", "LL2/b;", "selectedServer", "newCustomDnsServer", "<init>", "(Lb2/o$b;Ljava/util/List;Ljava/util/List;Ljava/util/List;LL2/b;LL2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lb2/o$b;", "b", "()Lb2/o$b;", "Ljava/util/List;", "()Ljava/util/List;", "c", "e", DateTokenConverter.CONVERTER_KEY, "LL2/b;", "getSelectedServer", "()LL2/b;", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final AutomaticDnsServerItem automaticDnsServerItem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<ProviderItem> adGuardProviders;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<ProviderItem> popularProviders;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<DnsServerItem> customServers;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final DnsServer selectedServer;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final DnsServer newCustomDnsServer;

        public Configuration(AutomaticDnsServerItem automaticDnsServerItem, List<ProviderItem> adGuardProviders, List<ProviderItem> popularProviders, List<DnsServerItem> customServers, DnsServer dnsServer, DnsServer dnsServer2) {
            Intrinsics.m19859f(automaticDnsServerItem, "automaticDnsServerItem");
            Intrinsics.m19859f(adGuardProviders, "adGuardProviders");
            Intrinsics.m19859f(popularProviders, "popularProviders");
            Intrinsics.m19859f(customServers, "customServers");
            this.automaticDnsServerItem = automaticDnsServerItem;
            this.adGuardProviders = adGuardProviders;
            this.popularProviders = popularProviders;
            this.customServers = customServers;
            this.selectedServer = dnsServer;
            this.newCustomDnsServer = dnsServer2;
        }

        /* JADX INFO: renamed from: a */
        public final List<ProviderItem> m9852a() {
            return this.adGuardProviders;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AutomaticDnsServerItem getAutomaticDnsServerItem() {
            return this.automaticDnsServerItem;
        }

        /* JADX INFO: renamed from: c */
        public final List<DnsServerItem> m9854c() {
            return this.customServers;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final DnsServer getNewCustomDnsServer() {
            return this.newCustomDnsServer;
        }

        /* JADX INFO: renamed from: e */
        public final List<ProviderItem> m9856e() {
            return this.popularProviders;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.m19854a(this.automaticDnsServerItem, configuration.automaticDnsServerItem) && Intrinsics.m19854a(this.adGuardProviders, configuration.adGuardProviders) && Intrinsics.m19854a(this.popularProviders, configuration.popularProviders) && Intrinsics.m19854a(this.customServers, configuration.customServers) && Intrinsics.m19854a(this.selectedServer, configuration.selectedServer) && Intrinsics.m19854a(this.newCustomDnsServer, configuration.newCustomDnsServer);
        }

        public int hashCode() {
            int iHashCode = ((((((this.automaticDnsServerItem.hashCode() * 31) + this.adGuardProviders.hashCode()) * 31) + this.popularProviders.hashCode()) * 31) + this.customServers.hashCode()) * 31;
            DnsServer dnsServer = this.selectedServer;
            int iHashCode2 = (iHashCode + (dnsServer == null ? 0 : dnsServer.hashCode())) * 31;
            DnsServer dnsServer2 = this.newCustomDnsServer;
            return iHashCode2 + (dnsServer2 != null ? dnsServer2.hashCode() : 0);
        }

        public String toString() {
            return "Configuration(automaticDnsServerItem=" + this.automaticDnsServerItem + ", adGuardProviders=" + this.adGuardProviders + ", popularProviders=" + this.popularProviders + ", customServers=" + this.customServers + ", selectedServer=" + this.selectedServer + ", newCustomDnsServer=" + this.newCustomDnsServer + ")";
        }
    }

    /* JADX INFO: renamed from: b2.o$d, reason: from toString */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Lb2/o$d;", "", "LL2/b;", "server", "", "selected", "<init>", "(LL2/b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LL2/b;", "b", "()LL2/b;", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class DnsServerItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final DnsServer server;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean selected;

        public DnsServerItem(DnsServer server, boolean z9) {
            Intrinsics.m19859f(server, "server");
            this.server = server;
            this.selected = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DnsServer getServer() {
            return this.server;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DnsServerItem)) {
                return false;
            }
            DnsServerItem dnsServerItem = (DnsServerItem) other;
            return Intrinsics.m19854a(this.server, dnsServerItem.server) && this.selected == dnsServerItem.selected;
        }

        public int hashCode() {
            return (this.server.hashCode() * 31) + Boolean.hashCode(this.selected);
        }

        public String toString() {
            return "DnsServerItem(server=" + this.server + ", selected=" + this.selected + ")";
        }
    }

    /* JADX INFO: renamed from: b2.o$e, reason: from toString */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Lb2/o$e;", "", "LL2/a;", "provider", "", "selected", "<init>", "(LL2/a;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LL2/a;", "()LL2/a;", "b", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ProviderItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final DnsProvider provider;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean selected;

        public ProviderItem(DnsProvider provider, boolean z9) {
            Intrinsics.m19859f(provider, "provider");
            this.provider = provider;
            this.selected = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DnsProvider getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProviderItem)) {
                return false;
            }
            ProviderItem providerItem = (ProviderItem) other;
            return Intrinsics.m19854a(this.provider, providerItem.provider) && this.selected == providerItem.selected;
        }

        public int hashCode() {
            return (this.provider.hashCode() * 31) + Boolean.hashCode(this.selected);
        }

        public String toString() {
            return "ProviderItem(provider=" + this.provider + ", selected=" + this.selected + ")";
        }
    }

    /* JADX INFO: renamed from: b2.o$f */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogAddCustomServerViewModel.b f8087i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(TvDialogAddCustomServerViewModel.b bVar) {
            super(0);
            this.f8087i = bVar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogDnsServersListViewModel.this.newCustomDnsServer = this.f8087i.getServer();
            TvDialogDnsServersListViewModel.this.bus.mo23023e(Reflection.m19809b(this.f8087i.getClass()));
        }
    }

    /* JADX INFO: renamed from: b2.o$g */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogDnsServersListViewModel.this.m9842k();
        }
    }

    /* JADX INFO: renamed from: b2.o$h */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsProvider f8089e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogDnsServersListViewModel f8090i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DnsProvider dnsProvider, TvDialogDnsServersListViewModel tvDialogDnsServersListViewModel) {
            super(0);
            this.f8089e = dnsProvider;
            this.f8090i = tvDialogDnsServersListViewModel;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f8089e.getId() == 10000) {
                this.f8090i.dnsFilteringManager.mo25485G0(null);
            } else {
                FeaturedDnsServer featuredDnsServerM3277j = this.f8090i.dnsServersManager.m3277j(this.f8089e, this.f8090i.dnsServersManager.m3276i());
                if (featuredDnsServerM3277j != null) {
                    this.f8090i.dnsFilteringManager.mo25485G0(featuredDnsServerM3277j);
                }
            }
            this.f8090i.m9842k();
        }
    }

    /* JADX INFO: renamed from: b2.o$i */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f8092i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(DnsServer dnsServer) {
            super(0);
            this.f8092i = dnsServer;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogDnsServersListViewModel.this.dnsFilteringManager.mo25485G0(this.f8092i);
            TvDialogDnsServersListViewModel.this.m9842k();
        }
    }

    /* JADX INFO: renamed from: b2.o$j */
    /* JADX INFO: compiled from: TvDialogDnsServersListViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Unit> {
        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogDnsServersListViewModel.this.dnsFilteringManager.mo25485G0(null);
            TvDialogDnsServersListViewModel.this.m9842k();
        }
    }

    public TvDialogDnsServersListViewModel(DnsFilteringManager dnsFilteringManager, DnsServersManager dnsServersManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(dnsServersManager, "dnsServersManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.dnsServersManager = dnsServersManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("dns-servers-view-model");
        this.adGuardDnsProvidersIds = Collections5.m22328p(10001, 10005, 10028);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(TvDialogAddCustomServerViewModel.b.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m9842k() {
        List<DnsProvider> listMo25504p0 = this.dnsFilteringManager.mo25504p0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo25504p0) {
            if (true ^ ((DnsProvider) obj).m3488f().isEmpty()) {
                arrayList.add(obj);
            }
        }
        DnsServer dnsServerMo25499g1 = this.dnsFilteringManager.mo25499g1();
        OptionalHolder<Configuration> optionalHolder = this.configurationHolder;
        AutomaticDnsServerItem automaticDnsServerItem = new AutomaticDnsServerItem(dnsServerMo25499g1 == null);
        ArrayList<DnsProvider> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (this.adGuardDnsProvidersIds.contains(Integer.valueOf(((DnsProvider) obj2).getId()))) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
        for (DnsProvider dnsProvider : arrayList2) {
            arrayList3.add(new ProviderItem(dnsProvider, m9843g(dnsProvider, dnsServerMo25499g1)));
        }
        ArrayList<DnsProvider> arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!this.adGuardDnsProvidersIds.contains(Integer.valueOf(((DnsProvider) obj3).getId()))) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(Iterables2.m22336x(arrayList4, 10));
        for (DnsProvider dnsProvider2 : arrayList4) {
            arrayList5.add(new ProviderItem(dnsProvider2, m9843g(dnsProvider2, dnsServerMo25499g1)));
        }
        List<DnsServer> listMo25489L = this.dnsFilteringManager.mo25489L();
        ArrayList arrayList6 = new ArrayList(Iterables2.m22336x(listMo25489L, 10));
        for (DnsServer dnsServer : listMo25489L) {
            arrayList6.add(new DnsServerItem(dnsServer, dnsServerMo25499g1 != null && dnsServer.getId() == dnsServerMo25499g1.getId()));
        }
        optionalHolder.m26199d(new Configuration(automaticDnsServerItem, arrayList3, arrayList5, arrayList6, dnsServerMo25499g1, this.newCustomDnsServer));
        this.newCustomDnsServer = null;
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9843g(DnsProvider provider, DnsServer selectedServer) {
        List<FeaturedDnsServer> listM3488f = provider.m3488f();
        if ((listM3488f instanceof Collection) && listM3488f.isEmpty()) {
            return false;
        }
        for (FeaturedDnsServer featuredDnsServer : listM3488f) {
            if (selectedServer != null && featuredDnsServer.getId() == selectedServer.getId()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9844h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m9845i(TvDialogAddCustomServerViewModel.b event) {
        this.singleThread.mo22949a(new f(event));
    }

    /* JADX INFO: renamed from: j */
    public final void m9846j() {
        this.singleThread.mo22949a(new g());
    }

    /* JADX INFO: renamed from: l */
    public final void m9847l(DnsProvider provider) {
        Intrinsics.m19859f(provider, "provider");
        this.singleThread.mo22949a(new h(provider, this));
    }

    /* JADX INFO: renamed from: m */
    public final void m9848m(DnsServer server) {
        Intrinsics.m19859f(server, "server");
        this.singleThread.mo22949a(new i(server));
    }

    /* JADX INFO: renamed from: n */
    public final void m9849n() {
        this.singleThread.mo22949a(new j());
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
    }
}
