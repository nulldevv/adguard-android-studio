package p505v2;

import com.adguard.android.model.private_browser.SearchEngine;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: v2.A, reason: use source file name */
/* JADX INFO: compiled from: SuggestionProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lv2/A;", "", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "", "searchQuery", "", "a", "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SuggestionProvider {
    /* JADX INFO: renamed from: a */
    List<String> mo39146a(SearchEngine searchEngine, String searchQuery);
}
