package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p263c4.RealTimeLiveData;
import p321h1.FilterMeta;
import p321h1.FilterWithMeta;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.b, reason: use source file name */
/* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"Lb2/b;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp2/M;)V", "Lm6/E;", "c", "()V", "", "enabled", DateTokenConverter.CONVERTER_KEY, "(Z)V", "g", "e", "f", "a", "Lcom/adguard/android/management/filtering/a;", "Lc4/h;", "Lb2/b$a;", "b", "Lc4/h;", "()Lc4/h;", "liveData", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAdBlockingViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> liveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.b$a, reason: from toString */
    /* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, m19802d2 = {"Lb2/b$a;", "", "", "adBlockingEnabled", "basicProtectionEnabled", "allowListEnabled", "userRulesEnabled", "<init>", "(ZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean basicProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean allowListEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean userRulesEnabled;

        public Configuration(boolean z9, boolean z10, boolean z11, boolean z12) {
            this.adBlockingEnabled = z9;
            this.basicProtectionEnabled = z10;
            this.allowListEnabled = z11;
            this.userRulesEnabled = z12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAllowListEnabled() {
            return this.allowListEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBasicProtectionEnabled() {
            return this.basicProtectionEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getUserRulesEnabled() {
            return this.userRulesEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.adBlockingEnabled == configuration.adBlockingEnabled && this.basicProtectionEnabled == configuration.basicProtectionEnabled && this.allowListEnabled == configuration.allowListEnabled && this.userRulesEnabled == configuration.userRulesEnabled;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.adBlockingEnabled) * 31) + Boolean.hashCode(this.basicProtectionEnabled)) * 31) + Boolean.hashCode(this.allowListEnabled)) * 31) + Boolean.hashCode(this.userRulesEnabled);
        }

        public String toString() {
            return "Configuration(adBlockingEnabled=" + this.adBlockingEnabled + ", basicProtectionEnabled=" + this.basicProtectionEnabled + ", allowListEnabled=" + this.allowListEnabled + ", userRulesEnabled=" + this.userRulesEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: b2.b$b */
    /* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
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
            FilterMeta meta;
            FilterMeta meta2;
            FilterWithMeta filterWithMetaMo10499u0 = TvAdBlockingViewModel.this.filteringManager.mo10499u0(2);
            boolean z9 = (filterWithMetaMo10499u0 == null || (meta2 = filterWithMetaMo10499u0.getMeta()) == null || !meta2.getEnabled()) ? false : true;
            FilterWithMeta filterWithMetaMo10499u1 = TvAdBlockingViewModel.this.filteringManager.mo10499u0(11);
            TvAdBlockingViewModel.this.m9720b().postValue(new Configuration(TvAdBlockingViewModel.this.filteringManager.mo10498u(), z9 || (filterWithMetaMo10499u1 != null && (meta = filterWithMetaMo10499u1.getMeta()) != null && meta.getEnabled()), TvAdBlockingViewModel.this.filteringManager.mo10489g(), TvAdBlockingViewModel.this.filteringManager.mo10488d()));
        }
    }

    /* JADX INFO: renamed from: b2.b$c */
    /* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7941i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z9) {
            super(0);
            this.f7941i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAdBlockingViewModel.this.filteringManager.mo10480N0(this.f7941i);
        }
    }

    /* JADX INFO: renamed from: b2.b$d */
    /* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7943i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f7943i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAdBlockingViewModel.this.filteringManager.mo10477K0(this.f7943i);
        }
    }

    /* JADX INFO: renamed from: b2.b$e */
    /* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7945i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f7945i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<Integer> listM10504b = FilteringManager.INSTANCE.m10504b();
            TvAdBlockingViewModel tvAdBlockingViewModel = TvAdBlockingViewModel.this;
            boolean z9 = this.f7945i;
            Iterator<T> it = listM10504b.iterator();
            while (it.hasNext()) {
                FilterWithMeta filterWithMetaMo10499u0 = tvAdBlockingViewModel.filteringManager.mo10499u0(((Number) it.next()).intValue());
                if (filterWithMetaMo10499u0 != null) {
                    tvAdBlockingViewModel.filteringManager.mo10493j1(filterWithMetaMo10499u0, z9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b2.b$f */
    /* JADX INFO: compiled from: TvAdBlockingViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7947i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f7947i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAdBlockingViewModel.this.filteringManager.mo10482U(this.f7947i);
        }
    }

    public TvAdBlockingViewModel(FilteringManager filteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-ad-blocking-vm");
    }

    /* JADX INFO: renamed from: b */
    public final RealTimeLiveData<Configuration> m9720b() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: c */
    public final void m9721c() {
        this.singleThread.mo22949a(new b());
    }

    /* JADX INFO: renamed from: d */
    public final void m9722d(boolean enabled) {
        this.singleThread.mo22949a(new c(enabled));
    }

    /* JADX INFO: renamed from: e */
    public final void m9723e(boolean enabled) {
        this.singleThread.mo22949a(new d(enabled));
    }

    /* JADX INFO: renamed from: f */
    public final void m9724f(boolean enabled) {
        this.singleThread.mo22949a(new e(enabled));
    }

    /* JADX INFO: renamed from: g */
    public final void m9725g(boolean enabled) {
        this.singleThread.mo22949a(new f(enabled));
    }
}
