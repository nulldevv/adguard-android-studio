package p141O0;

import com.adguard.android.model.private_browser.SearchEngine;
import java.util.List;
import p305d0.PrivateBrowserImpexParamsApplier;
import p305d0.PrivateBrowserImpexParamsProvider;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: O0.a, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\u0005R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0014\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u001d\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010 \u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010#\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\u001c\u0010)\u001a\u00020$8&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010,\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010\u0013¨\u0006-"}, m34209d2 = {"LO0/a;", "Ld0/b;", "Ld0/a;", "Le7/E;", "Z7", "()V", "Z8", "H8", "k5", "V6", "", "", "C9", "()Ljava/util/List;", "popularWebsitesList", "", "o0", "()Z", "v8", "(Z)V", "browserDefaultDialogWasShown", "A2", "Ia", "canShowCreateShortcutXiaomiDialog", "", "v3", "()I", "setCountOfOpeningPrivateBrowser", "(I)V", "countOfOpeningPrivateBrowser", "S1", "v7", "createShortcutDialogWasShown", "g", "g4", "enabledSearchSuggestionsDialogWasShown", "Lcom/adguard/android/model/private_browser/SearchEngine;", "x1", "()Lcom/adguard/android/model/private_browser/SearchEngine;", "y3", "(Lcom/adguard/android/model/private_browser/SearchEngine;)V", "searchEngine", "f3", "e7", "searchSuggestionsEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PrivateBrowserManager extends PrivateBrowserImpexParamsProvider, PrivateBrowserImpexParamsApplier {
    /* JADX INFO: renamed from: A2 */
    boolean mo9081A2();

    /* JADX INFO: renamed from: C9 */
    List<String> mo9082C9();

    /* JADX INFO: renamed from: H8 */
    void mo9083H8();

    /* JADX INFO: renamed from: Ia */
    void mo9084Ia(boolean z9);

    /* JADX INFO: renamed from: S1 */
    boolean mo9085S1();

    /* JADX INFO: renamed from: V6 */
    void mo9086V6();

    /* JADX INFO: renamed from: Z7 */
    void mo9087Z7();

    /* JADX INFO: renamed from: Z8 */
    void mo9088Z8();

    /* JADX INFO: renamed from: e7 */
    void mo9089e7(boolean z9);

    /* JADX INFO: renamed from: f3 */
    boolean mo9090f3();

    /* JADX INFO: renamed from: g */
    boolean mo9091g();

    /* JADX INFO: renamed from: g4 */
    void mo9092g4(boolean z9);

    /* JADX INFO: renamed from: k5 */
    void mo9093k5();

    /* JADX INFO: renamed from: o0 */
    boolean mo9094o0();

    /* JADX INFO: renamed from: v3 */
    int mo9095v3();

    /* JADX INFO: renamed from: v7 */
    void mo9096v7(boolean z9);

    /* JADX INFO: renamed from: v8 */
    void mo9097v8(boolean z9);

    /* JADX INFO: renamed from: x1 */
    SearchEngine mo9098x1();

    /* JADX INFO: renamed from: y3 */
    void mo9099y3(SearchEngine searchEngine);
}
