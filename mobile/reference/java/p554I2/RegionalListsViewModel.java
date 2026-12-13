package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p367i7.Comparisons;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p438p1.FilterTag;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.X, reason: use source file name */
/* JADX INFO: compiled from: RegionalListsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00020\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u001b\u0010\u0010J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m34209d2 = {"LI2/X;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V", "Lkotlin/Function1;", "", "", "getFiltersTitle", "Le7/E;", "k", "(Lkotlin/jvm/functions/Function1;)V", "", "enabled", "l", "(ZLkotlin/jvm/functions/Function1;)V", "Lp1/d;", "filtersWithMeta", "m", "(Ljava/util/List;Z)V", "f", "()V", IntegerTokenConverter.CONVERTER_KEY, "h", "()Ljava/util/List;", "j", "b", "Lcom/adguard/android/management/filtering/a;", "Lg5/l;", "LC5/b;", "LI2/X$a;", "c", "Lg5/l;", "g", "()Lg5/l;", "configurationLiveData", "Lm3/L;", DateTokenConverter.CONVERTER_KEY, "Lm3/L;", "singleThread", "e", "LC5/b;", "configurationHolder", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RegionalListsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: I2.X$a, reason: from toString */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u001dR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, m34209d2 = {"LI2/X$a;", "", "", "adBlockingEnabled", "LX4/a;", "colorStrategy", "languageSpecificAdBlockingEnabled", "", "LI2/X$b;", "languageSpecificRecommendedFilters", "<init>", "(ZLX4/a;ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "LX4/a;", "()LX4/a;", "c", "setLanguageSpecificAdBlockingEnabled", "(Z)V", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "()Ljava/util/List;", "setLanguageSpecificRecommendedFilters", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean languageSpecificAdBlockingEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public List<LanguageSpecificGroupsToShow> languageSpecificRecommendedFilters;

        public Configuration(boolean z9, ColorStrategy colorStrategy, boolean z10, List<LanguageSpecificGroupsToShow> languageSpecificRecommendedFilters) {
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(languageSpecificRecommendedFilters, "languageSpecificRecommendedFilters");
            this.adBlockingEnabled = z9;
            this.colorStrategy = colorStrategy;
            this.languageSpecificAdBlockingEnabled = z10;
            this.languageSpecificRecommendedFilters = languageSpecificRecommendedFilters;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getLanguageSpecificAdBlockingEnabled() {
            return this.languageSpecificAdBlockingEnabled;
        }

        /* JADX INFO: renamed from: d */
        public final List<LanguageSpecificGroupsToShow> m5340d() {
            return this.languageSpecificRecommendedFilters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.adBlockingEnabled == configuration.adBlockingEnabled && this.colorStrategy == configuration.colorStrategy && this.languageSpecificAdBlockingEnabled == configuration.languageSpecificAdBlockingEnabled && Intrinsics3.m34262b(this.languageSpecificRecommendedFilters, configuration.languageSpecificRecommendedFilters);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.adBlockingEnabled) * 31) + this.colorStrategy.hashCode()) * 31) + Boolean.hashCode(this.languageSpecificAdBlockingEnabled)) * 31) + this.languageSpecificRecommendedFilters.hashCode();
        }

        public String toString() {
            return "Configuration(adBlockingEnabled=" + this.adBlockingEnabled + ", colorStrategy=" + this.colorStrategy + ", languageSpecificAdBlockingEnabled=" + this.languageSpecificAdBlockingEnabled + ", languageSpecificRecommendedFilters=" + this.languageSpecificRecommendedFilters + ")";
        }
    }

    /* JADX INFO: renamed from: I2.X$b, reason: from toString */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"LI2/X$b;", "", "", "title", "", "Lp1/d;", "filters", "LC5/a;", "", "enabled", "<init>", "(Ljava/lang/String;Ljava/util/List;LC5/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/util/List;", "()Ljava/util/List;", "LC5/a;", "()LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class LanguageSpecificGroupsToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<FilterWithMeta> filters;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Holder<Boolean> enabled;

        /* JADX WARN: Multi-variable type inference failed */
        public LanguageSpecificGroupsToShow(String title, List<? extends FilterWithMeta> filters, Holder<Boolean> enabled) {
            Intrinsics3.m34267g(title, "title");
            Intrinsics3.m34267g(filters, "filters");
            Intrinsics3.m34267g(enabled, "enabled");
            this.title = title;
            this.filters = filters;
            this.enabled = enabled;
        }

        /* JADX INFO: renamed from: a */
        public final Holder<Boolean> m5341a() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: b */
        public final List<FilterWithMeta> m5342b() {
            return this.filters;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LanguageSpecificGroupsToShow)) {
                return false;
            }
            LanguageSpecificGroupsToShow languageSpecificGroupsToShow = (LanguageSpecificGroupsToShow) other;
            return Intrinsics3.m34262b(this.title, languageSpecificGroupsToShow.title) && Intrinsics3.m34262b(this.filters, languageSpecificGroupsToShow.filters) && Intrinsics3.m34262b(this.enabled, languageSpecificGroupsToShow.enabled);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.filters.hashCode()) * 31) + this.enabled.hashCode();
        }

        public String toString() {
            return "LanguageSpecificGroupsToShow(title=" + this.title + ", filters=" + this.filters + ", enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: I2.X$c */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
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
            RegionalListsViewModel.this.filteringManager.mo16555k4(RegionalListsViewModel.this.m5331h(), false);
        }
    }

    /* JADX INFO: renamed from: I2.X$d */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<List<String>, String> f4226i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super List<String>, String> function1) {
            super(0);
            this.f4226i = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RegionalListsViewModel.this.m5333j(this.f4226i);
        }
    }

    /* JADX INFO: renamed from: I2.X$e */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Boolean.valueOf(!((LanguageSpecificGroupsToShow) t10).m5341a().m1361a().booleanValue()), Boolean.valueOf(!((LanguageSpecificGroupsToShow) t11).m5341a().m1361a().booleanValue()));
        }
    }

    /* JADX INFO: renamed from: I2.X$f */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Comparator f4227e;

        public f(Comparator comparator) {
            this.f4227e = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f4227e.compare(t10, t11);
            return iCompare != 0 ? iCompare : Comparisons.m29845d(((LanguageSpecificGroupsToShow) t10).getTitle(), ((LanguageSpecificGroupsToShow) t11).getTitle());
        }
    }

    /* JADX INFO: renamed from: I2.X$g */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<List<String>, String> f4229i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super List<String>, String> function1) {
            super(0);
            this.f4229i = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RegionalListsViewModel.this.filteringManager.mo16528c6(true);
            RegionalListsViewModel.this.m5333j(this.f4229i);
        }
    }

    /* JADX INFO: renamed from: I2.X$h */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4231i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<List<String>, String> f4232j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(boolean z9, Function1<? super List<String>, String> function1) {
            super(0);
            this.f4231i = z9;
            this.f4232j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RegionalListsViewModel.this.filteringManager.mo16532e9(this.f4231i);
            RegionalListsViewModel.this.m5333j(this.f4232j);
        }
    }

    /* JADX INFO: renamed from: I2.X$i */
    /* JADX INFO: compiled from: RegionalListsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<FilterWithMeta> f4234i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4235j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<? extends FilterWithMeta> list, boolean z9) {
            super(0);
            this.f4234i = list;
            this.f4235j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RegionalListsViewModel.this.filteringManager.mo16555k4(this.f4234i, this.f4235j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegionalListsViewModel(FilteringManager filteringManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("regional-lists-view-model");
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m5329f() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5330g() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final List<FilterWithMeta> m5331h() {
        Object next;
        FilterGroup[] filterGroupArrValues = FilterGroup.values();
        ArrayList arrayList = new ArrayList();
        for (FilterGroup filterGroup : filterGroupArrValues) {
            List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(filterGroup);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listMo16512X5) {
                FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
                if (filterWithMeta.getFilter().m37206j()) {
                    Iterator<T> it = filterWithMeta.getFilter().m37208l().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((FilterTag) next).m37220c());
                    if (next != null) {
                        arrayList2.add(obj);
                    }
                }
            }
            MutableCollections.m28640C(arrayList, arrayList2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final void m5332i(Function1<? super List<String>, String> getFiltersTitle) {
        Intrinsics3.m34267g(getFiltersTitle, "getFiltersTitle");
        this.singleThread.mo34931d(new d(getFiltersTitle));
    }

    /* JADX INFO: renamed from: j */
    public final void m5333j(Function1<? super List<String>, String> getFiltersTitle) {
        boolean z9;
        List<FilterWithMeta> listM5331h = m5331h();
        HashMap map = new HashMap();
        for (FilterWithMeta filterWithMeta : listM5331h) {
            List<FilterTag> listM37202f = filterWithMeta.getFilter().m37202f();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM37202f, 10));
            Iterator<T> it = listM37202f.iterator();
            while (it.hasNext()) {
                arrayList.add(((FilterTag) it.next()).m37219b());
            }
            Object arrayList2 = map.get(arrayList);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(arrayList, arrayList2);
            }
            ((List) arrayList2).add(filterWithMeta);
        }
        ArrayList arrayList3 = new ArrayList(map.size());
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            z9 = false;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
            String strInvoke = getFiltersTitle.invoke(entry.getKey());
            List list = (List) entry.getValue();
            Iterable iterable = (Iterable) entry.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    if (((FilterWithMeta) it3.next()).getMeta().getEnabled()) {
                        z9 = true;
                        break;
                    }
                }
            }
            LanguageSpecificGroupsToShow languageSpecificGroupsToShow = new LanguageSpecificGroupsToShow(strInvoke, list, new Holder(Boolean.valueOf(z9)));
            optionalHolder.m1367e(languageSpecificGroupsToShow);
            arrayList3.add(languageSpecificGroupsToShow);
        }
        List listM28185S0 = _Collections.m28185S0(arrayList3, new f(new e()));
        boolean zMo16565p0 = this.filteringManager.mo16565p0();
        boolean zMo16506T0 = this.filteringManager.mo16506T0();
        OptionalHolder<Configuration> optionalHolder2 = this.configurationHolder;
        if (zMo16565p0 && zMo16506T0) {
            z9 = true;
        }
        optionalHolder2.m1367e(new Configuration(zMo16565p0, ViewColorStrategyExtensions.m13529j(z9), zMo16506T0, listM28185S0));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: k */
    public final void m5334k(Function1<? super List<String>, String> getFiltersTitle) {
        Intrinsics3.m34267g(getFiltersTitle, "getFiltersTitle");
        this.singleThread.mo34931d(new g(getFiltersTitle));
    }

    /* JADX INFO: renamed from: l */
    public final void m5335l(boolean enabled, Function1<? super List<String>, String> getFiltersTitle) {
        Intrinsics3.m34267g(getFiltersTitle, "getFiltersTitle");
        this.singleThread.mo34931d(new h(enabled, getFiltersTitle));
    }

    /* JADX INFO: renamed from: m */
    public final void m5336m(List<? extends FilterWithMeta> filtersWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filtersWithMeta, "filtersWithMeta");
        this.singleThread.mo34931d(new i(filtersWithMeta, enabled));
    }
}
