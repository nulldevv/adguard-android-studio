package p554I2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.MapsJVM;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p427o1.DnsFilterWithMeta;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterTag;
import p440p3.Subscription2;
import p449q1.LocalizationInfo;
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

/* JADX INFO: renamed from: I2.t, reason: use source file name */
/* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00015B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0014J\u001d\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u0012¢\u0006\u0004\b)\u0010\u0014J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0002¢\u0006\u0004\b2\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R#\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@0?8\u0006¢\u0006\f\n\u0004\b)\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010IR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010KR$\u0010P\u001a\u0012\u0012\u0004\u0012\u00020M0Lj\b\u0012\u0004\u0012\u00020M`N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010O¨\u0006Q"}, m34209d2 = {"LI2/t;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "Lp0/a;", "localizationManager", "LY0/c;", "protectionSettingsManager", "Lw3/f;", "privateDnsConflictManager", "LI0/d;", "outboundProxyManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ly/c;Lp0/a;LY0/c;Lw3/f;LI0/d;Lm3/e;Lm3/N;)V", "Le7/E;", "onCleared", "()V", "", "filterId", "m", "(I)V", "q", "r", "Lo1/b;", "filterWithMeta", "", "enabled", "s", "(Lo1/b;Z)V", "p", "(Lo1/b;)V", "Lp1/a;", "filter", "", "j", "(Lp1/a;)Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "g", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "k", "(Lw3/e;)V", "Lw3/c;", "privateDnsConflict", "n", "(ILw3/c;)V", "l", "a", "Ly/c;", "b", "Lp0/a;", "c", "LY0/c;", DateTokenConverter.CONVERTER_KEY, "Lw3/f;", "e", "LI0/d;", "f", "Lm3/e;", "Lg5/l;", "LC5/b;", "LI2/t$b;", "Lg5/l;", "h", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/lang/Integer;", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFilterDetailsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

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
    public Integer filterId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: I2.t$a */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, DnsFilterDetailsViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m6095b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsFilterDetailsViewModel) this.receiver).m6087k(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m6095b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.t$b, reason: from toString */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b#\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010*\u001a\u0004\b+\u0010,R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b0\u0010\"R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b'\u0010\"R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b1\u00103R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b0\u00104\u001a\u0004\b\u001f\u00105¨\u00066"}, m34209d2 = {"LI2/t$b;", "", "", "dnsFilteringEnabled", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "Lo1/b;", "dnsFilterWithMeta", "", "rulesCount", "", "Lp1/c;", "Lq1/a;", "tags", "isCustomFilter", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "LX4/a;", "colorStrategy", "<init>", "(ZZZZLo1/b;Ljava/lang/Integer;Ljava/util/Map;ZZLI0/c;LX4/a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "b", DateTokenConverter.CONVERTER_KEY, "f", "g", "e", "Lo1/b;", "()Lo1/b;", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "Ljava/util/Map;", "j", "()Ljava/util/Map;", "k", IntegerTokenConverter.CONVERTER_KEY, "LI0/c;", "()LI0/c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean dnsFilteringEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final DnsFilterWithMeta dnsFilterWithMeta;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final Integer rulesCount;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final Map<FilterTag, LocalizationInfo> tags;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean isCustomFilter;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(boolean z9, boolean z10, boolean z11, boolean z12, DnsFilterWithMeta dnsFilterWithMeta, Integer num, Map<FilterTag, LocalizationInfo> tags, boolean z13, boolean z14, OutboundProxy outboundProxy, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(dnsFilterWithMeta, "dnsFilterWithMeta");
            Intrinsics3.m34267g(tags, "tags");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.dnsFilteringEnabled = z9;
            this.dnsProtectionEnabled = z10;
            this.manualProxyEnabled = z11;
            this.privateDnsEnabled = z12;
            this.dnsFilterWithMeta = dnsFilterWithMeta;
            this.rulesCount = num;
            this.tags = tags;
            this.isCustomFilter = z13;
            this.fakeDnsEnabled = z14;
            this.selectedProxy = outboundProxy;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DnsFilterWithMeta getDnsFilterWithMeta() {
            return this.dnsFilterWithMeta;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDnsFilteringEnabled() {
            return this.dnsFilteringEnabled;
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
            return this.dnsFilteringEnabled == configuration.dnsFilteringEnabled && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && Intrinsics3.m34262b(this.dnsFilterWithMeta, configuration.dnsFilterWithMeta) && Intrinsics3.m34262b(this.rulesCount, configuration.rulesCount) && Intrinsics3.m34262b(this.tags, configuration.tags) && this.isCustomFilter == configuration.isCustomFilter && this.fakeDnsEnabled == configuration.fakeDnsEnabled && Intrinsics3.m34262b(this.selectedProxy, configuration.selectedProxy) && this.colorStrategy == configuration.colorStrategy;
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
        public final Integer getRulesCount() {
            return this.rulesCount;
        }

        public int hashCode() {
            int iHashCode = ((((((((Boolean.hashCode(this.dnsFilteringEnabled) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + this.dnsFilterWithMeta.hashCode()) * 31;
            Integer num = this.rulesCount;
            int iHashCode2 = (((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.tags.hashCode()) * 31) + Boolean.hashCode(this.isCustomFilter)) * 31) + Boolean.hashCode(this.fakeDnsEnabled)) * 31;
            OutboundProxy outboundProxy = this.selectedProxy;
            return ((iHashCode2 + (outboundProxy != null ? outboundProxy.hashCode() : 0)) * 31) + this.colorStrategy.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }

        /* JADX INFO: renamed from: j */
        public final Map<FilterTag, LocalizationInfo> m6105j() {
            return this.tags;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getIsCustomFilter() {
            return this.isCustomFilter;
        }

        public String toString() {
            return "Configuration(dnsFilteringEnabled=" + this.dnsFilteringEnabled + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", dnsFilterWithMeta=" + this.dnsFilterWithMeta + ", rulesCount=" + this.rulesCount + ", tags=" + this.tags + ", isCustomFilter=" + this.isCustomFilter + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ", selectedProxy=" + this.selectedProxy + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.t$c */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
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
            OutboundProxy outboundProxyMo4578h5;
            if (DnsFilterDetailsViewModel.this.outboundProxyManager.mo4575f0() && (outboundProxyMo4578h5 = DnsFilterDetailsViewModel.this.outboundProxyManager.mo4578h5()) != null) {
                outboundProxyMo4578h5.getSettings().m4552n(false);
                DnsFilterDetailsViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
                Integer num = DnsFilterDetailsViewModel.this.filterId;
                if (num != null) {
                    DnsFilterDetailsViewModel.m6082o(DnsFilterDetailsViewModel.this, num.intValue(), null, 2, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I2.t$d */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f5106i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f5106i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = DnsFilterDetailsViewModel.this.filterId;
            if (num != null) {
                DnsFilterDetailsViewModel.this.m6090n(num.intValue(), this.f5106i.getConflict());
            }
        }
    }

    /* JADX INFO: renamed from: I2.t$e */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5108i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10) {
            super(0);
            this.f5108i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsViewModel.this.filterId = Integer.valueOf(this.f5108i);
            DnsFilterDetailsViewModel.m6082o(DnsFilterDetailsViewModel.this, this.f5108i, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: I2.t$f */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f5110i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DnsFilterWithMeta dnsFilterWithMeta) {
            super(0);
            this.f5110i = dnsFilterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsViewModel.this.dnsFilteringManager.mo40138w5(this.f5110i);
        }
    }

    /* JADX INFO: renamed from: I2.t$g */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsViewModel.this.dnsFilteringManager.mo40113m5(true);
            Integer num = DnsFilterDetailsViewModel.this.filterId;
            if (num != null) {
                DnsFilterDetailsViewModel.m6082o(DnsFilterDetailsViewModel.this, num.intValue(), null, 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: I2.t$h */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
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
            DnsFilterDetailsViewModel.this.dnsFilteringManager.mo40053L6(true);
            Integer num = DnsFilterDetailsViewModel.this.filterId;
            if (num != null) {
                DnsFilterDetailsViewModel.m6082o(DnsFilterDetailsViewModel.this, num.intValue(), null, 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: I2.t$i */
    /* JADX INFO: compiled from: DnsFilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f5114i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5115j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(DnsFilterWithMeta dnsFilterWithMeta, boolean z9) {
            super(0);
            this.f5114i = dnsFilterWithMeta;
            this.f5115j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsViewModel.this.dnsFilteringManager.mo40063Q7(this.f5114i, this.f5115j);
            DnsFilterDetailsViewModel.m6082o(DnsFilterDetailsViewModel.this, this.f5114i.m35470b(), null, 2, null);
        }
    }

    public DnsFilterDetailsViewModel(DnsFilteringManager dnsFilteringManager, LocalizationManager localizationManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictManager privateDnsConflictManager, OutboundProxyManager outboundProxyManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.localizationManager = localizationManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.outboundProxyManager = outboundProxyManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("dns-filter-details-view-model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m6082o(DnsFilterDetailsViewModel dnsFilterDetailsViewModel, int i10, PrivateDnsConflict privateDnsConflict, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            privateDnsConflict = null;
        }
        dnsFilterDetailsViewModel.m6090n(i10, privateDnsConflict);
    }

    /* JADX INFO: renamed from: g */
    public final void m6083g() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6084h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final String m6085i(Filter2 filter) {
        Intrinsics3.m34267g(filter, "filter");
        return filter.getDescription();
    }

    /* JADX INFO: renamed from: j */
    public final String m6086j(Filter2 filter) {
        Intrinsics3.m34267g(filter, "filter");
        return filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
    }

    /* JADX INFO: renamed from: k */
    public final void m6087k(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new d(event));
    }

    /* JADX INFO: renamed from: l */
    public final void m6088l() {
        this.configurationHolder.m1366d();
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: m */
    public final void m6089m(int filterId) {
        this.singleThread.mo34931d(new e(filterId));
    }

    /* JADX INFO: renamed from: n */
    public final void m6090n(int filterId, PrivateDnsConflict privateDnsConflict) {
        boolean z9;
        OutboundProxy.Settings settings;
        DnsFilterWithMeta dnsFilterWithMetaMo40051L3 = this.dnsFilteringManager.mo40051L3(filterId);
        if (dnsFilterWithMetaMo40051L3 == null) {
            m6088l();
            return;
        }
        PrivateDnsConflict privateDnsConflictM39504a = privateDnsConflict == null ? PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null) : privateDnsConflict;
        if (privateDnsConflictM39504a instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else {
            if (!(privateDnsConflictM39504a instanceof PrivateDnsConflict.Detected)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = true;
        }
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        boolean z10 = outboundProxyMo4578h5 != null && (settings = outboundProxyMo4578h5.getSettings()) != null && settings.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
        boolean z11 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        boolean zMo40103i3 = this.dnsFilteringManager.mo40103i3();
        boolean enabled = dnsFilterWithMetaMo40051L3.getMeta().getEnabled();
        Integer numMo40133t0 = this.dnsFilteringManager.mo40133t0(filterId);
        List<FilterTag> listM37208l = dnsFilterWithMetaMo40051L3.getFilter().m37208l();
        Map mapM28273c = MapsJVM.m28273c();
        for (Object obj : listM37208l) {
            if (obj != null) {
                LocalizationInfo localizationInfoMo37176W2 = this.localizationManager.mo37176W2(((FilterTag) obj).getId());
                if (localizationInfoMo37176W2 != null) {
                    mapM28273c.put(obj, localizationInfoMo37176W2);
                }
            }
        }
        this.configurationHolder.m1367e(new Configuration(zMo40103i3, zMo40089d2, z11, z9, dnsFilterWithMetaMo40051L3, numMo40133t0, MapsJVM.m28272b(mapM28273c), this.dnsFilteringManager.mo40069S7(dnsFilterWithMetaMo40051L3.getFilter()), z10, outboundProxyMo4578h5, ViewColorStrategyExtensions.m13529j(!z10 && !z11 && !z9 && zMo40089d2 && zMo40103i3 && enabled)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m6091p(DnsFilterWithMeta filterWithMeta) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        WorkExecutor2.m34992a(this.singleThread, new f(filterWithMeta)).m35048c();
    }

    /* JADX INFO: renamed from: q */
    public final void m6092q() {
        this.singleThread.mo34931d(new g());
    }

    /* JADX INFO: renamed from: r */
    public final void m6093r() {
        this.singleThread.mo34931d(new h());
    }

    /* JADX INFO: renamed from: s */
    public final void m6094s(DnsFilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        this.singleThread.mo34931d(new i(filterWithMeta, enabled));
    }
}
