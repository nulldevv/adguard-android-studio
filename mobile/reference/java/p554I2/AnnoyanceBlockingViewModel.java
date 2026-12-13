package p554I2;

import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p483t2.FilterExtensions;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.h, reason: use source file name */
/* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00023\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020)0!8\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00101¨\u00064"}, m34209d2 = {"LI2/h;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "", "enabled", "k", "(Z)V", "Lp1/d;", "filterWithMeta", "l", "(Lp1/d;Z)V", "", "filters", "n", "(Ljava/util/List;)V", "", "filterIds", "j", "m", "(Lp1/d;Z)Z", "b", "Lcom/adguard/android/management/filtering/a;", "Landroidx/lifecycle/MutableLiveData;", "LC5/b;", "LI2/h$a;", "c", "Landroidx/lifecycle/MutableLiveData;", "f", "()Landroidx/lifecycle/MutableLiveData;", "configurationLiveData", "LI2/h$b;", DateTokenConverter.CONVERTER_KEY, "g", "consentDialogConfigurationLiveData", "e", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AnnoyanceBlockingViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData<b> consentDialogConfigurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.h$a */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b\u001e\u0010#¨\u0006$"}, m34209d2 = {"LI2/h$a;", "", "", "annoyancesBlockingEnabled", "isAnyFiltersEnabled", "Lp1/d;", "blockCookiesNoticesFilter", "blockPopupsFilter", "blockWidgetsFilter", "blockMobileAppBanners", "blockOtherAnnoyancesFilter", "blockSocialWidgetsFilter", "", "enabledAnnoyancesAndSocialFilters", "LX4/a;", "colorStrategy", "<init>", "(ZZLp1/d;Lp1/d;Lp1/d;Lp1/d;Lp1/d;Lp1/d;Ljava/util/List;LX4/a;)V", "a", "Z", "()Z", "b", "j", "c", "Lp1/d;", "()Lp1/d;", DateTokenConverter.CONVERTER_KEY, "e", "g", "f", "h", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "()Ljava/util/List;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean annoyancesBlockingEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean isAnyFiltersEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final FilterWithMeta blockCookiesNoticesFilter;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final FilterWithMeta blockPopupsFilter;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final FilterWithMeta blockWidgetsFilter;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final FilterWithMeta blockMobileAppBanners;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FilterWithMeta blockOtherAnnoyancesFilter;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final FilterWithMeta blockSocialWidgetsFilter;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final List<FilterWithMeta> enabledAnnoyancesAndSocialFilters;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z9, boolean z10, FilterWithMeta filterWithMeta, FilterWithMeta filterWithMeta2, FilterWithMeta filterWithMeta3, FilterWithMeta filterWithMeta4, FilterWithMeta filterWithMeta5, FilterWithMeta filterWithMeta6, List<? extends FilterWithMeta> list, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.annoyancesBlockingEnabled = z9;
            this.isAnyFiltersEnabled = z10;
            this.blockCookiesNoticesFilter = filterWithMeta;
            this.blockPopupsFilter = filterWithMeta2;
            this.blockWidgetsFilter = filterWithMeta3;
            this.blockMobileAppBanners = filterWithMeta4;
            this.blockOtherAnnoyancesFilter = filterWithMeta5;
            this.blockSocialWidgetsFilter = filterWithMeta6;
            this.enabledAnnoyancesAndSocialFilters = list;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAnnoyancesBlockingEnabled() {
            return this.annoyancesBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FilterWithMeta getBlockCookiesNoticesFilter() {
            return this.blockCookiesNoticesFilter;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final FilterWithMeta getBlockMobileAppBanners() {
            return this.blockMobileAppBanners;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final FilterWithMeta getBlockOtherAnnoyancesFilter() {
            return this.blockOtherAnnoyancesFilter;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final FilterWithMeta getBlockPopupsFilter() {
            return this.blockPopupsFilter;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final FilterWithMeta getBlockSocialWidgetsFilter() {
            return this.blockSocialWidgetsFilter;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final FilterWithMeta getBlockWidgetsFilter() {
            return this.blockWidgetsFilter;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final List<FilterWithMeta> m5739i() {
            return this.enabledAnnoyancesAndSocialFilters;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getIsAnyFiltersEnabled() {
            return this.isAnyFiltersEnabled;
        }
    }

    /* JADX INFO: renamed from: I2.h$b */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\nB\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m34209d2 = {"LI2/h$b;", "", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "LI2/h$b$a;", "LI2/h$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<FilterWithMeta> annoyanceFiltersWithoutConsent;

        /* JADX INFO: renamed from: I2.h$b$a */
        /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/h$b$a;", "LI2/h$b;", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent) {
                super(annoyanceFiltersWithoutConsent, null);
                Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
            }
        }

        /* JADX INFO: renamed from: I2.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/h$b$b;", "LI2/h$b;", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10925b extends b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10925b(List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent) {
                super(annoyanceFiltersWithoutConsent, null);
                Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
            }
        }

        public /* synthetic */ b(List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(list);
        }

        /* JADX INFO: renamed from: a */
        public final List<FilterWithMeta> m5741a() {
            return this.annoyanceFiltersWithoutConsent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends FilterWithMeta> list) {
            this.annoyanceFiltersWithoutConsent = list;
        }
    }

    /* JADX INFO: renamed from: I2.h$c */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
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
            AnnoyanceBlockingViewModel.this.m5722i();
        }
    }

    /* JADX INFO: renamed from: I2.h$d */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f4729i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<Integer> list) {
            super(0);
            this.f4729i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnnoyanceBlockingViewModel.this.filteringManager.mo16490L9(this.f4729i);
        }
    }

    /* JADX INFO: renamed from: I2.h$e */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4731i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f4731i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Set<Integer> setMo16568p7 = AnnoyanceBlockingViewModel.this.filteringManager.mo16568p7();
            List<FilterWithMeta> listMo16512X5 = AnnoyanceBlockingViewModel.this.filteringManager.mo16512X5(FilterGroup.Annoyances);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo16512X5) {
                if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj2).m37226b()))) {
                    arrayList2.add(obj2);
                }
            }
            if (this.f4731i && (!arrayList2.isEmpty())) {
                AnnoyanceBlockingViewModel.this.m5724g().postValue(new b.a(arrayList2));
            } else {
                AnnoyanceBlockingViewModel.this.filteringManager.mo16484H7(this.f4731i);
                AnnoyanceBlockingViewModel.this.m5722i();
            }
        }
    }

    /* JADX INFO: renamed from: I2.h$f */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f4733i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4734j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FilterWithMeta filterWithMeta, boolean z9) {
            super(0);
            this.f4733i = filterWithMeta;
            this.f4734j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (AnnoyanceBlockingViewModel.this.m5729m(this.f4733i, this.f4734j)) {
                AnnoyanceBlockingViewModel.this.m5722i();
            }
        }
    }

    /* JADX INFO: renamed from: I2.h$g */
    /* JADX INFO: compiled from: AnnoyanceBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FilterWithMeta> f4735e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnnoyanceBlockingViewModel f4736i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends FilterWithMeta> list, AnnoyanceBlockingViewModel annoyanceBlockingViewModel) {
            super(0);
            this.f4735e = list;
            this.f4736i = annoyanceBlockingViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<FilterWithMeta> list = this.f4735e;
            AnnoyanceBlockingViewModel annoyanceBlockingViewModel = this.f4736i;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                annoyanceBlockingViewModel.m5729m((FilterWithMeta) it.next(), true);
            }
            this.f4736i.m5722i();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnoyanceBlockingViewModel(FilteringManager filteringManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData();
        this.consentDialogConfigurationLiveData = new RealTimeLiveData();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("annoyances-blocking-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX INFO: renamed from: i */
    public final void m5722i() {
        FilterMeta meta;
        boolean zMo16583u = this.filteringManager.mo16583u();
        List listM28174H0 = _Collections.m28174H0(this.filteringManager.mo16512X5(FilterGroup.Annoyances), this.filteringManager.mo16512X5(FilterGroup.Social));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28174H0) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
            FilteringManager.Companion companion = FilteringManager.INSTANCE;
            if (!companion.m16598e().contains(Integer.valueOf(filterWithMeta.m37226b())) && !companion.m16597d().contains(Integer.valueOf(filterWithMeta.m37226b())) && filterWithMeta.getMeta().getEnabled()) {
                arrayList.add(obj);
            }
        }
        List list = (List) CollectionExtensions.m39815b(arrayList);
        FilteringManager.Companion companion2 = FilteringManager.INSTANCE;
        List listM28174H1 = _Collections.m28174H0(companion2.m16597d(), companion2.m16598e());
        boolean z9 = true;
        if (!(listM28174H1 instanceof Collection) || !listM28174H1.isEmpty()) {
            Iterator it = listM28174H1.iterator();
            while (it.hasNext()) {
                FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(((Number) it.next()).intValue());
                if (filterWithMetaMo16488L3 == null || (meta = filterWithMetaMo16488L3.getMeta()) == null || !meta.getEnabled()) {
                }
            }
            if (list == null) {
                z9 = false;
            }
        } else if (list == null) {
            z9 = false;
        }
        this.configurationHolder.m1367e(new a(zMo16583u, z9, this.filteringManager.mo16488L3(18), this.filteringManager.mo16488L3(19), this.filteringManager.mo16488L3(22), this.filteringManager.mo16488L3(20), this.filteringManager.mo16488L3(21), this.filteringManager.mo16488L3(4), list, ViewColorStrategyExtensions.m13529j(zMo16583u)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: f */
    public final MutableLiveData<OptionalHolder<a>> m5723f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final MutableLiveData<b> m5724g() {
        return this.consentDialogConfigurationLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final void m5725h() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: j */
    public final void m5726j(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        this.singleThread.mo34931d(new d(filterIds));
    }

    /* JADX INFO: renamed from: k */
    public final void m5727k(boolean enabled) {
        this.singleThread.mo34931d(new e(enabled));
    }

    /* JADX INFO: renamed from: l */
    public final void m5728l(FilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        this.singleThread.mo34931d(new f(filterWithMeta, enabled));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5729m(FilterWithMeta filterWithMeta, boolean enabled) {
        if (FilterExtensions.m38036b(this.filteringManager, filterWithMeta, enabled)) {
            this.consentDialogConfigurationLiveData.postValue(new b.C10925b(CollectionsJVM.m28616e(filterWithMeta)));
            return false;
        }
        this.filteringManager.mo16513Y9(filterWithMeta, enabled);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m5730n(List<? extends FilterWithMeta> filters) {
        Intrinsics3.m34267g(filters, "filters");
        this.singleThread.mo34931d(new g(filters, this));
    }
}
