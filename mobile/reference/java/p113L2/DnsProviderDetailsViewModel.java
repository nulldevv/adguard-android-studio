package p113L2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p074H3.DnsServersManager;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.Feature2;
import p084I3.FeaturedDnsServer;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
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

/* JADX INFO: renamed from: L2.e, reason: use source file name */
/* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00010B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010!J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R#\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;0:8\u0006¢\u0006\f\n\u0004\b-\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010DR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00170G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010HR$\u0010N\u001a\u0012\u0012\u0004\u0012\u00020K0Jj\b\u0012\u0004\u0012\u00020K`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010M¨\u0006O"}, m34209d2 = {"LL2/e;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "LH3/d;", "dnsServersManager", "LY0/c;", "protectionSettingsManager", "Lw3/f;", "privateDnsConflictManager", "LI0/d;", "outboundProxyManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ly/c;LH3/d;LY0/c;Lw3/f;LI0/d;Lm3/e;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "j", "(Lw3/e;)V", "", "providerId", "Lw3/c;", "privateDnsConflict", "l", "(ILw3/c;)V", "k", "()V", "onCleared", "q", "(I)V", "o", "LI3/b;", "dnsServer", "n", "(LI3/b;)V", "", "selected", "p", "(ILI3/b;Z)V", IntegerTokenConverter.CONVERTER_KEY, "(I)Z", "g", "a", "Ly/c;", "b", "LH3/d;", "c", "LY0/c;", DateTokenConverter.CONVERTER_KEY, "Lw3/f;", "e", "LI0/d;", "f", "Lm3/e;", "Lg5/l;", "LC5/b;", "LL2/e$b;", "Lg5/l;", "h", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/lang/Integer;", "", "Ljava/util/List;", "adGuardDnsProvidersIds", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsProviderDetailsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsServersManager dnsServersManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Integer providerId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final List<Integer> adGuardDnsProvidersIds;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: L2.e$a */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, DnsProviderDetailsViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7615b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsProviderDetailsViewModel) this.receiver).m7604j(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m7615b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.e$b, reason: from toString */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b\"\u0010-R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b*\u0010-R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b.\u0010-R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b&\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b\u001e\u00103¨\u00064"}, m34209d2 = {"LL2/e$b;", "", "LI3/a;", "provider", "LI3/b;", "preferredServer", "", "LI3/d;", "preferredServerFeatures", "", "providerSelected", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "LX4/a;", "colorStrategy", "<init>", "(LI3/a;LI3/b;Ljava/util/List;ZZZZZLI0/c;LX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LI3/a;", "h", "()LI3/a;", "b", "LI3/b;", "e", "()LI3/b;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "g", "LI0/c;", "j", "()LI0/c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final DnsProvider provider;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final DnsServer preferredServer;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Feature2> preferredServerFeatures;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean providerSelected;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(DnsProvider provider, DnsServer preferredServer, List<Feature2> preferredServerFeatures, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, OutboundProxy outboundProxy, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(provider, "provider");
            Intrinsics3.m34267g(preferredServer, "preferredServer");
            Intrinsics3.m34267g(preferredServerFeatures, "preferredServerFeatures");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.provider = provider;
            this.preferredServer = preferredServer;
            this.preferredServerFeatures = preferredServerFeatures;
            this.providerSelected = z9;
            this.dnsProtectionEnabled = z10;
            this.manualProxyEnabled = z11;
            this.privateDnsEnabled = z12;
            this.fakeDnsEnabled = z13;
            this.selectedProxy = outboundProxy;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFakeDnsEnabled() {
            return this.fakeDnsEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final DnsServer getPreferredServer() {
            return this.preferredServer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.provider, configuration.provider) && Intrinsics3.m34262b(this.preferredServer, configuration.preferredServer) && Intrinsics3.m34262b(this.preferredServerFeatures, configuration.preferredServerFeatures) && this.providerSelected == configuration.providerSelected && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && this.fakeDnsEnabled == configuration.fakeDnsEnabled && Intrinsics3.m34262b(this.selectedProxy, configuration.selectedProxy) && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f */
        public final List<Feature2> m7621f() {
            return this.preferredServerFeatures;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final DnsProvider getProvider() {
            return this.provider;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.provider.hashCode() * 31) + this.preferredServer.hashCode()) * 31) + this.preferredServerFeatures.hashCode()) * 31) + Boolean.hashCode(this.providerSelected)) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled)) * 31;
            OutboundProxy outboundProxy = this.selectedProxy;
            return ((iHashCode + (outboundProxy == null ? 0 : outboundProxy.hashCode())) * 31) + this.colorStrategy.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getProviderSelected() {
            return this.providerSelected;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }

        public String toString() {
            return "Configuration(provider=" + this.provider + ", preferredServer=" + this.preferredServer + ", preferredServerFeatures=" + this.preferredServerFeatures + ", providerSelected=" + this.providerSelected + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ", selectedProxy=" + this.selectedProxy + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: L2.e$c */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num;
            if (DnsProviderDetailsViewModel.this.outboundProxyManager.mo4575f0() && (num = DnsProviderDetailsViewModel.this.providerId) != null) {
                int iIntValue = num.intValue();
                OutboundProxy outboundProxyMo4578h5 = DnsProviderDetailsViewModel.this.outboundProxyManager.mo4578h5();
                if (outboundProxyMo4578h5 == null) {
                    return;
                }
                outboundProxyMo4578h5.getSettings().m4552n(false);
                DnsProviderDetailsViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
                DnsProviderDetailsViewModel.m7607m(DnsProviderDetailsViewModel.this, iIntValue, null, 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: L2.e$d */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f6586i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f6586i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = DnsProviderDetailsViewModel.this.providerId;
            if (num != null) {
                DnsProviderDetailsViewModel.this.m7606l(num.intValue(), this.f6586i.getConflict());
            }
        }
    }

    /* JADX INFO: renamed from: L2.e$e */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f6588i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DnsServer dnsServer) {
            super(0);
            this.f6588i = dnsServer;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsProviderDetailsViewModel.this.dnsFilteringManager.mo40080Z9(this.f6588i);
        }
    }

    /* JADX INFO: renamed from: L2.e$f */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f6590i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(0);
            this.f6590i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsProviderDetailsViewModel.this.dnsFilteringManager.mo40053L6(true);
            DnsProviderDetailsViewModel.m7607m(DnsProviderDetailsViewModel.this, this.f6590i, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: L2.e$g */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f6592i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DnsServer f6593j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f6594k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10, DnsServer dnsServer, boolean z9) {
            super(0);
            this.f6592i = i10;
            this.f6593j = dnsServer;
            this.f6594k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsProviderDetailsViewModel.this.dnsFilteringManager.mo40070T8(this.f6592i, this.f6593j.getType());
            if (this.f6594k) {
                DnsProviderDetailsViewModel.this.dnsFilteringManager.mo40080Z9(this.f6593j);
            }
        }
    }

    /* JADX INFO: renamed from: L2.e$h */
    /* JADX INFO: compiled from: DnsProviderDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f6596i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10) {
            super(0);
            this.f6596i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsProviderDetailsViewModel.this.providerId = Integer.valueOf(this.f6596i);
            DnsProviderDetailsViewModel.m7607m(DnsProviderDetailsViewModel.this, this.f6596i, null, 2, null);
        }
    }

    public DnsProviderDetailsViewModel(DnsFilteringManager dnsFilteringManager, DnsServersManager dnsServersManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictManager privateDnsConflictManager, OutboundProxyManager outboundProxyManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(dnsServersManager, "dnsServersManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.dnsServersManager = dnsServersManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.outboundProxyManager = outboundProxyManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("dns-provider-details-view-model");
        this.adGuardDnsProvidersIds = Collections4.m28627p(10001, 10005, 10028);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m7604j(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new d(event));
    }

    /* JADX INFO: renamed from: k */
    private final void m7605k() {
        this.configurationHolder.m1366d();
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[EDGE_INSN: B:46:0x00a1->B:47:0x00a2 BREAK  A[LOOP:0: B:41:0x0089->B:59:?]] */
    /* JADX INFO: renamed from: l */
    public final void m7606l(int providerId, PrivateDnsConflict privateDnsConflict) {
        boolean z9;
        boolean z10;
        OutboundProxy.Settings settings;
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
        DnsProvider dnsProviderMo40125q4 = this.dnsFilteringManager.mo40125q4(providerId);
        if (dnsProviderMo40125q4 == null) {
            m7605k();
            return;
        }
        DnsServersManager dnsServersManager = this.dnsServersManager;
        FeaturedDnsServer featuredDnsServerM4374l = dnsServersManager.m4374l(dnsProviderMo40125q4, dnsServersManager.m4372j());
        if (featuredDnsServerM4374l == null) {
            m7605k();
            return;
        }
        List<Feature2> listMo40061P5 = this.dnsFilteringManager.mo40061P5(featuredDnsServerM4374l.getId());
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        boolean z11 = outboundProxyMo4578h5 != null && (settings = outboundProxyMo4578h5.getSettings()) != null && settings.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
        boolean z12 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        DnsServer dnsServerMo40034D7 = this.dnsFilteringManager.mo40034D7();
        if (dnsServerMo40034D7 == null) {
            z10 = false;
            break;
        }
        List<FeaturedDnsServer> listM6259g = dnsProviderMo40125q4.m6259g();
        if (!(listM6259g instanceof Collection) || !listM6259g.isEmpty()) {
            Iterator<T> it = listM6259g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                } else if (((FeaturedDnsServer) it.next()).getId() == dnsServerMo40034D7.getId()) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        this.configurationHolder.m1367e(new Configuration(dnsProviderMo40125q4, featuredDnsServerM4374l, listMo40061P5, z10, zMo40089d2, z12, z9, z11, outboundProxyMo4578h5, ViewColorStrategyExtensions.m13529j((z11 || z12 || z9 || !zMo40089d2) ? false : true)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m7607m(DnsProviderDetailsViewModel dnsProviderDetailsViewModel, int i10, PrivateDnsConflict privateDnsConflict, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            privateDnsConflict = null;
        }
        dnsProviderDetailsViewModel.m7606l(i10, privateDnsConflict);
    }

    /* JADX INFO: renamed from: g */
    public final void m7608g() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m7609h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7610i(int providerId) {
        return this.adGuardDnsProvidersIds.contains(Integer.valueOf(providerId));
    }

    /* JADX INFO: renamed from: n */
    public final void m7611n(DnsServer dnsServer) {
        Intrinsics3.m34267g(dnsServer, "dnsServer");
        WorkExecutor2.m34992a(this.singleThread, new e(dnsServer)).m35048c();
    }

    /* JADX INFO: renamed from: o */
    public final void m7612o(int providerId) {
        this.singleThread.mo34931d(new f(providerId));
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m7613p(int providerId, DnsServer dnsServer, boolean selected) {
        Intrinsics3.m34267g(dnsServer, "dnsServer");
        WorkExecutor2.m34992a(this.singleThread, new g(providerId, dnsServer, selected)).m35048c();
    }

    /* JADX INFO: renamed from: q */
    public final void m7614q(int providerId) {
        this.singleThread.mo34931d(new h(providerId));
    }
}
