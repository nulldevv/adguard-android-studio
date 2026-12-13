package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p141O0.PrivateBrowserManager;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.S, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserSettingsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m34209d2 = {"LI2/S;", "LM5/a;", "LO0/a;", "privateBrowserManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LO0/a;LJ3/t;Lm3/N;)V", "Le7/E;", "g", "()V", "f", "", "enabled", "h", "(Z)V", "b", "LO0/a;", "Lg5/l;", "LI2/S$a;", "c", "Lg5/l;", "e", "()Lg5/l;", "configurationLiveData", "Lm3/L;", DateTokenConverter.CONVERTER_KEY, "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserSettingsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.S$a, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LI2/S$a;", "", "", "searchSuggestionsEnabled", "Lcom/adguard/android/model/private_browser/SearchEngine;", "selectedEngine", "<init>", "(ZLcom/adguard/android/model/private_browser/SearchEngine;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Lcom/adguard/android/model/private_browser/SearchEngine;", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean searchSuggestionsEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final SearchEngine selectedEngine;

        public Configuration(boolean z9, SearchEngine selectedEngine) {
            Intrinsics3.m34267g(selectedEngine, "selectedEngine");
            this.searchSuggestionsEnabled = z9;
            this.selectedEngine = selectedEngine;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getSearchSuggestionsEnabled() {
            return this.searchSuggestionsEnabled;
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
            return this.searchSuggestionsEnabled == configuration.searchSuggestionsEnabled && this.selectedEngine == configuration.selectedEngine;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.searchSuggestionsEnabled) * 31) + this.selectedEngine.hashCode();
        }

        public String toString() {
            return "Configuration(searchSuggestionsEnabled=" + this.searchSuggestionsEnabled + ", selectedEngine=" + this.selectedEngine + ")";
        }
    }

    /* JADX INFO: renamed from: I2.S$b */
    /* JADX INFO: compiled from: PrivateBrowserSettingsViewModel.kt */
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
            PrivateBrowserSettingsViewModel.this.m5183g();
        }
    }

    /* JADX INFO: renamed from: I2.S$c */
    /* JADX INFO: compiled from: PrivateBrowserSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4075i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z9) {
            super(0);
            this.f4075i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateBrowserSettingsViewModel.this.privateBrowserManager.mo9089e7(this.f4075i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateBrowserSettingsViewModel(PrivateBrowserManager privateBrowserManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.privateBrowserManager = privateBrowserManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("private-browser-settings-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m5183g() {
        this.configurationLiveData.postValue(new Configuration(this.privateBrowserManager.mo9090f3(), this.privateBrowserManager.mo9098x1()));
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<Configuration> m5184e() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final void m5185f() {
        this.singleThread.mo34931d(new b());
    }

    /* JADX INFO: renamed from: h */
    public final void m5186h(boolean enabled) {
        this.singleThread.mo34931d(new c(enabled));
    }
}
