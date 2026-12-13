package p225Z;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: PrivateBrowserSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001\"BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b\u001c\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010#¨\u00060"}, m19802d2 = {"LZ/b;", "La3/b;", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "", "browserDefaultDialogWasShown", "searchSuggestionsEnabled", "enabledSearchSuggestionsDialogWasShown", "createShortcutDialogWasShown", "", "countOfOpeningPrivateBrowser", "canShowCreateShortcutXiaomiDialog", "<init>", "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/model/private_browser/SearchEngine;", "f", "()Lcom/adguard/android/model/private_browser/SearchEngine;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "j", "g", "k", "l", DateTokenConverter.CONVERTER_KEY, "m", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "n", "b", "o", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: Z.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrivateBrowserSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LZ/b$a;", "La3/a;", "LZ/b;", "<init>", "()V", "c", "()LZ/b;", "Lf3/a;", "view", "b", "(Lf3/a;)LZ/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PrivateBrowserSettingsImpExData> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateBrowserSettingsImpExData mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o(DataKey.SearchEngine.getIdentifier());
            SearchEngine searchEngine = null;
            if (strMo10221o != null) {
                for (SearchEngine searchEngine2 : SearchEngine.values()) {
                    if (Intrinsics.m19854a(searchEngine2.name(), strMo10221o)) {
                        searchEngine = searchEngine2;
                        break;
                    }
                }
            }
            return new PrivateBrowserSettingsImpExData(searchEngine, view.mo10213g(DataKey.BrowserDefaultDialogWasShown.getIdentifier()), view.mo10213g(DataKey.SearchSuggestionsEnabled.getIdentifier()), view.mo10213g(DataKey.EnabledSearchSuggestionsDialogWasShown.getIdentifier()), view.mo10213g(DataKey.CreateShortcutDialogWasShown.getIdentifier()), view.mo10208b(DataKey.CountOfOpeningPrivateBrowser.getIdentifier()), view.mo10213g(DataKey.CanShowCreateShortcutXiaomiDialog.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final PrivateBrowserSettingsImpExData m8315c() {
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
        return this.searchEngine == privateBrowserSettingsImpExData.searchEngine && Intrinsics.m19854a(this.browserDefaultDialogWasShown, privateBrowserSettingsImpExData.browserDefaultDialogWasShown) && Intrinsics.m19854a(this.searchSuggestionsEnabled, privateBrowserSettingsImpExData.searchSuggestionsEnabled) && Intrinsics.m19854a(this.enabledSearchSuggestionsDialogWasShown, privateBrowserSettingsImpExData.enabledSearchSuggestionsDialogWasShown) && Intrinsics.m19854a(this.createShortcutDialogWasShown, privateBrowserSettingsImpExData.createShortcutDialogWasShown) && Intrinsics.m19854a(this.countOfOpeningPrivateBrowser, privateBrowserSettingsImpExData.countOfOpeningPrivateBrowser) && Intrinsics.m19854a(this.canShowCreateShortcutXiaomiDialog, privateBrowserSettingsImpExData.canShowCreateShortcutXiaomiDialog);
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

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        SearchEngine searchEngine = this.searchEngine;
        if (searchEngine != null) {
            view.mo10236b(DataKey.SearchEngine.getIdentifier(), searchEngine.name());
        }
        view.mo10246l(DataKey.BrowserDefaultDialogWasShown.getIdentifier(), this.browserDefaultDialogWasShown);
        view.mo10246l(DataKey.SearchSuggestionsEnabled.getIdentifier(), this.searchSuggestionsEnabled);
        view.mo10246l(DataKey.EnabledSearchSuggestionsDialogWasShown.getIdentifier(), this.enabledSearchSuggestionsDialogWasShown);
        view.mo10246l(DataKey.CreateShortcutDialogWasShown.getIdentifier(), this.createShortcutDialogWasShown);
        view.mo10241g(DataKey.CountOfOpeningPrivateBrowser.getIdentifier(), this.countOfOpeningPrivateBrowser);
        view.mo10246l(DataKey.CanShowCreateShortcutXiaomiDialog.getIdentifier(), this.canShowCreateShortcutXiaomiDialog);
    }

    public String toString() {
        return "PrivateBrowserSettingsImpExData(searchEngine=" + this.searchEngine + ", browserDefaultDialogWasShown=" + this.browserDefaultDialogWasShown + ", searchSuggestionsEnabled=" + this.searchSuggestionsEnabled + ", enabledSearchSuggestionsDialogWasShown=" + this.enabledSearchSuggestionsDialogWasShown + ", createShortcutDialogWasShown=" + this.createShortcutDialogWasShown + ", countOfOpeningPrivateBrowser=" + this.countOfOpeningPrivateBrowser + ", canShowCreateShortcutXiaomiDialog=" + this.canShowCreateShortcutXiaomiDialog + ")";
    }
}
