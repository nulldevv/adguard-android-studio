package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.O, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR.\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR.\u0010$\u001a\u0004\u0018\u00010\u001d2\b\u0010\t\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010'\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u000fR$\u0010+\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010\u000b\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR(\u00101\u001a\u0004\u0018\u00010,2\b\u0010\t\u001a\u0004\u0018\u00010,8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, m34209d2 = {"LE1/O;", "LE1/N;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Boolean;", "o0", "()Ljava/lang/Boolean;", "G3", "(Ljava/lang/Boolean;)V", "browserDefaultDialogWasShown", "c", "f3", "D3", "searchSuggestionsEnabled", DateTokenConverter.CONVERTER_KEY, "g", "C3", "enabledSearchSuggestionsDialogWasShown", "e", "S1", "E3", "createShortcutDialogWasShown", "", "f", "Ljava/lang/Integer;", "v3", "()Ljava/lang/Integer;", "z3", "(Ljava/lang/Integer;)V", "countOfOpeningPrivateBrowser", "A2", "A3", "canShowCreateShortcutXiaomiDialog", "h", "B3", "F3", "cacheCleared", "Lcom/adguard/android/model/private_browser/SearchEngine;", "x1", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "y3", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "searchEngine", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserSettingsStorageImpl implements PrivateBrowserSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean browserDefaultDialogWasShown;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean searchSuggestionsEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean enabledSearchSuggestionsDialogWasShown;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean createShortcutDialogWasShown;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Integer countOfOpeningPrivateBrowser;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Boolean canShowCreateShortcutXiaomiDialog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean cacheCleared;

    public PrivateBrowserSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: A2 */
    public Boolean mo2344A2() {
        return this.prefsAdapter.mo9397s(StorageKey2.CanShowCreateShortcutXiaomiDialog, this.canShowCreateShortcutXiaomiDialog);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: A3 */
    public void mo2345A3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.CanShowCreateShortcutXiaomiDialog, bool);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: B3, reason: from getter */
    public Boolean getCacheCleared() {
        return this.cacheCleared;
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: C3 */
    public void mo2347C3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnabledSearchSuggestionsDialogWasShown, bool);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: D3 */
    public void mo2348D3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.SearchSuggestionsEnabled, bool);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: E3 */
    public void mo2349E3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.CreateShortcutDialogWasShown, bool);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: F3 */
    public void mo2350F3(Boolean bool) {
        this.cacheCleared = bool;
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: G3 */
    public void mo2351G3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.BrowserDefaultDialogWasShown, bool);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: S1 */
    public Boolean mo2352S1() {
        return this.prefsAdapter.mo9397s(StorageKey2.CreateShortcutDialogWasShown, this.createShortcutDialogWasShown);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: f3 */
    public Boolean mo2353f3() {
        return this.prefsAdapter.mo9397s(StorageKey2.SearchSuggestionsEnabled, this.searchSuggestionsEnabled);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: g */
    public Boolean mo2354g() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnabledSearchSuggestionsDialogWasShown, this.enabledSearchSuggestionsDialogWasShown);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: o0 */
    public Boolean mo2355o0() {
        return this.prefsAdapter.mo9397s(StorageKey2.BrowserDefaultDialogWasShown, this.browserDefaultDialogWasShown);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: v3 */
    public Integer mo2356v3() {
        return this.prefsAdapter.mo9386h(StorageKey2.CountOfOpeningPrivateBrowser, this.countOfOpeningPrivateBrowser);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: x1 */
    public SearchEngine mo2357x1() {
        return (SearchEngine) this.prefsAdapter.mo9394p(StorageKey2.SearchEngine, SearchEngine.INSTANCE);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: y3 */
    public void mo2358y3(SearchEngine searchEngine) {
        this.prefsAdapter.mo9382d(StorageKey2.SearchEngine, searchEngine);
    }

    @Override // p042E1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: z3 */
    public void mo2359z3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.CountOfOpeningPrivateBrowser, num);
    }
}
