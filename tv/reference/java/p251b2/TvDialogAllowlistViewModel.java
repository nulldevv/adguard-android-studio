package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.List;
import p003A2.CharSequenceExtensions;
import p016B6.InterfaceC0107a;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p386n6._Collections;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.l, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAllowlistViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0011\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006("}, m19802d2 = {"Lb2/l;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp2/M;)V", "Lm6/E;", "h", "()V", "", "rule", "", "enabled", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Z)V", "a", "Lcom/adguard/android/management/filtering/a;", "Lc4/h;", "Ly4/b;", "Lb2/l$b;", "b", "Lc4/h;", "f", "()Lc4/h;", "configurationLiveData", "c", "Ly4/b;", "configurationHolder", "Lp2/K;", DateTokenConverter.CONVERTER_KEY, "Lp2/K;", "singleThread", "", "e", "()Ljava/util/List;", "allowList", "g", "disabledAllowList", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAllowlistViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.l$a */
    /* JADX INFO: compiled from: TvDialogAllowlistViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m19802d2 = {"Lb2/l$a;", "", "<init>", "(Ljava/lang/String;I)V", "EmptyFieldError", "DuplicateError", "SameValueError", "NotValidError", "Added", "Edited", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        EmptyFieldError,
        DuplicateError,
        SameValueError,
        NotValidError,
        Added,
        Edited;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: b2.l$b, reason: from toString */
    /* JADX INFO: compiled from: TvDialogAllowlistViewModel.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lb2/l$b;", "", "", "", "allowlist", "disabledAllowlist", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> allowlist;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> disabledAllowlist;

        public Configuration(List<String> allowlist, List<String> disabledAllowlist) {
            Intrinsics.m19859f(allowlist, "allowlist");
            Intrinsics.m19859f(disabledAllowlist, "disabledAllowlist");
            this.allowlist = allowlist;
            this.disabledAllowlist = disabledAllowlist;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m9828a() {
            return this.allowlist;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m9829b() {
            return this.disabledAllowlist;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.m19854a(this.allowlist, configuration.allowlist) && Intrinsics.m19854a(this.disabledAllowlist, configuration.disabledAllowlist);
        }

        public int hashCode() {
            return (this.allowlist.hashCode() * 31) + this.disabledAllowlist.hashCode();
        }

        public String toString() {
            return "Configuration(allowlist=" + this.allowlist + ", disabledAllowlist=" + this.disabledAllowlist + ")";
        }
    }

    /* JADX INFO: renamed from: b2.l$c */
    /* JADX INFO: compiled from: TvDialogAllowlistViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogAllowlistViewModel.this.configurationHolder.m26199d(new Configuration(TvDialogAllowlistViewModel.this.m9823e(), TvDialogAllowlistViewModel.this.m9824g()));
            TvDialogAllowlistViewModel.this.m9825f().postValue(TvDialogAllowlistViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: b2.l$d */
    /* JADX INFO: compiled from: TvDialogAllowlistViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8056i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f8057j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z9) {
            super(0);
            this.f8056i = str;
            this.f8057j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List listM9824g = TvDialogAllowlistViewModel.this.m9824g();
            boolean z9 = !listM9824g.contains(this.f8056i);
            boolean z10 = this.f8057j;
            if (z9 == z10) {
                return;
            }
            if (z10) {
                listM9824g.remove(this.f8056i);
            } else {
                listM9824g.add(this.f8056i);
            }
            TvDialogAllowlistViewModel.this.filteringManager.mo10479N(_Collections.m21932v0(listM9824g, "\n", null, null, 0, null, null, 62, null));
        }
    }

    public TvDialogAllowlistViewModel(FilteringManager filteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("tv-allow-list-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final List<String> m9823e() {
        return CharSequenceExtensions.m82e(this.filteringManager.mo10500v1(), "\n", false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final List<String> m9824g() {
        return CharSequenceExtensions.m82e(this.filteringManager.mo10496r0(), "\n", false, 2, null);
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9825f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final void m9826h() {
        this.singleThread.mo22949a(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m9827i(String rule, boolean enabled) {
        Intrinsics.m19859f(rule, "rule");
        this.singleThread.mo22949a(new d(rule, enabled));
    }
}
