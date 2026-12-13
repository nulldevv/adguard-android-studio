package p305d0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: d0.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: PrivateBrowserSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001\"BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b\u001c\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010#¨\u00060"}, m34209d2 = {"Ld0/c;", "LX3/b;", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "", "browserDefaultDialogWasShown", "searchSuggestionsEnabled", "enabledSearchSuggestionsDialogWasShown", "createShortcutDialogWasShown", "", "countOfOpeningPrivateBrowser", "canShowCreateShortcutXiaomiDialog", "<init>", "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/model/private_browser/SearchEngine;", "f", "()Lcom/adguard/android/model/private_browser/SearchEngine;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "j", "g", "k", "l", DateTokenConverter.CONVERTER_KEY, "m", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "n", "b", "o", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PrivateBrowserSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final SearchEngine searchEngine;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean browserDefaultDialogWasShown;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean searchSuggestionsEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean enabledSearchSuggestionsDialogWasShown;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean createShortcutDialogWasShown;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Integer countOfOpeningPrivateBrowser;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean canShowCreateShortcutXiaomiDialog;

    /* JADX INFO: renamed from: d0.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrivateBrowserSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Ld0/c$a;", "LX3/a;", "Ld0/c;", "<init>", "()V", "c", "()Ld0/c;", "Lc4/a;", "view", "b", "(Lc4/a;)Ld0/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PrivateBrowserSettingsImpExData> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateBrowserSettingsImpExData mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p(DataKey.SearchEngine.getIdentifier());
            SearchEngine searchEngine = null;
            if (strMo13978p != null) {
                for (SearchEngine searchEngine2 : SearchEngine.values()) {
                    if (Intrinsics3.m34262b(searchEngine2.name(), strMo13978p)) {
                        searchEngine = searchEngine2;
                        break;
                    }
                }
            }
            return new PrivateBrowserSettingsImpExData(searchEngine, view.mo13969g(DataKey.BrowserDefaultDialogWasShown.getIdentifier()), view.mo13969g(DataKey.SearchSuggestionsEnabled.getIdentifier()), view.mo13969g(DataKey.EnabledSearchSuggestionsDialogWasShown.getIdentifier()), view.mo13969g(DataKey.CreateShortcutDialogWasShown.getIdentifier()), view.mo13964b(DataKey.CountOfOpeningPrivateBrowser.getIdentifier()), view.mo13969g(DataKey.CanShowCreateShortcutXiaomiDialog.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final PrivateBrowserSettingsImpExData m26333c() {
            return new PrivateBrowserSettingsImpExData(null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PrivateBrowserSettingsImpExData(SearchEngine searchEngine, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, Boolean bool5) {
        this.searchEngine = searchEngine;
        this.browserDefaultDialogWasShown = bool;
        this.searchSuggestionsEnabled = bool2;
        this.enabledSearchSuggestionsDialogWasShown = bool3;
        this.createShortcutDialogWasShown = bool4;
        this.countOfOpeningPrivateBrowser = num;
        this.canShowCreateShortcutXiaomiDialog = bool5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBrowserDefaultDialogWasShown() {
        return this.browserDefaultDialogWasShown;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getCanShowCreateShortcutXiaomiDialog() {
        return this.canShowCreateShortcutXiaomiDialog;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getCountOfOpeningPrivateBrowser() {
        return this.countOfOpeningPrivateBrowser;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getCreateShortcutDialogWasShown() {
        return this.createShortcutDialogWasShown;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getEnabledSearchSuggestionsDialogWasShown() {
        return this.enabledSearchSuggestionsDialogWasShown;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivateBrowserSettingsImpExData)) {
            return false;
        }
        PrivateBrowserSettingsImpExData privateBrowserSettingsImpExData = (PrivateBrowserSettingsImpExData) other;
        return this.searchEngine == privateBrowserSettingsImpExData.searchEngine && Intrinsics3.m34262b(this.browserDefaultDialogWasShown, privateBrowserSettingsImpExData.browserDefaultDialogWasShown) && Intrinsics3.m34262b(this.searchSuggestionsEnabled, privateBrowserSettingsImpExData.searchSuggestionsEnabled) && Intrinsics3.m34262b(this.enabledSearchSuggestionsDialogWasShown, privateBrowserSettingsImpExData.enabledSearchSuggestionsDialogWasShown) && Intrinsics3.m34262b(this.createShortcutDialogWasShown, privateBrowserSettingsImpExData.createShortcutDialogWasShown) && Intrinsics3.m34262b(this.countOfOpeningPrivateBrowser, privateBrowserSettingsImpExData.countOfOpeningPrivateBrowser) && Intrinsics3.m34262b(this.canShowCreateShortcutXiaomiDialog, privateBrowserSettingsImpExData.canShowCreateShortcutXiaomiDialog);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchEngine getSearchEngine() {
        return this.searchEngine;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getSearchSuggestionsEnabled() {
        return this.searchSuggestionsEnabled;
    }

    public int hashCode() {
        SearchEngine searchEngine = this.searchEngine;
        int iHashCode = (searchEngine == null ? 0 : searchEngine.hashCode()) * 31;
        Boolean bool = this.browserDefaultDialogWasShown;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.searchSuggestionsEnabled;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.enabledSearchSuggestionsDialogWasShown;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.createShortcutDialogWasShown;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.countOfOpeningPrivateBrowser;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool5 = this.canShowCreateShortcutXiaomiDialog;
        return iHashCode6 + (bool5 != null ? bool5.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        SearchEngine searchEngine = this.searchEngine;
        if (searchEngine != null) {
            view.mo13997e(DataKey.SearchEngine.getIdentifier(), searchEngine.name());
        }
        view.mo14007o(DataKey.BrowserDefaultDialogWasShown.getIdentifier(), this.browserDefaultDialogWasShown);
        view.mo14007o(DataKey.SearchSuggestionsEnabled.getIdentifier(), this.searchSuggestionsEnabled);
        view.mo14007o(DataKey.EnabledSearchSuggestionsDialogWasShown.getIdentifier(), this.enabledSearchSuggestionsDialogWasShown);
        view.mo14007o(DataKey.CreateShortcutDialogWasShown.getIdentifier(), this.createShortcutDialogWasShown);
        view.mo14002j(DataKey.CountOfOpeningPrivateBrowser.getIdentifier(), this.countOfOpeningPrivateBrowser);
        view.mo14007o(DataKey.CanShowCreateShortcutXiaomiDialog.getIdentifier(), this.canShowCreateShortcutXiaomiDialog);
    }

    public String toString() {
        return "PrivateBrowserSettingsImpExData(searchEngine=" + this.searchEngine + ", browserDefaultDialogWasShown=" + this.browserDefaultDialogWasShown + ", searchSuggestionsEnabled=" + this.searchSuggestionsEnabled + ", enabledSearchSuggestionsDialogWasShown=" + this.enabledSearchSuggestionsDialogWasShown + ", createShortcutDialogWasShown=" + this.createShortcutDialogWasShown + ", countOfOpeningPrivateBrowser=" + this.countOfOpeningPrivateBrowser + ", canShowCreateShortcutXiaomiDialog=" + this.canShowCreateShortcutXiaomiDialog + ")";
    }
}
