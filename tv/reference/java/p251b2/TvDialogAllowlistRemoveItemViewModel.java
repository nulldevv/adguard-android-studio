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
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.k, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAllowlistRemoveItemViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006&"}, m19802d2 = {"Lb2/k;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp2/M;)V", "Lm6/E;", "h", "()V", "", "rule", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "a", "Lcom/adguard/android/management/filtering/a;", "Lc4/h;", "Ly4/b;", "Lb2/k$a;", "b", "Lc4/h;", "f", "()Lc4/h;", "configurationLiveData", "c", "Ly4/b;", "configurationHolder", "Lp2/K;", DateTokenConverter.CONVERTER_KEY, "Lp2/K;", "singleThread", "", "e", "()Ljava/util/List;", "allowList", "g", "disabledAllowList", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAllowlistRemoveItemViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.k$a, reason: from toString */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemViewModel.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lb2/k$a;", "", "", "", "allowlist", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> allowlist;

        public Configuration(List<String> allowlist) {
            Intrinsics.m19859f(allowlist, "allowlist");
            this.allowlist = allowlist;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m9818a() {
            return this.allowlist;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Configuration) && Intrinsics.m19854a(this.allowlist, ((Configuration) other).allowlist);
        }

        public int hashCode() {
            return this.allowlist.hashCode();
        }

        public String toString() {
            return "Configuration(allowlist=" + this.allowlist + ")";
        }
    }

    /* JADX INFO: renamed from: b2.k$b */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogAllowlistRemoveItemViewModel.this.configurationHolder.m26199d(new Configuration(TvDialogAllowlistRemoveItemViewModel.this.m9813e()));
            TvDialogAllowlistRemoveItemViewModel.this.m9814f().postValue(TvDialogAllowlistRemoveItemViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: b2.k$c */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8047i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f8047i = str;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogAllowlistRemoveItemViewModel.this.filteringManager.mo10472C1(_Collections.m21932v0(_Collections.m21879E0(TvDialogAllowlistRemoveItemViewModel.this.m9813e(), this.f8047i), "\n", null, null, 0, null, null, 62, null));
            TvDialogAllowlistRemoveItemViewModel.this.filteringManager.mo10479N(_Collections.m21932v0(_Collections.m21879E0(TvDialogAllowlistRemoveItemViewModel.this.m9815g(), this.f8047i), "\n", null, null, 0, null, null, 62, null));
            TvDialogAllowlistRemoveItemViewModel.this.m9816h();
        }
    }

    public TvDialogAllowlistRemoveItemViewModel(FilteringManager filteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("tv-allow-list-remove-item-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final List<String> m9813e() {
        return CharSequenceExtensions.m82e(this.filteringManager.mo10500v1(), "\n", false, 2, null);
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9814f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m9815g() {
        return CharSequenceExtensions.m82e(this.filteringManager.mo10496r0(), "\n", false, 2, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m9816h() {
        this.singleThread.mo22949a(new b());
    }

    /* JADX INFO: renamed from: i */
    public final void m9817i(String rule) {
        Intrinsics.m19859f(rule, "rule");
        this.singleThread.mo22949a(new c(rule));
    }
}
