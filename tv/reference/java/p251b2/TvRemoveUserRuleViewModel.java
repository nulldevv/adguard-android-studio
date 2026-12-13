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
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.C, reason: use source file name */
/* JADX INFO: compiled from: TvRemoveUserRuleViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&¨\u0006("}, m19802d2 = {"Lb2/C;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lw/b;", "dnsFilteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V", "Lc2/a;", "userRulesType", "Lm6/E;", "e", "(Lc2/a;)V", "", "rule", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lc2/a;)V", "f", "h", "()V", "g", "a", "Lcom/adguard/android/management/filtering/a;", "b", "Lw/b;", "Lc4/h;", "Ly4/b;", "Lb2/C$a;", "c", "Lc4/h;", DateTokenConverter.CONVERTER_KEY, "()Lc4/h;", "configurationLiveData", "Lp2/K;", "Lp2/K;", "singleThread", "Ly4/b;", "configurationHolder", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvRemoveUserRuleViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: b2.C$a, reason: from toString */
    /* JADX INFO: compiled from: TvRemoveUserRuleViewModel.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lb2/C$a;", "", "", "", "allRules", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> allRules;

        public Configuration(List<String> allRules) {
            Intrinsics.m19859f(allRules, "allRules");
            this.allRules = allRules;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m9646a() {
            return this.allRules;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Configuration) && Intrinsics.m19854a(this.allRules, ((Configuration) other).allRules);
        }

        public int hashCode() {
            return this.allRules.hashCode();
        }

        public String toString() {
            return "Configuration(allRules=" + this.allRules + ")";
        }
    }

    /* JADX INFO: renamed from: b2.C$b */
    /* JADX INFO: compiled from: TvRemoveUserRuleViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7837a;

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
            f7837a = iArr;
        }
    }

    /* JADX INFO: renamed from: b2.C$c */
    /* JADX INFO: compiled from: TvRemoveUserRuleViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f7839i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(UserFilterType userFilterType) {
            super(0);
            this.f7839i = userFilterType;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvRemoveUserRuleViewModel.this.m9642f(this.f7839i);
        }
    }

    /* JADX INFO: renamed from: b2.C$d */
    /* JADX INFO: compiled from: TvRemoveUserRuleViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserFilterType f7840e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvRemoveUserRuleViewModel f7841i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f7842j;

        /* JADX INFO: renamed from: b2.C$d$a */
        /* JADX INFO: compiled from: TvRemoveUserRuleViewModel.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f7843a;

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
                f7843a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(UserFilterType userFilterType, TvRemoveUserRuleViewModel tvRemoveUserRuleViewModel, String str) {
            super(0);
            this.f7840e = userFilterType;
            this.f7841i = tvRemoveUserRuleViewModel;
            this.f7842j = str;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i9 = a.f7843a[this.f7840e.ordinal()];
            if (i9 == 1) {
                this.f7841i.filteringManager.mo10492j0(this.f7842j);
            } else if (i9 == 2) {
                this.f7841i.dnsFilteringManager.mo25501j0(this.f7842j);
            }
            this.f7841i.m9642f(this.f7840e);
        }
    }

    public TvRemoveUserRuleViewModel(FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-remove-user-rule-view-model");
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    /* JADX INFO: renamed from: d */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9640d() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: e */
    public final void m9641e(UserFilterType userRulesType) {
        Intrinsics.m19859f(userRulesType, "userRulesType");
        this.singleThread.mo22949a(new c(userRulesType));
    }

    /* JADX INFO: renamed from: f */
    public final void m9642f(UserFilterType userRulesType) {
        int i9 = b.f7837a[userRulesType.ordinal()];
        if (i9 == 1) {
            m9644h();
        } else {
            if (i9 != 2) {
                return;
            }
            m9643g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9643g() {
        this.configurationHolder.m26199d(new Configuration(this.dnsFilteringManager.mo25496a()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: h */
    public final void m9644h() {
        this.configurationHolder.m26199d(new Configuration(this.filteringManager.mo10484a()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: i */
    public final void m9645i(String rule, UserFilterType userRulesType) {
        Intrinsics.m19859f(rule, "rule");
        Intrinsics.m19859f(userRulesType, "userRulesType");
        this.singleThread.mo22949a(new d(userRulesType, this, rule));
    }
}
