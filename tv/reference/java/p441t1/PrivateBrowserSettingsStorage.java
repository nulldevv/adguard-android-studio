package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.N, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00178&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\f¨\u0006 "}, m19802d2 = {"Lt1/N;", "", "Lcom/adguard/android/model/private_browser/SearchEngine;", "c", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "setSearchEngine", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "searchEngine", "", "b", "()Ljava/lang/Boolean;", "setBrowserDefaultDialogWasShown", "(Ljava/lang/Boolean;)V", "browserDefaultDialogWasShown", "f", "setSearchSuggestionsEnabled", "searchSuggestionsEnabled", "a", "setEnabledSearchSuggestionsDialogWasShown", "enabledSearchSuggestionsDialogWasShown", DateTokenConverter.CONVERTER_KEY, "setCreateShortcutDialogWasShown", "createShortcutDialogWasShown", "", "g", "()Ljava/lang/Integer;", "setCountOfOpeningPrivateBrowser", "(Ljava/lang/Integer;)V", "countOfOpeningPrivateBrowser", "e", "setCanShowCreateShortcutXiaomiDialog", "canShowCreateShortcutXiaomiDialog", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface PrivateBrowserSettingsStorage {
    /* JADX INFO: renamed from: a */
    Boolean mo24371a();

    /* JADX INFO: renamed from: b */
    Boolean mo24372b();

    /* JADX INFO: renamed from: c */
    SearchEngine mo24373c();

    /* JADX INFO: renamed from: d */
    Boolean mo24374d();

    /* JADX INFO: renamed from: e */
    Boolean mo24375e();

    /* JADX INFO: renamed from: f */
    Boolean mo24376f();

    /* JADX INFO: renamed from: g */
    Integer mo24377g();
}
