package p554I2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import java.util.List;
import p026C5.OptionalHolder;
import p141O0.PrivateBrowserManager;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.r, reason: use source file name */
/* JADX INFO: compiled from: DefaultSearchEngineViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 ¨\u0006\""}, m34209d2 = {"LI2/r;", "Landroidx/lifecycle/ViewModel;", "LO0/a;", "privateBrowserManager", "Lm3/N;", "threading", "<init>", "(LO0/a;Lm3/N;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "f", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "e", "a", "LO0/a;", "Lg5/l;", "LC5/b;", "LI2/r$a;", "b", "Lg5/l;", "c", "()Lg5/l;", "configurationLiveData", "Lm3/L;", "Lm3/L;", "singleThread", "LC5/b;", "configurationHolder", "Lm7/a;", "Lm7/a;", "listOfEngine", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultSearchEngineViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EnumEntries<SearchEngine> listOfEngine;

    /* JADX INFO: renamed from: I2.r$a, reason: from toString */
    /* JADX INFO: compiled from: DefaultSearchEngineViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/r$a;", "", "", "Lcom/adguard/android/model/private_browser/SearchEngine;", "engineList", "selectedEngine", "<init>", "(Ljava/util/List;Lcom/adguard/android/model/private_browser/SearchEngine;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lcom/adguard/android/model/private_browser/SearchEngine;", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<SearchEngine> engineList;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final SearchEngine selectedEngine;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(List<? extends SearchEngine> engineList, SearchEngine selectedEngine) {
            Intrinsics3.m34267g(engineList, "engineList");
            Intrinsics3.m34267g(selectedEngine, "selectedEngine");
            this.engineList = engineList;
            this.selectedEngine = selectedEngine;
        }

        /* JADX INFO: renamed from: a */
        public final List<SearchEngine> m6033a() {
            return this.engineList;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final SearchEngine getSelectedEngine() {
            return this.selectedEngine;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.engineList, configuration.engineList) && this.selectedEngine == configuration.selectedEngine;
        }

        public int hashCode() {
            return (this.engineList.hashCode() * 31) + this.selectedEngine.hashCode();
        }

        public String toString() {
            return "Configuration(engineList=" + this.engineList + ", selectedEngine=" + this.selectedEngine + ")";
        }
    }

    /* JADX INFO: renamed from: I2.r$b */
    /* JADX INFO: compiled from: DefaultSearchEngineViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DefaultSearchEngineViewModel.this.m6031e();
        }
    }

    /* JADX INFO: renamed from: I2.r$c */
    /* JADX INFO: compiled from: DefaultSearchEngineViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SearchEngine f5017i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SearchEngine searchEngine) {
            super(0);
            this.f5017i = searchEngine;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DefaultSearchEngineViewModel.this.privateBrowserManager.mo9099y3(this.f5017i);
            DefaultSearchEngineViewModel.this.m6031e();
        }
    }

    public DefaultSearchEngineViewModel(PrivateBrowserManager privateBrowserManager, Threading threading) {
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(threading, "threading");
        this.privateBrowserManager = privateBrowserManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("default-search-engine-view-model");
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.listOfEngine = SearchEngine.getEntries();
    }

    /* JADX INFO: renamed from: c */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6029c() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: d */
    public final void m6030d() {
        this.singleThread.mo34931d(new b());
    }

    /* JADX INFO: renamed from: e */
    public final void m6031e() {
        this.configurationHolder.m1367e(new Configuration(this.listOfEngine, this.privateBrowserManager.mo9098x1()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: f */
    public final void m6032f(SearchEngine searchEngine) {
        Intrinsics3.m34267g(searchEngine, "searchEngine");
        this.singleThread.mo34931d(new c(searchEngine));
    }
}
