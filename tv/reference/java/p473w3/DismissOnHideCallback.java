package p473w3;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w3.b, reason: use source file name */
/* JADX INFO: compiled from: DismissOnHideCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lw3/b;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Lkotlin/Function0;", "Lm6/E;", "dismissImmediately", "<init>", "(LB6/a;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "onSlide", "(Landroid/view/View;F)V", "", "newState", "onStateChanged", "(Landroid/view/View;I)V", "a", "LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DismissOnHideCallback extends BottomSheetBehavior.BottomSheetCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> dismissImmediately;

    public DismissOnHideCallback(InterfaceC0107a<Unit> dismissImmediately) {
        Intrinsics.m19859f(dismissImmediately, "dismissImmediately");
        this.dismissImmediately = dismissImmediately;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onSlide(View bottomSheet, float slideOffset) {
        Intrinsics.m19859f(bottomSheet, "bottomSheet");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onStateChanged(View bottomSheet, int newState) {
        Intrinsics.m19859f(bottomSheet, "bottomSheet");
        if (newState == 5 || newState == 6) {
            this.dismissImmediately.invoke();
        }
    }
}
