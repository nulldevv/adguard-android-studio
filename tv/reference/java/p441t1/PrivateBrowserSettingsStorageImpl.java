package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.O, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR.\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\u0015\u0010\u000eR.\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0018\u0010\u000eR.\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u0017\u0010\f\"\u0004\b!\u0010\u000eR(\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\t\u001a\u0004\u0018\u00010#8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010$\"\u0004\b%\u0010&¨\u0006("}, m19802d2 = {"Lt1/O;", "Lt1/N;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setBrowserDefaultDialogWasShown", "(Ljava/lang/Boolean;)V", "browserDefaultDialogWasShown", "c", "f", "setSearchSuggestionsEnabled", "searchSuggestionsEnabled", DateTokenConverter.CONVERTER_KEY, "setEnabledSearchSuggestionsDialogWasShown", "enabledSearchSuggestionsDialogWasShown", "e", "setCreateShortcutDialogWasShown", "createShortcutDialogWasShown", "", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "setCountOfOpeningPrivateBrowser", "(Ljava/lang/Integer;)V", "countOfOpeningPrivateBrowser", "setCanShowCreateShortcutXiaomiDialog", "canShowCreateShortcutXiaomiDialog", "Lcom/adguard/android/model/private_browser/SearchEngine;", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "setSearchEngine", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "searchEngine", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    public PrivateBrowserSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24371a() {
        return this.prefsAdapter.mo18780a(StorageKey2.EnabledSearchSuggestionsDialogWasShown, this.enabledSearchSuggestionsDialogWasShown);
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo24372b() {
        return this.prefsAdapter.mo18780a(StorageKey2.BrowserDefaultDialogWasShown, this.browserDefaultDialogWasShown);
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: c */
    public SearchEngine mo24373c() {
        return (SearchEngine) this.prefsAdapter.mo18789j(StorageKey2.SearchEngine, SearchEngine.INSTANCE);
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo24374d() {
        return this.prefsAdapter.mo18780a(StorageKey2.CreateShortcutDialogWasShown, this.createShortcutDialogWasShown);
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo24375e() {
        return this.prefsAdapter.mo18780a(StorageKey2.CanShowCreateShortcutXiaomiDialog, this.canShowCreateShortcutXiaomiDialog);
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: f */
    public Boolean mo24376f() {
        return this.prefsAdapter.mo18780a(StorageKey2.SearchSuggestionsEnabled, this.searchSuggestionsEnabled);
    }

    @Override // p441t1.PrivateBrowserSettingsStorage
    /* JADX INFO: renamed from: g */
    public Integer mo24377g() {
        return this.prefsAdapter.mo18795p(StorageKey2.CountOfOpeningPrivateBrowser, this.countOfOpeningPrivateBrowser);
    }
}
