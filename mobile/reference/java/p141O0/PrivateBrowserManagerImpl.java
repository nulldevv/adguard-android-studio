package p141O0;

import android.content.Context;
import android.webkit.WebStorage;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p042E1.PrivateBrowserSettingsStorage;
import p305d0.PrivateBrowserSettingsImpExData;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p455q7.Utils4;
import p483t2.WebViewAvailabilityChecker;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p530x5.AssetsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O0.b, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 K2\u00020\u0001:\u0002LMB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020*8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00106\u001a\u0002012\u0006\u0010+\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00109\u001a\u0002012\u0006\u0010+\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u00103\"\u0004\b8\u00105R$\u0010;\u001a\u0002012\u0006\u0010+\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u00103\"\u0004\b:\u00105R$\u0010>\u001a\u0002012\u0006\u0010+\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u00103\"\u0004\b=\u00105R$\u0010D\u001a\u00020?2\u0006\u0010+\u001a\u00020?8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010G\u001a\u0002012\u0006\u0010+\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u00103\"\u0004\bF\u00105R$\u0010J\u001a\u0002012\u0006\u0010+\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u00103\"\u0004\bI\u00105¨\u0006N"}, m34209d2 = {"LO0/b;", "LO0/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/N;", "storage", "<init>", "(Landroid/content/Context;LE1/N;)V", "Le7/E;", "Z8", "()V", "Z7", "K1", "H8", "Ld0/c;", "R0", "()Ld0/c;", "params", "z", "(Ld0/c;)V", "k5", "V6", "D", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LE1/N;", "", "", "e", "Le7/g;", "C9", "()Ljava/util/List;", "popularWebsitesList", "", "f", "Ljava/lang/Object;", "cacheSync", "LO0/b$a;", "g", "LO0/b$a;", "assistant", "Lcom/adguard/android/model/private_browser/SearchEngine;", "value", "x1", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "y3", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "searchEngine", "", "o0", "()Z", "v8", "(Z)V", "browserDefaultDialogWasShown", "f3", "e7", "searchSuggestionsEnabled", "g4", "enabledSearchSuggestionsDialogWasShown", "S1", "v7", "createShortcutDialogWasShown", "", "v3", "()I", "e2", "(I)V", "countOfOpeningPrivateBrowser", "A2", "Ia", "canShowCreateShortcutXiaomiDialog", "U0", "c2", "cacheCleared", "h", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserManagerImpl implements PrivateBrowserManager {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f7642i = LoggerFactory.f756a.m1215b(Reflection.m34216b(PrivateBrowserManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateBrowserSettingsStorage storage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 popularWebsitesList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Object cacheSync;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: O0.b$a */
    /* JADX INFO: compiled from: PrivateBrowserManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0011\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0014\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0015\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0019\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u001b"}, m34209d2 = {"LO0/b$a;", "", "<init>", "()V", "Lcom/adguard/android/model/private_browser/SearchEngine;", "a", "Lcom/adguard/android/model/private_browser/SearchEngine;", "e", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "defaultSearchEngine", "", "b", "Z", "()Z", "browserDefaultDialogWasShown", "c", "g", "searchSuggestionsEnabled", DateTokenConverter.CONVERTER_KEY, "f", "enabledSearchSuggestionsDialogWasShown", "createShortcutDialogWasShown", "", "I", "()I", "countOfOpeningPrivateBrowser", "canShowCreateShortcutXiaomiDialog", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean browserDefaultDialogWasShown;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean searchSuggestionsEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean enabledSearchSuggestionsDialogWasShown;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean createShortcutDialogWasShown;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final int countOfOpeningPrivateBrowser;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final SearchEngine defaultSearchEngine = SearchEngine.DuckDuckGo;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean canShowCreateShortcutXiaomiDialog = true;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBrowserDefaultDialogWasShown() {
            return this.browserDefaultDialogWasShown;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCanShowCreateShortcutXiaomiDialog() {
            return this.canShowCreateShortcutXiaomiDialog;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getCountOfOpeningPrivateBrowser() {
            return this.countOfOpeningPrivateBrowser;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getCreateShortcutDialogWasShown() {
            return this.createShortcutDialogWasShown;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final SearchEngine getDefaultSearchEngine() {
            return this.defaultSearchEngine;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getEnabledSearchSuggestionsDialogWasShown() {
            return this.enabledSearchSuggestionsDialogWasShown;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getSearchSuggestionsEnabled() {
            return this.searchSuggestionsEnabled;
        }
    }

    /* JADX INFO: renamed from: O0.b$c */
    /* JADX INFO: compiled from: PrivateBrowserManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final c f7655e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            List<String> listM39881e = AssetsProvider.f41761a.m39881e("/preset/popular_websites.txt", true);
            return listM39881e == null ? Collections4.m28624m() : listM39881e;
        }
    }

    public PrivateBrowserManagerImpl(Context context, PrivateBrowserSettingsStorage storage) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(storage, "storage");
        this.context = context;
        this.storage = storage;
        this.popularWebsitesList = LazyJVM.m27662b(c.f7655e);
        this.cacheSync = new Object();
        this.assistant = new a();
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: A2 */
    public boolean mo9081A2() {
        Boolean boolMo2344A2 = this.storage.mo2344A2();
        return boolMo2344A2 != null ? boolMo2344A2.booleanValue() : this.assistant.getCanShowCreateShortcutXiaomiDialog();
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: C9 */
    public List<String> mo9082C9() {
        return (List) this.popularWebsitesList.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final void m9100D() {
        File[] fileArrListFiles;
        List listM28627p = Collections4.m28627p(new File(this.context.getFilesDir().getParent() + "/app_webview/Default/Service Worker/CacheStorage"), new File(this.context.getFilesDir().getParent() + "/app_webview/Service Worker/CacheStorage"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28627p) {
            File file = (File) obj;
            if (file.exists() && file.isDirectory()) {
                arrayList.add(obj);
            }
        }
        List list = (List) CollectionExtensions.m39815b(arrayList);
        if (list == null) {
            f7642i.info("No cache directory found");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File[] fileArrListFiles2 = ((File) it.next()).listFiles();
            if (fileArrListFiles2 != null) {
                Intrinsics3.m34264d(fileArrListFiles2);
                for (File file2 : fileArrListFiles2) {
                    if (file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
                        Intrinsics3.m34264d(fileArrListFiles);
                        for (File file3 : fileArrListFiles) {
                            Intrinsics3.m34264d(file3);
                            Utils4.m37616l(file3);
                        }
                    }
                }
            }
        }
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: H8 */
    public void mo9083H8() {
        m9105e2(mo9095v3() + 1);
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: Ia */
    public void mo9084Ia(boolean z9) {
        this.storage.mo2345A3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: K1 */
    public void m9101K1() {
        List listM28627p = Collections4.m28627p(new File(this.context.getFilesDir().getParent() + "/app_webview/Default/Cookies"), new File(this.context.getFilesDir().getParent() + "/app_webview/Default/Cookies-journal"), new File(this.context.getFilesDir().getParent() + "/app_webview/Cookies"), new File(this.context.getFilesDir().getParent() + "/app_webview/Cookies-journal"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28627p) {
            if (((File) obj).exists()) {
                arrayList.add(obj);
            }
        }
        List list = (List) CollectionExtensions.m39815b(arrayList);
        if (list == null) {
            f7642i.info("No cache directory found");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public PrivateBrowserSettingsImpExData mo1066sb() {
        return new PrivateBrowserSettingsImpExData(mo9098x1(), Boolean.valueOf(mo9094o0()), Boolean.valueOf(mo9090f3()), Boolean.valueOf(mo9091g()), Boolean.valueOf(mo9085S1()), Integer.valueOf(mo9095v3()), Boolean.valueOf(mo9081A2()));
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: S1 */
    public boolean mo9085S1() {
        Boolean boolMo2352S1 = this.storage.mo2352S1();
        return boolMo2352S1 != null ? boolMo2352S1.booleanValue() : this.assistant.getCreateShortcutDialogWasShown();
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m9103U0() {
        Boolean cacheCleared = this.storage.getCacheCleared();
        if (cacheCleared != null) {
            return cacheCleared.booleanValue();
        }
        return false;
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: V6 */
    public void mo9086V6() {
        this.storage.mo2348D3(null);
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: Z7 */
    public void mo9087Z7() {
        synchronized (this.cacheSync) {
            if (m9103U0()) {
                f7642i.info("Cache already cleared");
                return;
            }
            m9101K1();
            mo9088Z8();
            m9104c2(true);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: Z8 */
    public void mo9088Z8() {
        if (WebViewAvailabilityChecker.m38049b(WebViewAvailabilityChecker.f39851a, f7642i, null, 2, null)) {
            return;
        }
        WebStorage.getInstance().deleteAllData();
        m9100D();
    }

    /* JADX INFO: renamed from: c2 */
    public void m9104c2(boolean z9) {
        this.storage.mo2350F3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: e2 */
    public void m9105e2(int i10) {
        this.storage.mo2359z3(Integer.valueOf(i10));
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: e7 */
    public void mo9089e7(boolean z9) {
        this.storage.mo2348D3(Boolean.valueOf(z9));
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: f3 */
    public boolean mo9090f3() {
        Boolean boolMo2353f3 = this.storage.mo2353f3();
        return boolMo2353f3 != null ? boolMo2353f3.booleanValue() : this.assistant.getSearchSuggestionsEnabled();
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: g */
    public boolean mo9091g() {
        Boolean boolMo2354g = this.storage.mo2354g();
        return boolMo2354g != null ? boolMo2354g.booleanValue() : this.assistant.getEnabledSearchSuggestionsDialogWasShown();
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: g4 */
    public void mo9092g4(boolean z9) {
        this.storage.mo2347C3(Boolean.valueOf(z9));
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: k5 */
    public void mo9093k5() {
        this.storage.mo2358y3(null);
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: o0 */
    public boolean mo9094o0() {
        Boolean boolMo2355o0 = this.storage.mo2355o0();
        return boolMo2355o0 != null ? boolMo2355o0.booleanValue() : this.assistant.getBrowserDefaultDialogWasShown();
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: v3 */
    public int mo9095v3() {
        Integer numMo2356v3 = this.storage.mo2356v3();
        return numMo2356v3 != null ? numMo2356v3.intValue() : this.assistant.getCountOfOpeningPrivateBrowser();
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: v7 */
    public void mo9096v7(boolean z9) {
        this.storage.mo2349E3(Boolean.valueOf(z9));
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: v8 */
    public void mo9097v8(boolean z9) {
        this.storage.mo2351G3(Boolean.valueOf(z9));
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: x1 */
    public SearchEngine mo9098x1() {
        SearchEngine searchEngineMo2357x1 = this.storage.mo2357x1();
        return searchEngineMo2357x1 == null ? this.assistant.getDefaultSearchEngine() : searchEngineMo2357x1;
    }

    @Override // p141O0.PrivateBrowserManager
    /* JADX INFO: renamed from: y3 */
    public void mo9099y3(SearchEngine value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2358y3(value);
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(PrivateBrowserSettingsImpExData params) {
        Intrinsics3.m34267g(params, "params");
        SearchEngine searchEngine = params.getSearchEngine();
        if (searchEngine != null && this.storage.mo2357x1() != searchEngine) {
            this.storage.mo2358y3(searchEngine);
        }
        Boolean browserDefaultDialogWasShown = params.getBrowserDefaultDialogWasShown();
        if (browserDefaultDialogWasShown != null && !Intrinsics3.m34262b(this.storage.mo2355o0(), browserDefaultDialogWasShown)) {
            this.storage.mo2351G3(browserDefaultDialogWasShown);
        }
        Boolean searchSuggestionsEnabled = params.getSearchSuggestionsEnabled();
        if (searchSuggestionsEnabled != null && !Intrinsics3.m34262b(this.storage.mo2353f3(), searchSuggestionsEnabled)) {
            this.storage.mo2348D3(searchSuggestionsEnabled);
        }
        Boolean enabledSearchSuggestionsDialogWasShown = params.getEnabledSearchSuggestionsDialogWasShown();
        if (enabledSearchSuggestionsDialogWasShown != null && !Intrinsics3.m34262b(this.storage.mo2354g(), enabledSearchSuggestionsDialogWasShown)) {
            this.storage.mo2347C3(enabledSearchSuggestionsDialogWasShown);
        }
        Boolean createShortcutDialogWasShown = params.getCreateShortcutDialogWasShown();
        if (createShortcutDialogWasShown == null || Intrinsics3.m34262b(this.storage.mo2352S1(), createShortcutDialogWasShown)) {
            return;
        }
        this.storage.mo2349E3(createShortcutDialogWasShown);
    }
}
