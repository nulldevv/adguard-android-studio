package p113L2;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p030D.FilterRemovalResult;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p139N8.Charsets;
import p139N8.Strings2;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p427o1.DnsFilterWithMeta;
import p438p1.Filter2;
import p440p3.Subscription2;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p530x5.Urlizer;
import p534y.DnsFilterInfo;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L2.c, reason: use source file name */
/* JADX INFO: compiled from: DnsFilterViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001EBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001cH\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u001c¢\u0006\u0004\b%\u0010$J\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020(2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020/2\u0006\u00106\u001a\u00020(¢\u0006\u0004\b7\u00108J%\u0010<\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020/2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u0014¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u001c2\u0006\u00106\u001a\u00020(¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u001c2\u0006\u00106\u001a\u00020(¢\u0006\u0004\b@\u0010?J\r\u0010A\u001a\u00020\u001c¢\u0006\u0004\bA\u0010$J\r\u0010B\u001a\u00020\u001c¢\u0006\u0004\bB\u0010$J\u0015\u0010C\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR#\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0R0Q8\u0006¢\u0006\f\n\u0004\b-\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010[R$\u0010a\u001a\u0012\u0012\u0004\u0012\u00020^0]j\b\u0012\u0004\u0012\u00020^`_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010`¨\u0006b"}, m34209d2 = {"LL2/c;", "LM5/a;", "Ly/c;", "dnsFilteringManager", "LY0/c;", "protectionSettingsManager", "Lw3/f;", "privateDnsConflictManager", "LI0/d;", "outboundProxyManager", "Lm3/e;", "bus", "Ll4/c;", "fsAdapter", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Ly/c;LY0/c;Lw3/f;LI0/d;Lm3/e;Ll4/c;LJ3/t;Lm3/N;)V", "", "n", "()Ljava/lang/String;", "url", "j", "(Ljava/lang/String;)Ljava/lang/String;", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "p", "(Lw3/e;)V", "Lw3/c;", "privateDnsConflict", "r", "(Lw3/c;)V", "onCleared", "()V", "q", "Lp1/a;", "filter", "", "o", "(Lp1/a;)Z", "Ly/b;", "filterInfo", "h", "(Ly/b;)Z", "Lo1/b;", "filterWithMeta", "LD/c;", "u", "(Lo1/b;)LD/c;", "t", "(Ljava/lang/String;)V", "enabled", "x", "(Lo1/b;Z)V", "", "index", "filterBody", IntegerTokenConverter.CONVERTER_KEY, "(Lo1/b;ILjava/lang/String;)V", "v", "(Z)V", "y", "w", "k", "m", "(Lp1/a;)Ljava/lang/String;", "b", "Ly/c;", "c", "LY0/c;", DateTokenConverter.CONVERTER_KEY, "Lw3/f;", "e", "LI0/d;", "f", "Lm3/e;", "g", "Ll4/c;", "Lg5/l;", "LC5/b;", "LL2/c$b;", "Lg5/l;", "l", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFilterViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: L2.c$a */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, DnsFilterViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7562b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsFilterViewModel) this.receiver).m7546p(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m7562b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.c$b, reason: from toString */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b!\u0010$R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b\u001b\u0010+¨\u0006,"}, m34209d2 = {"LL2/c$b;", "", "", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "", "Lo1/b;", "dnsFilters", "dnsFilteringEnabled", "userRulesEnabled", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "LX4/a;", "colorStrategy", "<init>", "(ZZZLjava/util/List;ZZZLI0/c;LX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "b", "f", "c", "g", "Ljava/util/List;", "()Ljava/util/List;", "e", IntegerTokenConverter.CONVERTER_KEY, "h", "LI0/c;", "()LI0/c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<DnsFilterWithMeta> dnsFilters;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean dnsFilteringEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean userRulesEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(boolean z9, boolean z10, boolean z11, List<DnsFilterWithMeta> dnsFilters, boolean z12, boolean z13, boolean z14, OutboundProxy outboundProxy, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(dnsFilters, "dnsFilters");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.dnsProtectionEnabled = z9;
            this.manualProxyEnabled = z10;
            this.privateDnsEnabled = z11;
            this.dnsFilters = dnsFilters;
            this.dnsFilteringEnabled = z12;
            this.userRulesEnabled = z13;
            this.fakeDnsEnabled = z14;
            this.selectedProxy = outboundProxy;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDnsFilteringEnabled() {
            return this.dnsFilteringEnabled;
        }

        /* JADX INFO: renamed from: c */
        public final List<DnsFilterWithMeta> m7565c() {
            return this.dnsFilters;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFakeDnsEnabled() {
            return this.fakeDnsEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && Intrinsics3.m34262b(this.dnsFilters, configuration.dnsFilters) && this.dnsFilteringEnabled == configuration.dnsFilteringEnabled && this.userRulesEnabled == configuration.userRulesEnabled && this.fakeDnsEnabled == configuration.fakeDnsEnabled && Intrinsics3.m34262b(this.selectedProxy, configuration.selectedProxy) && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((Boolean.hashCode(this.dnsProtectionEnabled) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + this.dnsFilters.hashCode()) * 31) + Boolean.hashCode(this.dnsFilteringEnabled)) * 31) + Boolean.hashCode(this.userRulesEnabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled)) * 31;
            OutboundProxy outboundProxy = this.selectedProxy;
            return ((iHashCode + (outboundProxy == null ? 0 : outboundProxy.hashCode())) * 31) + this.colorStrategy.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getUserRulesEnabled() {
            return this.userRulesEnabled;
        }

        public String toString() {
            return "Configuration(dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", dnsFilters=" + this.dnsFilters + ", dnsFilteringEnabled=" + this.dnsFilteringEnabled + ", userRulesEnabled=" + this.userRulesEnabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ", selectedProxy=" + this.selectedProxy + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: L2.c$c */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterInfo f6510i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DnsFilterInfo dnsFilterInfo) {
            super(0);
            this.f6510i = dnsFilterInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DnsFilterViewModel.this.dnsFilteringManager.mo40122o9(this.f6510i) != null);
        }
    }

    /* JADX INFO: renamed from: L2.c$d */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f6512i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f6513j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f6514k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DnsFilterWithMeta dnsFilterWithMeta, int i10, String str) {
            super(0);
            this.f6512i = dnsFilterWithMeta;
            this.f6513j = i10;
            this.f6514k = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (DnsFilterViewModel.this.dnsFilteringManager.mo40128r6(this.f6512i, this.f6513j, this.f6514k) != null) {
                DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: L2.c$e */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxy outboundProxyMo4578h5;
            if (DnsFilterViewModel.this.outboundProxyManager.mo4575f0() && (outboundProxyMo4578h5 = DnsFilterViewModel.this.outboundProxyManager.mo4578h5()) != null) {
                outboundProxyMo4578h5.getSettings().m4552n(false);
                DnsFilterViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
                DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: L2.c$f */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Filter2 f6517i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Filter2 filter2) {
            super(0);
            this.f6517i = filter2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DnsFilterViewModel.this.dnsFilteringManager.mo40069S7(this.f6517i));
        }
    }

    /* JADX INFO: renamed from: L2.c$g */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f6519i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f6519i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterViewModel.this.m7547r(this.f6519i.getConflict());
        }
    }

    /* JADX INFO: renamed from: L2.c$h */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.c$i */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f6521e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterViewModel f6522i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, DnsFilterViewModel dnsFilterViewModel) {
            super(0);
            this.f6521e = str;
            this.f6522i = dnsFilterViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws IOException {
            if (!Urlizer.f41809a.m39970h(this.f6521e)) {
                this.f6522i.dnsFilteringManager.mo40119o3(this.f6521e);
            } else {
                this.f6522i.dnsFilteringManager.mo40119o3(this.f6522i.m7544j(this.f6521e));
            }
        }
    }

    /* JADX INFO: renamed from: L2.c$j */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD/c;", "a", "()LD/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<FilterRemovalResult> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f6524i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DnsFilterWithMeta dnsFilterWithMeta) {
            super(0);
            this.f6524i = dnsFilterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterRemovalResult invoke() {
            return DnsFilterViewModel.this.dnsFilteringManager.mo40138w5(this.f6524i);
        }
    }

    /* JADX INFO: renamed from: L2.c$k */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f6526i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z9) {
            super(0);
            this.f6526i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterViewModel.this.dnsFilteringManager.mo40113m5(this.f6526i);
            DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.c$l */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterViewModel.this.dnsFilteringManager.mo40053L6(true);
            DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.c$m */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f6529i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f6530j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(DnsFilterWithMeta dnsFilterWithMeta, boolean z9) {
            super(0);
            this.f6529i = dnsFilterWithMeta;
            this.f6530j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterViewModel.this.dnsFilteringManager.mo40063Q7(this.f6529i, this.f6530j);
            DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.c$n */
    /* JADX INFO: compiled from: DnsFilterViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f6532i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z9) {
            super(0);
            this.f6532i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterViewModel.this.dnsFilteringManager.mo40107j2(this.f6532i);
            DnsFilterViewModel.m7548s(DnsFilterViewModel.this, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DnsFilterViewModel(DnsFilteringManager dnsFilteringManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictManager privateDnsConflictManager, OutboundProxyManager outboundProxyManager, Bus bus, InterfaceC9494c fsAdapter, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.outboundProxyManager = outboundProxyManager;
        this.bus = bus;
        this.fsAdapter = fsAdapter;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("dns-filters-view-model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final String m7544j(String url) throws IOException {
        String strM7545n = m7545n();
        InterfaceC9496e interfaceC9496eMo9414k = this.fsAdapter.mo9414k(m7545n());
        InputStream inputStreamMo9406c = this.fsAdapter.mo9406c(Uri.parse(url));
        if (inputStreamMo9406c != null) {
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamMo9406c, Charsets.UTF_8);
                try {
                    String strM37626f = ReadWrite2.m37626f(inputStreamReader);
                    Closeable.m37581a(inputStreamReader, null);
                    this.fsAdapter.mo9413j(interfaceC9496eMo9414k, strM37626f);
                    Closeable.m37581a(inputStreamMo9406c, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m37581a(inputStreamReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Closeable.m37581a(inputStreamMo9406c, th3);
                    throw th4;
                }
            }
        }
        if (Strings2.m9018P(strM7545n, "://", false, 2, null)) {
            return strM7545n;
        }
        return "file://" + strM7545n;
    }

    /* JADX INFO: renamed from: n */
    private final String m7545n() {
        return this.fsAdapter.mo9405b().mo34366a() + "/temp_dns_filter";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m7546p(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new g(event));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m7547r(PrivateDnsConflict privateDnsConflict) {
        boolean z9;
        OutboundProxy.Settings settings;
        boolean z10 = false;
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
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        boolean z11 = outboundProxyMo4578h5 != null && (settings = outboundProxyMo4578h5.getSettings()) != null && settings.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
        boolean z12 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        boolean zMo40103i3 = this.dnsFilteringManager.mo40103i3();
        List<DnsFilterWithMeta> listMo40073V5 = this.dnsFilteringManager.mo40073V5();
        boolean zMo40088d = this.dnsFilteringManager.mo40088d();
        if (!z11 && !z12 && !z9 && zMo40089d2 && zMo40103i3) {
            z10 = true;
        }
        this.configurationHolder.m1367e(new Configuration(zMo40089d2, z12, z9, listMo40073V5, zMo40103i3, zMo40088d, z11, outboundProxyMo4578h5, ViewColorStrategyExtensions.m13529j(z10)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m7548s(DnsFilterViewModel dnsFilterViewModel, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            privateDnsConflict = null;
        }
        dnsFilterViewModel.m7547r(privateDnsConflict);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7549h(DnsFilterInfo filterInfo) {
        Intrinsics3.m34267g(filterInfo, "filterInfo");
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new c(filterInfo)).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public final void m7550i(DnsFilterWithMeta filter, int index, String filterBody) {
        Intrinsics3.m34267g(filter, "filter");
        Intrinsics3.m34267g(filterBody, "filterBody");
        WorkExecutor2.m34992a(this.singleThread, new d(filter, index, filterBody)).m35048c();
    }

    /* JADX INFO: renamed from: k */
    public final void m7551k() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m7552l() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: m */
    public final String m7553m(Filter2 filter) {
        Intrinsics3.m34267g(filter, "filter");
        return filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7554o(Filter2 filter) {
        Intrinsics3.m34267g(filter, "filter");
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new f(filter)).m35048c()).booleanValue();
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        this.fsAdapter.mo9415l(Uri.parse(m7545n()));
    }

    /* JADX INFO: renamed from: q */
    public final void m7555q() {
        this.singleThread.mo34931d(new h());
    }

    /* JADX INFO: renamed from: t */
    public final void m7556t(String url) {
        Intrinsics3.m34267g(url, "url");
        this.singleThread.mo34931d(new i(url, this));
    }

    /* JADX INFO: renamed from: u */
    public final FilterRemovalResult m7557u(DnsFilterWithMeta filterWithMeta) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        return (FilterRemovalResult) WorkExecutor2.m34992a(this.singleThread, new j(filterWithMeta)).m35048c();
    }

    /* JADX INFO: renamed from: v */
    public final void m7558v(boolean enabled) {
        this.singleThread.mo34931d(new k(enabled));
    }

    /* JADX INFO: renamed from: w */
    public final void m7559w() {
        this.singleThread.mo34931d(new l());
    }

    /* JADX INFO: renamed from: x */
    public final void m7560x(DnsFilterWithMeta filter, boolean enabled) {
        Intrinsics3.m34267g(filter, "filter");
        this.singleThread.mo34931d(new m(filter, enabled));
    }

    /* JADX INFO: renamed from: y */
    public final void m7561y(boolean enabled) {
        this.singleThread.mo34931d(new n(enabled));
    }
}
