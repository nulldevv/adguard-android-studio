package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.List;
import p016B6.InterfaceC0107a;
import p261c2.UserFilterType;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p469w.DnsFilteringManager;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.G, reason: use source file name */
/* JADX INFO: compiled from: TvUserRulesViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)¨\u0006+"}, m19802d2 = {"Lb2/G;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lw/b;", "dnsFilteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V", "Lm6/E;", "h", "()V", "g", "Lc2/a;", "userRulesType", "f", "(Lc2/a;)V", "e", "", "rule", "", "state", "type", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;ZLc2/a;)V", "a", "Lcom/adguard/android/management/filtering/a;", "b", "Lw/b;", "Lc4/h;", "Ly4/b;", "Lb2/G$a;", "c", "Lc4/h;", DateTokenConverter.CONVERTER_KEY, "()Lc4/h;", "configurationLiveData", "Ly4/b;", "configurationHolder", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvUserRulesViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.G$a */
    /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\u000bB%\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\u000b\u0010\n\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m19802d2 = {"Lb2/G$a;", "", "", "", "allRules", "disabledRules", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lb2/G$a$a;", "Lb2/G$a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<String> allRules;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<String> disabledRules;

        /* JADX INFO: renamed from: b2.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lb2/G$a$a;", "Lb2/G$a;", "", "", "allRules", "disabledRules", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7751a extends a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7751a(List<String> allRules, List<String> disabledRules) {
                super(allRules, disabledRules, null);
                Intrinsics.m19859f(allRules, "allRules");
                Intrinsics.m19859f(disabledRules, "disabledRules");
            }
        }

        /* JADX INFO: renamed from: b2.G$a$b */
        /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lb2/G$a$b;", "Lb2/G$a;", "", "", "allRules", "disabledRules", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<String> allRules, List<String> disabledRules) {
                super(allRules, disabledRules, null);
                Intrinsics.m19859f(allRules, "allRules");
                Intrinsics.m19859f(disabledRules, "disabledRules");
            }
        }

        public /* synthetic */ a(List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2);
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m9670a() {
            return this.allRules;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m9671b() {
            return this.disabledRules;
        }

        public a(List<String> list, List<String> list2) {
            this.allRules = list;
            this.disabledRules = list2;
        }
    }

    /* JADX INFO: renamed from: b2.G$b */
    /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7874a;

        static {
            int[] iArr = new int[UserFilterType.values().length];
            try {
                iArr[UserFilterType.HttpsFilter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserFilterType.DnsFilter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7874a = iArr;
        }
    }

    /* JADX INFO: renamed from: b2.G$c */
    /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f7876i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(UserFilterType userFilterType) {
            super(0);
            this.f7876i = userFilterType;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvUserRulesViewModel.this.m9664f(this.f7876i);
        }
    }

    /* JADX INFO: renamed from: b2.G$d */
    /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserFilterType f7877e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7878i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TvUserRulesViewModel f7879j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f7880k;

        /* JADX INFO: renamed from: b2.G$d$a */
        /* JADX INFO: compiled from: TvUserRulesViewModel.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f7881a;

            static {
                int[] iArr = new int[UserFilterType.values().length];
                try {
                    iArr[UserFilterType.HttpsFilter.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UserFilterType.DnsFilter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f7881a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(UserFilterType userFilterType, boolean z9, TvUserRulesViewModel tvUserRulesViewModel, String str) {
            super(0);
            this.f7877e = userFilterType;
            this.f7878i = z9;
            this.f7879j = tvUserRulesViewModel;
            this.f7880k = str;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i9 = a.f7881a[this.f7877e.ordinal()];
            if (i9 == 1) {
                if (this.f7878i) {
                    this.f7879j.filteringManager.mo10476H(this.f7880k);
                    return;
                } else {
                    this.f7879j.filteringManager.mo10473D(this.f7880k);
                    return;
                }
            }
            if (i9 != 2) {
                return;
            }
            if (this.f7878i) {
                this.f7879j.dnsFilteringManager.mo25486H(this.f7880k);
            } else {
                this.f7879j.dnsFilteringManager.mo25482D(this.f7880k);
            }
        }
    }

    public TvUserRulesViewModel(FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("tv-user-rules-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m9664f(UserFilterType userRulesType) {
        int i9 = b.f7874a[userRulesType.ordinal()];
        if (i9 == 1) {
            m9666h();
        } else {
            if (i9 != 2) {
                return;
            }
            m9665g();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m9665g() {
        this.configurationHolder.m26199d(new a.C7751a(this.dnsFilteringManager.mo25496a(), this.dnsFilteringManager.mo25497c()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: h */
    private final void m9666h() {
        this.configurationHolder.m26199d(new a.b(this.filteringManager.mo10484a(), this.filteringManager.mo10487c()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: d */
    public final RealTimeLiveData<OptionalHolder<a>> m9667d() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: e */
    public final void m9668e(UserFilterType userRulesType) {
        Intrinsics.m19859f(userRulesType, "userRulesType");
        this.singleThread.mo22949a(new c(userRulesType));
    }

    /* JADX INFO: renamed from: i */
    public final void m9669i(String rule, boolean state, UserFilterType type) {
        Intrinsics.m19859f(rule, "rule");
        Intrinsics.m19859f(type, "type");
        this.singleThread.mo22949a(new d(type, state, this, rule));
    }
}
