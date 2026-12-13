package p483x3;

import androidx.annotation.MenuRes;
import androidx.p516lifecycle.ViewModel;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: x3.a, reason: use source file name */
/* JADX INFO: compiled from: BottomNavigationViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lx3/a;", "Landroidx/lifecycle/ViewModel;", "", "selectionIndicatorTranslationX", "", "menu", "<init>", "(FI)V", "a", "F", "getSelectionIndicatorTranslationX$common_release", "()F", "setSelectionIndicatorTranslationX$common_release", "(F)V", "b", "I", "getMenu$common_release", "()I", "setMenu$common_release", "(I)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BottomNavigationViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public float selectionIndicatorTranslationX;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int menu;

    public BottomNavigationViewModel() {
        this(0.0f, 0, 3, null);
    }

    public /* synthetic */ BottomNavigationViewModel(float f9, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f9, (i10 & 2) != 0 ? 0 : i9);
    }

    public BottomNavigationViewModel(float f9, @MenuRes int i9) {
        this.selectionIndicatorTranslationX = f9;
        this.menu = i9;
    }
}
