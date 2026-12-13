package p554I2;

import android.net.Uri;
import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p030D.FilterRemovalResult;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p139N8.Charsets;
import p139N8.Strings2;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p367i7.Comparisons;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterWithMeta;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p483t2.FilterExtensions;
import p488t7.InterfaceC10177a;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.z, reason: use source file name */
/* JADX INFO: compiled from: FiltersGroupViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002cFB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J%\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 J%\u0010%\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001a¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020#2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b3\u0010\u0014J\r\u00104\u001a\u00020\u001a¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u00020\u00122\f\u00107\u001a\b\u0012\u0004\u0012\u00020!06¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0012H\u0014¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u001aH\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020#H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020#2\u0006\u0010,\u001a\u00020#H\u0002¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020O0N8\u0006¢\u0006\f\n\u0004\b*\u0010P\u001a\u0004\bQ\u0010RR#\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0U0T8\u0006¢\u0006\f\n\u0004\b%\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010[R&\u0010_\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020!060]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010^R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010a¨\u0006d"}, m34209d2 = {"LI2/z;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp0/a;", "localizationManager", "LK0/a;", "plusManager", "Ll4/c;", "fsAdapter", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp0/a;LK0/a;Ll4/c;LJ3/t;Lm3/N;)V", "Lcom/adguard/android/model/filter/FilterGroup;", "filterGroup", "Le7/E;", "w", "(Lcom/adguard/android/model/filter/FilterGroup;)V", "s", "t", "x", "Lp1/d;", "filterWithMeta", "", "enabled", "v", "(Lcom/adguard/android/model/filter/FilterGroup;Lp1/d;Z)V", "LD/c;", "r", "(Lp1/d;)LD/c;", "", "index", "", "filterBody", "g", "(Lp1/d;ILjava/lang/String;)V", "LD/a;", "filterInfo", "trusted", "f", "(LD/a;Z)V", "url", "p", "(Ljava/lang/String;)V", "Lp1/a;", "filter", "l", "(Lp1/a;)Ljava/lang/String;", "n", "q", "()Z", "", "filterIds", "u", "(Ljava/util/List;)V", "onCleared", "()V", "showErrorSnack", "o", "(Lcom/adguard/android/model/filter/FilterGroup;Z)V", "fullFunctionalityAvailable", IntegerTokenConverter.CONVERTER_KEY, "(ZLcom/adguard/android/model/filter/FilterGroup;)Z", "m", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)Ljava/lang/String;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "Lp0/a;", DateTokenConverter.CONVERTER_KEY, "LK0/a;", "e", "Ll4/c;", "Landroidx/lifecycle/MutableLiveData;", "LI2/z$b;", "Landroidx/lifecycle/MutableLiveData;", "k", "()Landroidx/lifecycle/MutableLiveData;", "consentDialogConfigurationLiveData", "Lg5/l;", "LC5/b;", "LI2/z$a;", "Lg5/l;", "j", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "", "Ljava/util/Map;", "initialFiltersOrderMap", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersGroupViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData<b> consentDialogConfigurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Map<FilterGroup, List<Integer>> initialFiltersOrderMap;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.z$a, reason: from toString */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b\u001f\u0010%R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b&\u0010%R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010%R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010%R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b#\u0010*R\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010%¨\u0006-"}, m34209d2 = {"LI2/z$a;", "", "Lcom/adguard/android/model/filter/FilterGroup;", "filterGroup", "", "Lp1/d;", "filtersWithMetaList", "", "adBlockingEnabled", "annoyancesBlockingEnabled", "languageSpecificAdBlockingEnabled", "trackingProtectionEnabled", "fullFunctionalityAvailable", "LX4/a;", "colorStrategy", "showErrorSnack", "<init>", "(Lcom/adguard/android/model/filter/FilterGroup;Ljava/util/List;ZZZZZLX4/a;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/model/filter/FilterGroup;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/model/filter/FilterGroup;", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", "c", "Z", "()Z", "g", "f", "h", "LX4/a;", "()LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "getShowErrorSnack", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final FilterGroup filterGroup;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<FilterWithMeta> filtersWithMetaList;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean annoyancesBlockingEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean languageSpecificAdBlockingEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean trackingProtectionEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean showErrorSnack;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(FilterGroup filterGroup, List<? extends FilterWithMeta> filtersWithMetaList, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, ColorStrategy colorStrategy, boolean z14) {
            Intrinsics3.m34267g(filterGroup, "filterGroup");
            Intrinsics3.m34267g(filtersWithMetaList, "filtersWithMetaList");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.filterGroup = filterGroup;
            this.filtersWithMetaList = filtersWithMetaList;
            this.adBlockingEnabled = z9;
            this.annoyancesBlockingEnabled = z10;
            this.languageSpecificAdBlockingEnabled = z11;
            this.trackingProtectionEnabled = z12;
            this.fullFunctionalityAvailable = z13;
            this.colorStrategy = colorStrategy;
            this.showErrorSnack = z14;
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
        public final FilterGroup getFilterGroup() {
            return this.filterGroup;
        }

        /* JADX INFO: renamed from: e */
        public final List<FilterWithMeta> m6247e() {
            return this.filtersWithMetaList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.filterGroup == configuration.filterGroup && Intrinsics3.m34262b(this.filtersWithMetaList, configuration.filtersWithMetaList) && this.adBlockingEnabled == configuration.adBlockingEnabled && this.annoyancesBlockingEnabled == configuration.annoyancesBlockingEnabled && this.languageSpecificAdBlockingEnabled == configuration.languageSpecificAdBlockingEnabled && this.trackingProtectionEnabled == configuration.trackingProtectionEnabled && this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && this.colorStrategy == configuration.colorStrategy && this.showErrorSnack == configuration.showErrorSnack;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getLanguageSpecificAdBlockingEnabled() {
            return this.languageSpecificAdBlockingEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getTrackingProtectionEnabled() {
            return this.trackingProtectionEnabled;
        }

        public int hashCode() {
            return (((((((((((((((this.filterGroup.hashCode() * 31) + this.filtersWithMetaList.hashCode()) * 31) + Boolean.hashCode(this.adBlockingEnabled)) * 31) + Boolean.hashCode(this.annoyancesBlockingEnabled)) * 31) + Boolean.hashCode(this.languageSpecificAdBlockingEnabled)) * 31) + Boolean.hashCode(this.trackingProtectionEnabled)) * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + this.colorStrategy.hashCode()) * 31) + Boolean.hashCode(this.showErrorSnack);
        }

        public String toString() {
            return "Configuration(filterGroup=" + this.filterGroup + ", filtersWithMetaList=" + this.filtersWithMetaList + ", adBlockingEnabled=" + this.adBlockingEnabled + ", annoyancesBlockingEnabled=" + this.annoyancesBlockingEnabled + ", languageSpecificAdBlockingEnabled=" + this.languageSpecificAdBlockingEnabled + ", trackingProtectionEnabled=" + this.trackingProtectionEnabled + ", fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", colorStrategy=" + this.colorStrategy + ", showErrorSnack=" + this.showErrorSnack + ")";
        }
    }

    /* JADX INFO: renamed from: I2.z$b */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\fB!\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LI2/z$b;", "", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "Lcom/adguard/android/model/filter/FilterGroup;", "currentFilterGroup", "<init>", "(Ljava/util/List;Lcom/adguard/android/model/filter/FilterGroup;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lcom/adguard/android/model/filter/FilterGroup;", "getCurrentFilterGroup", "()Lcom/adguard/android/model/filter/FilterGroup;", "LI2/z$b$a;", "LI2/z$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<FilterWithMeta> annoyanceFiltersWithoutConsent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final FilterGroup currentFilterGroup;

        /* JADX INFO: renamed from: I2.z$b$a */
        /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/z$b$a;", "LI2/z$b;", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "Lcom/adguard/android/model/filter/FilterGroup;", "currentFilterGroup", "<init>", "(Ljava/util/List;Lcom/adguard/android/model/filter/FilterGroup;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent, FilterGroup filterGroup) {
                super(annoyanceFiltersWithoutConsent, filterGroup, null);
                Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
            }
        }

        /* JADX INFO: renamed from: I2.z$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/z$b$b;", "LI2/z$b;", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "Lcom/adguard/android/model/filter/FilterGroup;", "currentFilterGroup", "<init>", "(Ljava/util/List;Lcom/adguard/android/model/filter/FilterGroup;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10928b extends b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10928b(List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent, FilterGroup filterGroup) {
                super(annoyanceFiltersWithoutConsent, filterGroup, null);
                Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
            }
        }

        public /* synthetic */ b(List list, FilterGroup filterGroup, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, filterGroup);
        }

        /* JADX INFO: renamed from: a */
        public final List<FilterWithMeta> m6251a() {
            return this.annoyanceFiltersWithoutConsent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends FilterWithMeta> list, FilterGroup filterGroup) {
            this.annoyanceFiltersWithoutConsent = list;
            this.currentFilterGroup = filterGroup;
        }
    }

    /* JADX INFO: renamed from: I2.z$c */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5278a;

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
                iArr[FilterGroup.Language.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterGroup.Social.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterGroup.Annoyances.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterGroup.Custom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterGroup.Privacy.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FilterGroup.Security.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f5278a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.z$d */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterInfo f5280i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5281j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FilterInfo filterInfo, boolean z9) {
            super(0);
            this.f5280i = filterInfo;
            this.f5281j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupViewModel.this.m6233o(FilterGroup.Custom, FiltersGroupViewModel.this.filteringManager.mo16574r5(this.f5280i, this.f5281j) != null);
        }
    }

    /* JADX INFO: renamed from: I2.z$e */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f5283i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f5284j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f5285k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FilterWithMeta filterWithMeta, int i10, String str) {
            super(0);
            this.f5283i = filterWithMeta;
            this.f5284j = i10;
            this.f5285k = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (FiltersGroupViewModel.this.filteringManager.mo16526c4(this.f5283i, this.f5284j, this.f5285k) != null) {
                FiltersGroupViewModel.this.m6233o(FilterGroup.Custom, false);
            }
        }
    }

    /* JADX INFO: renamed from: I2.z$f */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f5287i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FilterGroup filterGroup) {
            super(0);
            this.f5287i = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupViewModel.this.m6233o(this.f5287i, false);
        }
    }

    /* JADX INFO: renamed from: I2.z$g */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Boolean.valueOf(!((FilterWithMeta) t10).getMeta().getEnabled()), Boolean.valueOf(!((FilterWithMeta) t11).getMeta().getEnabled()));
        }
    }

    /* JADX INFO: renamed from: I2.z$h */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Comparator f5288e;

        public h(Comparator comparator) {
            this.f5288e = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f5288e.compare(t10, t11);
            return iCompare != 0 ? iCompare : Comparisons.m29845d(Integer.valueOf(((FilterWithMeta) t10).getFilter().getDisplayOrder()), Integer.valueOf(((FilterWithMeta) t11).getFilter().getDisplayOrder()));
        }
    }

    /* JADX INFO: renamed from: I2.z$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List f5289e;

        public i(List list) {
            this.f5289e = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Integer.valueOf(this.f5289e.indexOf(Integer.valueOf(((FilterWithMeta) t10).getFilter().getId()))), Integer.valueOf(this.f5289e.indexOf(Integer.valueOf(((FilterWithMeta) t11).getFilter().getId()))));
        }
    }

    /* JADX INFO: renamed from: I2.z$j */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5290e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FiltersGroupViewModel f5291i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, FiltersGroupViewModel filtersGroupViewModel) {
            super(0);
            this.f5290e = str;
            this.f5291i = filtersGroupViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws IOException {
            if (!Urlizer.f41809a.m39970h(this.f5290e)) {
                this.f5291i.filteringManager.mo16564o3(this.f5290e);
            } else {
                this.f5291i.filteringManager.mo16564o3(this.f5291i.m6226h(this.f5290e));
            }
        }
    }

    /* JADX INFO: renamed from: I2.z$k */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD/c;", "a", "()LD/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<FilterRemovalResult> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f5293i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(FilterWithMeta filterWithMeta) {
            super(0);
            this.f5293i = filterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterRemovalResult invoke() {
            return FiltersGroupViewModel.this.filteringManager.mo16572qb(this.f5293i);
        }
    }

    /* JADX INFO: renamed from: I2.z$l */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f5295i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(FilterGroup filterGroup) {
            super(0);
            this.f5295i = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupViewModel.this.filteringManager.mo16528c6(true);
            FiltersGroupViewModel.this.m6233o(this.f5295i, false);
        }
    }

    /* JADX INFO: renamed from: I2.z$m */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f5297i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(FilterGroup filterGroup) {
            super(0);
            this.f5297i = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Set<Integer> setMo16568p7 = FiltersGroupViewModel.this.filteringManager.mo16568p7();
            List<FilterWithMeta> listMo16512X5 = FiltersGroupViewModel.this.filteringManager.mo16512X5(FilterGroup.Annoyances);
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
                FiltersGroupViewModel.this.m6229k().postValue(new b.a(arrayList2, this.f5297i));
            } else {
                FiltersGroupViewModel.this.filteringManager.mo16484H7(true);
                FiltersGroupViewModel.this.m6233o(this.f5297i, false);
            }
        }
    }

    /* JADX INFO: renamed from: I2.z$n */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f5299i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<Integer> list) {
            super(0);
            this.f5299i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupViewModel.this.filteringManager.mo16490L9(this.f5299i);
        }
    }

    /* JADX INFO: renamed from: I2.z$o */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f5301i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5302j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FilterGroup f5303k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(FilterWithMeta filterWithMeta, boolean z9, FilterGroup filterGroup) {
            super(0);
            this.f5301i = filterWithMeta;
            this.f5302j = z9;
            this.f5303k = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (FilterExtensions.m38036b(FiltersGroupViewModel.this.filteringManager, this.f5301i, this.f5302j)) {
                FiltersGroupViewModel.this.m6229k().postValue(new b.C10928b(CollectionsJVM.m28616e(this.f5301i), this.f5301i.getFilter().getGroup()));
            } else {
                FiltersGroupViewModel.this.filteringManager.mo16513Y9(this.f5301i, this.f5302j);
                FiltersGroupViewModel.this.m6233o(this.f5303k, false);
            }
        }
    }

    /* JADX INFO: renamed from: I2.z$p */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f5305i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(FilterGroup filterGroup) {
            super(0);
            this.f5305i = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupViewModel.this.filteringManager.mo16532e9(true);
            FiltersGroupViewModel.this.m6233o(this.f5305i, false);
        }
    }

    /* JADX INFO: renamed from: I2.z$q */
    /* JADX INFO: compiled from: FiltersGroupViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f5307i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(FilterGroup filterGroup) {
            super(0);
            this.f5307i = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupViewModel.this.filteringManager.mo16585ub(true);
            FiltersGroupViewModel.this.m6233o(this.f5307i, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FiltersGroupViewModel(FilteringManager filteringManager, LocalizationManager localizationManager, PlusManager plusManager, InterfaceC9494c fsAdapter, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.localizationManager = localizationManager;
        this.plusManager = plusManager;
        this.fsAdapter = fsAdapter;
        this.consentDialogConfigurationLiveData = new RealTimeLiveData();
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.initialFiltersOrderMap = new LinkedHashMap();
        this.singleThread = threading.mo34954b("filters-group");
    }

    /* JADX INFO: renamed from: f */
    public final void m6224f(FilterInfo filterInfo, boolean trusted) {
        Intrinsics3.m34267g(filterInfo, "filterInfo");
        this.singleThread.mo34931d(new d(filterInfo, trusted));
    }

    /* JADX INFO: renamed from: g */
    public final void m6225g(FilterWithMeta filterWithMeta, int index, String filterBody) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        Intrinsics3.m34267g(filterBody, "filterBody");
        WorkExecutor2.m34992a(this.singleThread, new e(filterWithMeta, index, filterBody)).m35048c();
    }

    /* JADX INFO: renamed from: h */
    public final String m6226h(String url) throws IOException {
        String strM6231m = m6231m();
        InterfaceC9496e interfaceC9496eMo9414k = this.fsAdapter.mo9414k(m6231m());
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
        if (Strings2.m9018P(strM6231m, "://", false, 2, null)) {
            return strM6231m;
        }
        return "file://" + strM6231m;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6227i(boolean fullFunctionalityAvailable, FilterGroup filterGroup) {
        switch (c.f5278a[filterGroup.ordinal()]) {
            case 1:
            case 2:
                return this.filteringManager.mo16565p0();
            case 3:
                return this.filteringManager.mo16565p0() && this.filteringManager.mo16506T0();
            case 4:
            case 5:
                return this.filteringManager.mo16583u();
            case 6:
                return this.filteringManager.mo16565p0() && fullFunctionalityAvailable;
            case 7:
                return this.filteringManager.mo16485I2() && fullFunctionalityAvailable;
            case 8:
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6228j() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final MutableLiveData<b> m6229k() {
        return this.consentDialogConfigurationLiveData;
    }

    /* JADX INFO: renamed from: l */
    public final String m6230l(Filter2 filter) {
        Intrinsics3.m34267g(filter, "filter");
        return FilterExtensions.m38037c(this.localizationManager, filter);
    }

    /* JADX INFO: renamed from: m */
    public final String m6231m() {
        return this.fsAdapter.mo9405b().mo34366a() + "/temp_filter";
    }

    /* JADX INFO: renamed from: n */
    public final void m6232n(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "filterGroup");
        this.singleThread.mo34931d(new f(filterGroup));
    }

    /* JADX INFO: renamed from: o */
    public final void m6233o(FilterGroup filterGroup, boolean showErrorSnack) {
        boolean zM6235q = m6235q();
        List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(filterGroup);
        Map<FilterGroup, List<Integer>> map = this.initialFiltersOrderMap;
        List<Integer> list = map.get(filterGroup);
        if (list == null) {
            List listM28185S0 = _Collections.m28185S0(listMo16512X5, new h(new g()));
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28185S0, 10));
            Iterator it = listM28185S0.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).getFilter().getId()));
            }
            map.put(filterGroup, arrayList);
            list = arrayList;
        }
        this.configurationHolder.m1367e(new Configuration(filterGroup, _Collections.m28185S0(listMo16512X5, new i(list)), this.filteringManager.mo16565p0(), this.filteringManager.mo16583u(), this.filteringManager.mo16506T0(), this.filteringManager.mo16485I2(), zM6235q, ViewColorStrategyExtensions.m13529j(m6227i(zM6235q, filterGroup)), showErrorSnack));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.fsAdapter.mo9415l(Uri.parse(m6231m()));
    }

    /* JADX INFO: renamed from: p */
    public final void m6234p(String url) {
        Intrinsics3.m34267g(url, "url");
        this.singleThread.mo34931d(new j(url, this));
    }

    /* JADX INFO: renamed from: q */
    public final boolean m6235q() {
        return PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, PlusManager.a.C10938a.f5926a, null, 2, null));
    }

    /* JADX INFO: renamed from: r */
    public final FilterRemovalResult m6236r(FilterWithMeta filterWithMeta) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        return (FilterRemovalResult) WorkExecutor2.m34992a(this.singleThread, new k(filterWithMeta)).m35048c();
    }

    /* JADX INFO: renamed from: s */
    public final void m6237s(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "filterGroup");
        this.singleThread.mo34931d(new l(filterGroup));
    }

    /* JADX INFO: renamed from: t */
    public final void m6238t(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "filterGroup");
        this.singleThread.mo34931d(new m(filterGroup));
    }

    /* JADX INFO: renamed from: u */
    public final void m6239u(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        this.singleThread.mo34931d(new n(filterIds));
    }

    /* JADX INFO: renamed from: v */
    public final void m6240v(FilterGroup filterGroup, FilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterGroup, "filterGroup");
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        this.singleThread.mo34931d(new o(filterWithMeta, enabled, filterGroup));
    }

    /* JADX INFO: renamed from: w */
    public final void m6241w(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "filterGroup");
        this.singleThread.mo34931d(new p(filterGroup));
    }

    /* JADX INFO: renamed from: x */
    public final void m6242x(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "filterGroup");
        this.singleThread.mo34931d(new q(filterGroup));
    }
}
