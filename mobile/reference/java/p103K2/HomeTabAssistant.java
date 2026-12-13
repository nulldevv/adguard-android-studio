package p103K2;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p139N8.Strings2;
import p141O0.PrivateBrowserManager;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p505v2.SuggestionProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K2.c, reason: use source file name */
/* JADX INFO: compiled from: HomeTabAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\u0018\u0000 %2\u00020\u0001:\u0001&BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006'"}, m34209d2 = {"LK2/c;", "LK2/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LO0/a;", "privateBrowserManager", "Lg5/l;", "LC5/b;", "LK2/a;", "configurationLiveData", "configurationHolder", "Lv2/A;", "suggestionProvider", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LO0/a;Lg5/l;LC5/b;Lv2/A;Lm3/N;)V", "", "tabsCount", "Le7/E;", "v", "(I)V", "", "searchQuery", "l", "(Ljava/lang/String;)V", "", "suggestions", "n", "(Ljava/lang/String;Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "j", "LO0/a;", "k", "Lg5/l;", "LC5/b;", "m", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeTabAssistant extends SearchAndSuggestionsAssistant {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> configurationLiveData;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final OptionalHolder<BrowserHomeConfiguration> configurationHolder;

    /* JADX INFO: renamed from: K2.c$b */
    /* JADX INFO: compiled from: HomeTabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f6011i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(0);
            this.f6011i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = HomeTabAssistant.this.getSync();
            HomeTabAssistant homeTabAssistant = HomeTabAssistant.this;
            int i10 = this.f6011i;
            synchronized (sync) {
                try {
                    homeTabAssistant.m7104f();
                    boolean z9 = false;
                    if (!Navigation2.f32346a.m29042g(homeTabAssistant.context) && !homeTabAssistant.privateBrowserManager.mo9094o0() && homeTabAssistant.privateBrowserManager.mo9095v3() == 3) {
                        z9 = true;
                    }
                    boolean z10 = !homeTabAssistant.privateBrowserManager.mo9085S1();
                    boolean zMo9081A2 = homeTabAssistant.privateBrowserManager.mo9081A2();
                    if (i10 == 0) {
                        homeTabAssistant.configurationHolder.m1367e(new BrowserHomeConfiguration.a.b(z9, z10, zMo9081A2));
                    } else {
                        homeTabAssistant.configurationHolder.m1367e(new BrowserHomeConfiguration.a.C10942a(z9, i10, z10));
                    }
                    homeTabAssistant.configurationLiveData.postValue(homeTabAssistant.configurationHolder);
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeTabAssistant(Context context, PrivateBrowserManager privateBrowserManager, RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> configurationLiveData, OptionalHolder<BrowserHomeConfiguration> configurationHolder, SuggestionProvider suggestionProvider, Threading threading) {
        super("browser-home", privateBrowserManager, suggestionProvider, threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(configurationLiveData, "configurationLiveData");
        Intrinsics3.m34267g(configurationHolder, "configurationHolder");
        Intrinsics3.m34267g(suggestionProvider, "suggestionProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.privateBrowserManager = privateBrowserManager;
        this.configurationLiveData = configurationLiveData;
        this.configurationHolder = configurationHolder;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    @Override // p103K2.SearchAndSuggestionsAssistant
    /* JADX INFO: renamed from: l */
    public void mo7096l(String searchQuery) {
        List listM28616e;
        List<String> listMo7082a;
        List listM28203e0;
        String str = searchQuery == null ? "" : searchQuery;
        OptionalHolder<BrowserHomeConfiguration> optionalHolder = this.configurationHolder;
        boolean zMo9090f3 = this.privateBrowserManager.mo9090f3();
        List<String> listM7106h = m7106h(searchQuery);
        BrowserHomeConfiguration browserHomeConfigurationM1363a = this.configurationHolder.m1363a();
        BrowserHomeConfiguration.b bVar = browserHomeConfigurationM1363a instanceof BrowserHomeConfiguration.b ? (BrowserHomeConfiguration.b) browserHomeConfigurationM1363a : null;
        if (bVar == null || (listMo7082a = bVar.mo7082a()) == null || (listM28203e0 = _Collections.m28203e0(listMo7082a, 1)) == null) {
            listM28616e = CollectionsJVM.m28616e(str);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM28203e0) {
                if (Strings2.m9018P((String) obj, str, false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            listM28616e = _Collections.m28175I0(arrayList, str);
            if (listM28616e == null) {
                listM28616e = CollectionsJVM.m28616e(str);
            }
        }
        optionalHolder.m1367e(new BrowserHomeConfiguration.b(zMo9090f3, listM28616e, listM7106h, this.privateBrowserManager.mo9098x1().name(), this.privateBrowserManager.mo9091g() || this.privateBrowserManager.mo9090f3()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    @Override // p103K2.SearchAndSuggestionsAssistant
    /* JADX INFO: renamed from: n */
    public void mo7097n(String searchQuery, List<String> suggestions) {
        Intrinsics3.m34267g(suggestions, "suggestions");
        OptionalHolder<BrowserHomeConfiguration> optionalHolder = this.configurationHolder;
        boolean zMo9090f3 = this.privateBrowserManager.mo9090f3();
        List<String> listM7106h = m7106h(searchQuery);
        if (searchQuery == null) {
            searchQuery = "";
        }
        optionalHolder.m1367e(new BrowserHomeConfiguration.b(zMo9090f3, _Collections.m28175I0(suggestions, searchQuery), listM7106h, this.privateBrowserManager.mo9098x1().name(), this.privateBrowserManager.mo9091g() || this.privateBrowserManager.mo9090f3()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: v */
    public final void m7098v(int tabsCount) {
        getSingleThread().mo34931d(new b(tabsCount));
    }
}
