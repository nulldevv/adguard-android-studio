package p404p4;

import android.graphics.drawable.Drawable;
import androidx.annotation.DimenRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.e, reason: use source file name */
/* JADX INFO: compiled from: BottomAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u008d\u0001\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m19802d2 = {"Lp4/e;", "Lp4/d;", "", "", "imageViewId", "", "endImageTalkback", "Landroid/graphics/drawable/Drawable;", "icon", "iconBackground", "iconSize", "iconMarginStart", "iconMarginEnd", "iconMarginTop", "iconMarginBottom", "", "animationStartInfinitely", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findAnimationImageViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIZLkotlin/jvm/functions/Function1;LB6/a;)V", "visibility", "Lm6/E;", "F", "(I)V", "enabled", "E", "(Ljava/lang/Boolean;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class BottomAnimationImageWrapper extends AnimationImageWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomAnimationImageWrapper(@IdRes int i9, String str, Drawable drawable, Drawable drawable2, @Px int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, boolean z9, Function1<? super Integer, AnimationView> findAnimationImageViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        super(i9, str, drawable, drawable2, i10, 0, i11, i12, i13, i14, z9, findAnimationImageViewById, getParentEnabled);
        Intrinsics.m19859f(findAnimationImageViewById, "findAnimationImageViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: E */
    public void m23120E(Boolean enabled) {
        m23117x(enabled);
    }

    /* JADX INFO: renamed from: F */
    public void m23121F(int visibility) {
        m23096A(visibility);
    }
}
