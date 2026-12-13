package p554I2;

import androidx.p562lifecycle.MutableLiveData;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p026C5.OptionalHolder;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p438p1.FilterTag;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p483t2.FilterExtensions;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.x, reason: use source file name */
/* JADX INFO: compiled from: FilterDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002')B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010%\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010+R#\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u001d\u00108\u001a\b\u0012\u0004\u0012\u000204038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010<¨\u0006>"}, m34209d2 = {"LI2/x;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp0/a;", "localizationManager", "LK0/a;", "plusManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp0/a;LK0/a;Lm3/N;)V", "", "id", "Le7/E;", "m", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Lp1/d;", "filterWithMeta", "", "enabled", "l", "(Lp1/d;Z)V", "h", "(Lp1/d;)V", "j", "n", "f", "trusted", "o", "(IZ)V", "", "filterIds", "k", "(Ljava/util/List;)V", "g", "c", "(Lp1/d;)Z", "a", "Lcom/adguard/android/management/filtering/a;", "b", "Lp0/a;", "LK0/a;", "Lg5/l;", "LC5/b;", "LI2/x$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "()Lg5/l;", "configurationLiveData", "Landroidx/lifecycle/MutableLiveData;", "LI2/x$b;", "e", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "consentDialogConfigurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterDetailsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData<b> consentDialogConfigurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.x$a, reason: from toString */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b\u001d\u0010.R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b!\u0010.R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b%\u00102¨\u00063"}, m34209d2 = {"LI2/x$a;", "", "Lp1/d;", "filterWithMeta", "", "filterRulesCount", "Lq1/a;", "filterLocalization", "", "Lp1/c;", "tags", "", "fullFunctionalityAvailable", "adBlockingEnabled", "languageSpecificAdBlockingEnabled", "annoyancesBlockingEnabled", "trackingProtectionEnabled", "LX4/a;", "colorStrategy", "<init>", "(Lp1/d;Ljava/lang/Integer;Lq1/a;Ljava/util/Map;ZZZZZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lp1/d;", "f", "()Lp1/d;", "b", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "c", "Lq1/a;", DateTokenConverter.CONVERTER_KEY, "()Lq1/a;", "Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/Map;", "Z", "g", "()Z", "h", "j", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final FilterWithMeta filterWithMeta;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer filterRulesCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final LocalizationInfo filterLocalization;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Map<FilterTag, LocalizationInfo> tags;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean languageSpecificAdBlockingEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean annoyancesBlockingEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean trackingProtectionEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(FilterWithMeta filterWithMeta, Integer num, LocalizationInfo localizationInfo, Map<FilterTag, LocalizationInfo> tags, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(tags, "tags");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.filterWithMeta = filterWithMeta;
            this.filterRulesCount = num;
            this.filterLocalization = localizationInfo;
            this.tags = tags;
            this.fullFunctionalityAvailable = z9;
            this.adBlockingEnabled = z10;
            this.languageSpecificAdBlockingEnabled = z11;
            this.annoyancesBlockingEnabled = z12;
            this.trackingProtectionEnabled = z13;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAnnoyancesBlockingEnabled() {
            return this.annoyancesBlockingEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final LocalizationInfo getFilterLocalization() {
            return this.filterLocalization;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getFilterRulesCount() {
            return this.filterRulesCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.filterWithMeta, configuration.filterWithMeta) && Intrinsics3.m34262b(this.filterRulesCount, configuration.filterRulesCount) && Intrinsics3.m34262b(this.filterLocalization, configuration.filterLocalization) && Intrinsics3.m34262b(this.tags, configuration.tags) && this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && this.adBlockingEnabled == configuration.adBlockingEnabled && this.languageSpecificAdBlockingEnabled == configuration.languageSpecificAdBlockingEnabled && this.annoyancesBlockingEnabled == configuration.annoyancesBlockingEnabled && this.trackingProtectionEnabled == configuration.trackingProtectionEnabled && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final FilterWithMeta getFilterWithMeta() {
            return this.filterWithMeta;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getLanguageSpecificAdBlockingEnabled() {
            return this.languageSpecificAdBlockingEnabled;
        }

        public int hashCode() {
            FilterWithMeta filterWithMeta = this.filterWithMeta;
            int iHashCode = (filterWithMeta == null ? 0 : filterWithMeta.hashCode()) * 31;
            Integer num = this.filterRulesCount;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            LocalizationInfo localizationInfo = this.filterLocalization;
            return ((((((((((((((iHashCode2 + (localizationInfo != null ? localizationInfo.hashCode() : 0)) * 31) + this.tags.hashCode()) * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + Boolean.hashCode(this.adBlockingEnabled)) * 31) + Boolean.hashCode(this.languageSpecificAdBlockingEnabled)) * 31) + Boolean.hashCode(this.annoyancesBlockingEnabled)) * 31) + Boolean.hashCode(this.trackingProtectionEnabled)) * 31) + this.colorStrategy.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public final Map<FilterTag, LocalizationInfo> m6217i() {
            return this.tags;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getTrackingProtectionEnabled() {
            return this.trackingProtectionEnabled;
        }

        public String toString() {
            return "Configuration(filterWithMeta=" + this.filterWithMeta + ", filterRulesCount=" + this.filterRulesCount + ", filterLocalization=" + this.filterLocalization + ", tags=" + this.tags + ", fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", adBlockingEnabled=" + this.adBlockingEnabled + ", languageSpecificAdBlockingEnabled=" + this.languageSpecificAdBlockingEnabled + ", annoyancesBlockingEnabled=" + this.annoyancesBlockingEnabled + ", trackingProtectionEnabled=" + this.trackingProtectionEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.x$b */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\u000bB\u001f\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"LI2/x$b;", "", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "currentFilter", "<init>", "(Ljava/util/List;Lp1/d;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lp1/d;", "()Lp1/d;", "LI2/x$b$a;", "LI2/x$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<FilterWithMeta> annoyanceFiltersWithoutConsent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final FilterWithMeta currentFilter;

        /* JADX INFO: renamed from: I2.x$b$a */
        /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LI2/x$b$a;", "LI2/x$b;", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "currentFilter", "<init>", "(Ljava/util/List;Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent, FilterWithMeta currentFilter) {
                super(annoyanceFiltersWithoutConsent, currentFilter, null);
                Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
                Intrinsics3.m34267g(currentFilter, "currentFilter");
            }
        }

        /* JADX INFO: renamed from: I2.x$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LI2/x$b$b;", "LI2/x$b;", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "currentFilter", "<init>", "(Ljava/util/List;Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10927b extends b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10927b(List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent, FilterWithMeta currentFilter) {
                super(annoyanceFiltersWithoutConsent, currentFilter, null);
                Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
                Intrinsics3.m34267g(currentFilter, "currentFilter");
            }
        }

        public /* synthetic */ b(List list, FilterWithMeta filterWithMeta, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, filterWithMeta);
        }

        /* JADX INFO: renamed from: a */
        public final List<FilterWithMeta> m6219a() {
            return this.annoyanceFiltersWithoutConsent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FilterWithMeta getCurrentFilter() {
            return this.currentFilter;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends FilterWithMeta> list, FilterWithMeta filterWithMeta) {
            this.annoyanceFiltersWithoutConsent = list;
            this.currentFilter = filterWithMeta;
        }
    }

    /* JADX INFO: renamed from: I2.x$c */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5237a;

        static {
            int[] iArr = new int[FilterGroup.values().length];
            try {
                iArr[FilterGroup.Ads.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterGroup.Other.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterGroup.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterGroup.Language.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterGroup.Privacy.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterGroup.Social.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterGroup.Annoyances.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FilterGroup.Security.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f5237a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.x$d */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5239i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10) {
            super(0);
            this.f5239i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterDetailsViewModel.this.m6200g(this.f5239i);
        }
    }

    /* JADX INFO: renamed from: I2.x$e */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f5241i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FilterWithMeta filterWithMeta) {
            super(0);
            this.f5241i = filterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterDetailsViewModel.this.filteringManager.mo16572qb(this.f5241i);
        }
    }

    /* JADX INFO: renamed from: I2.x$f */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5243i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(0);
            this.f5243i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterDetailsViewModel.this.filteringManager.mo16528c6(true);
            FilterDetailsViewModel.this.m6200g(this.f5243i);
        }
    }

    /* JADX INFO: renamed from: I2.x$g */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f5245i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(FilterWithMeta filterWithMeta) {
            super(0);
            this.f5245i = filterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Set<Integer> setMo16568p7 = FilterDetailsViewModel.this.filteringManager.mo16568p7();
            List<FilterWithMeta> listMo16512X5 = FilterDetailsViewModel.this.filteringManager.mo16512X5(FilterGroup.Annoyances);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo16512X5) {
                if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (true ^ setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj2).m37226b()))) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                FilterDetailsViewModel.this.m6198e().postValue(new b.a(arrayList2, this.f5245i));
            } else {
                FilterDetailsViewModel.this.filteringManager.mo16484H7(true);
                FilterDetailsViewModel.this.m6200g(this.f5245i.m37226b());
            }
        }
    }

    /* JADX INFO: renamed from: I2.x$h */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f5247i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<Integer> list) {
            super(0);
            this.f5247i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterDetailsViewModel.this.filteringManager.mo16490L9(this.f5247i);
        }
    }

    /* JADX INFO: renamed from: I2.x$i */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f5249i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5250j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(FilterWithMeta filterWithMeta, boolean z9) {
            super(0);
            this.f5249i = filterWithMeta;
            this.f5250j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (FilterExtensions.m38036b(FilterDetailsViewModel.this.filteringManager, this.f5249i, this.f5250j)) {
                FilterDetailsViewModel.this.m6198e().postValue(new b.C10927b(CollectionsJVM.m28616e(this.f5249i), this.f5249i));
            } else {
                FilterDetailsViewModel.this.filteringManager.mo16513Y9(this.f5249i, this.f5250j);
                FilterDetailsViewModel.this.m6200g(this.f5249i.m37226b());
            }
        }
    }

    /* JADX INFO: renamed from: I2.x$j */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5252i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i10) {
            super(0);
            this.f5252i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterDetailsViewModel.this.filteringManager.mo16532e9(true);
            FilterDetailsViewModel.this.m6199f(this.f5252i);
        }
    }

    /* JADX INFO: renamed from: I2.x$k */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5254i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10) {
            super(0);
            this.f5254i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterDetailsViewModel.this.filteringManager.mo16585ub(true);
            FilterDetailsViewModel.this.m6200g(this.f5254i);
        }
    }

    /* JADX INFO: renamed from: I2.x$l */
    /* JADX INFO: compiled from: FilterDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5256i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5257j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10, boolean z9) {
            super(0);
            this.f5256i = i10;
            this.f5257j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterWithMeta filterWithMetaMo16488L3 = FilterDetailsViewModel.this.filteringManager.mo16488L3(this.f5256i);
            if (filterWithMetaMo16488L3 != null) {
                FilterDetailsViewModel filterDetailsViewModel = FilterDetailsViewModel.this;
                filterDetailsViewModel.filteringManager.mo16463A6(filterWithMetaMo16488L3, this.f5257j);
            }
        }
    }

    public FilterDetailsViewModel(FilteringManager filteringManager, LocalizationManager localizationManager, PlusManager plusManager, Threading threading) {
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.localizationManager = localizationManager;
        this.plusManager = plusManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.consentDialogConfigurationLiveData = new RealTimeLiveData();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("filters-details-view-model");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6196c(FilterWithMeta filterWithMeta) {
        Filter2 filter;
        FilterGroup group = (filterWithMeta == null || (filter = filterWithMeta.getFilter()) == null) ? null : filter.getGroup();
        switch (group == null ? -1 : c.f5237a[group.ordinal()]) {
            case -1:
            case 8:
                return true;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
                return this.filteringManager.mo16565p0();
            case 4:
                return this.filteringManager.mo16565p0() && this.filteringManager.mo16506T0();
            case 5:
                return this.filteringManager.mo16485I2();
            case 6:
            case 7:
                return this.filteringManager.mo16583u();
        }
    }

    /* JADX INFO: renamed from: d */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6197d() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: e */
    public final MutableLiveData<b> m6198e() {
        return this.consentDialogConfigurationLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final void m6199f(int id) {
        this.singleThread.mo34931d(new d(id));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX INFO: renamed from: g */
    public final void m6200g(int id) {
        Map mapM28278h;
        boolean z9;
        FilterMeta meta;
        Filter2 filter;
        List<FilterTag> listM37208l;
        LocalizationInfo localizationInfoMo37178j0;
        FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(id);
        Integer numMo16579t0 = this.filteringManager.mo16579t0(id);
        OptionalHolder<Configuration> optionalHolder = this.configurationHolder;
        LocalizationInfo localizationInfoMo37175P0 = this.localizationManager.mo37175P0(id);
        if (filterWithMetaMo16488L3 == null || (filter = filterWithMetaMo16488L3.getFilter()) == null || (listM37208l = filter.m37208l()) == null) {
            mapM28278h = Maps2.m28278h();
        } else {
            Map mapM28273c = MapsJVM.m28273c();
            for (Object obj : listM37208l) {
                if (obj != null && (localizationInfoMo37178j0 = this.localizationManager.mo37178j0(((FilterTag) obj).getId())) != null) {
                    mapM28273c.put(obj, localizationInfoMo37178j0);
                }
            }
            mapM28278h = MapsJVM.m28272b(mapM28273c);
            if (mapM28278h == null) {
                mapM28278h = Maps2.m28278h();
            }
        }
        Map map = mapM28278h;
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, PlusManager.a.C10938a.f5926a, null, 2, null));
        boolean zMo16565p0 = this.filteringManager.mo16565p0();
        boolean zMo16506T0 = this.filteringManager.mo16506T0();
        boolean zMo16583u = this.filteringManager.mo16583u();
        boolean zMo16485I2 = this.filteringManager.mo16485I2();
        if (m6196c(filterWithMetaMo16488L3) && filterWithMetaMo16488L3 != null && (meta = filterWithMetaMo16488L3.getMeta()) != null) {
            z9 = meta.getEnabled();
        }
        optionalHolder.m1367e(new Configuration(filterWithMetaMo16488L3, numMo16579t0, localizationInfoMo37175P0, map, zM7806a, zMo16565p0, zMo16506T0, zMo16583u, zMo16485I2, ViewColorStrategyExtensions.m13529j(z9)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: h */
    public final void m6201h(FilterWithMeta filterWithMeta) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        WorkExecutor2.m34992a(this.singleThread, new e(filterWithMeta)).m35048c();
    }

    /* JADX INFO: renamed from: i */
    public final void m6202i(int id) {
        this.singleThread.mo34931d(new f(id));
    }

    /* JADX INFO: renamed from: j */
    public final void m6203j(FilterWithMeta filterWithMeta) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        this.singleThread.mo34931d(new g(filterWithMeta));
    }

    /* JADX INFO: renamed from: k */
    public final void m6204k(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        this.singleThread.mo34931d(new h(filterIds));
    }

    /* JADX INFO: renamed from: l */
    public final void m6205l(FilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        this.singleThread.mo34931d(new i(filterWithMeta, enabled));
    }

    /* JADX INFO: renamed from: m */
    public final void m6206m(int id) {
        this.singleThread.mo34931d(new j(id));
    }

    /* JADX INFO: renamed from: n */
    public final void m6207n(int id) {
        this.singleThread.mo34931d(new k(id));
    }

    /* JADX INFO: renamed from: o */
    public final void m6208o(int id, boolean trusted) {
        this.singleThread.mo34931d(new l(id, trusted));
    }
}
