package p496u4;

import androidx.annotation.MenuRes;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: u4.a, reason: use source file name */
/* JADX INFO: compiled from: BottomNavigationViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lu4/a;", "Landroidx/lifecycle/ViewModel;", "", "selectionIndicatorTranslationX", "", "menu", "<init>", "(FI)V", "a", "F", "b", "()F", DateTokenConverter.CONVERTER_KEY, "(F)V", "I", "()I", "c", "(I)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BottomNavigationViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public float selectionIndicatorTranslationX;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int menu;

    public BottomNavigationViewModel() {
        this(0.0f, 0, 3, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMenu() {
        return this.menu;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getSelectionIndicatorTranslationX() {
        return this.selectionIndicatorTranslationX;
    }

    /* JADX INFO: renamed from: c */
    public final void m38331c(int i10) {
        this.menu = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m38332d(float f10) {
        this.selectionIndicatorTranslationX = f10;
    }

    public /* synthetic */ BottomNavigationViewModel(float f10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.0f : f10, (i11 & 2) != 0 ? 0 : i10);
    }

    public BottomNavigationViewModel(float f10, @MenuRes int i10) {
        this.selectionIndicatorTranslationX = f10;
        this.menu = i10;
    }
}
