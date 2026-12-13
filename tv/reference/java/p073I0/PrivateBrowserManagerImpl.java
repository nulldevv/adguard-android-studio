package p073I0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import java.util.List;
import p016B6.InterfaceC0107a;
import p225Z.PrivateBrowserSettingsImpExData;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p441t1.PrivateBrowserSettingsStorage;
import p444t4.AssetsProvider;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I0.b, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 =2\u00020\u0001:\u0002>?B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010*\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R$\u00100\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R$\u00103\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R$\u00109\u001a\u0002042\u0006\u0010\u001f\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010<\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010'\"\u0004\b;\u0010)¨\u0006@"}, m19802d2 = {"LI0/b;", "LI0/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt1/N;", "storage", "<init>", "(Landroid/content/Context;Lt1/N;)V", "LZ/b;", "z0", "()LZ/b;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "Lt1/N;", "", "", "e", "Lm6/g;", "getPopularWebsitesList", "()Ljava/util/List;", "popularWebsitesList", "", "f", "Ljava/lang/Object;", "cacheSync", "LI0/b$a;", "g", "LI0/b$a;", "assistant", "Lcom/adguard/android/model/private_browser/SearchEngine;", "value", "V1", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "setSearchEngine", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "searchEngine", "", "O0", "()Z", "setBrowserDefaultDialogWasShown", "(Z)V", "browserDefaultDialogWasShown", "W1", "setSearchSuggestionsEnabled", "searchSuggestionsEnabled", "U1", "setEnabledSearchSuggestionsDialogWasShown", "enabledSearchSuggestionsDialogWasShown", "T1", "setCreateShortcutDialogWasShown", "createShortcutDialogWasShown", "", "S1", "()I", "setCountOfOpeningPrivateBrowser", "(I)V", "countOfOpeningPrivateBrowser", "R1", "setCanShowCreateShortcutXiaomiDialog", "canShowCreateShortcutXiaomiDialog", "h", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrivateBrowserManagerImpl implements PrivateBrowserManager {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f1981i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PrivateBrowserManager.class));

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

    /* JADX INFO: renamed from: I0.b$a */
    /* JADX INFO: compiled from: PrivateBrowserManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0011\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0014\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0015\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0019\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u001b"}, m19802d2 = {"LI0/b$a;", "", "<init>", "()V", "Lcom/adguard/android/model/private_browser/SearchEngine;", "a", "Lcom/adguard/android/model/private_browser/SearchEngine;", "e", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "defaultSearchEngine", "", "b", "Z", "()Z", "browserDefaultDialogWasShown", "c", "g", "searchSuggestionsEnabled", DateTokenConverter.CONVERTER_KEY, "f", "enabledSearchSuggestionsDialogWasShown", "createShortcutDialogWasShown", "", "I", "()I", "countOfOpeningPrivateBrowser", "canShowCreateShortcutXiaomiDialog", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: I0.b$c */
    /* JADX INFO: compiled from: PrivateBrowserManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final c f1994e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            List<String> listM24705e = AssetsProvider.f20767a.m24705e("/preset/popular_websites.txt", true);
            return listM24705e == null ? Collections5.m22325m() : listM24705e;
        }
    }

    public PrivateBrowserManagerImpl(Context context, PrivateBrowserSettingsStorage storage) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(storage, "storage");
        this.context = context;
        this.storage = storage;
        this.popularWebsitesList = LazyJVM.m21605a(c.f1994e);
        this.cacheSync = new Object();
        this.assistant = new a();
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m2348O0() {
        Boolean boolMo24372b = this.storage.mo24372b();
        return boolMo24372b != null ? boolMo24372b.booleanValue() : this.assistant.getBrowserDefaultDialogWasShown();
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m2349R1() {
        Boolean boolMo24375e = this.storage.mo24375e();
        return boolMo24375e != null ? boolMo24375e.booleanValue() : this.assistant.getCanShowCreateShortcutXiaomiDialog();
    }

    /* JADX INFO: renamed from: S1 */
    public int m2350S1() {
        Integer numMo24377g = this.storage.mo24377g();
        return numMo24377g != null ? numMo24377g.intValue() : this.assistant.getCountOfOpeningPrivateBrowser();
    }

    /* JADX INFO: renamed from: T1 */
    public boolean m2351T1() {
        Boolean boolMo24374d = this.storage.mo24374d();
        return boolMo24374d != null ? boolMo24374d.booleanValue() : this.assistant.getCreateShortcutDialogWasShown();
    }

    /* JADX INFO: renamed from: U1 */
    public boolean m2352U1() {
        Boolean boolMo24371a = this.storage.mo24371a();
        return boolMo24371a != null ? boolMo24371a.booleanValue() : this.assistant.getEnabledSearchSuggestionsDialogWasShown();
    }

    /* JADX INFO: renamed from: V1 */
    public SearchEngine m2353V1() {
        SearchEngine searchEngineMo24373c = this.storage.mo24373c();
        return searchEngineMo24373c == null ? this.assistant.getDefaultSearchEngine() : searchEngineMo24373c;
    }

    /* JADX INFO: renamed from: W1 */
    public boolean m2354W1() {
        Boolean boolMo24376f = this.storage.mo24376f();
        return boolMo24376f != null ? boolMo24376f.booleanValue() : this.assistant.getSearchSuggestionsEnabled();
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public PrivateBrowserSettingsImpExData mo44P1() {
        return new PrivateBrowserSettingsImpExData(m2353V1(), Boolean.valueOf(m2348O0()), Boolean.valueOf(m2354W1()), Boolean.valueOf(m2352U1()), Boolean.valueOf(m2351T1()), Integer.valueOf(m2350S1()), Boolean.valueOf(m2349R1()));
    }
}
