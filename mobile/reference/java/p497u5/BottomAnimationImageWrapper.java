package p497u5;

import android.graphics.drawable.Drawable;
import androidx.annotation.DimenRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u5.e, reason: use source file name */
/* JADX INFO: compiled from: BottomAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u008d\u0001\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m34209d2 = {"Lu5/e;", "Lu5/d;", "", "", "imageViewId", "", "endImageTalkback", "Landroid/graphics/drawable/Drawable;", "icon", "iconBackground", "iconSize", "iconMarginStart", "iconMarginEnd", "iconMarginTop", "iconMarginBottom", "", "animationStartInfinitely", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findAnimationImageViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIZLkotlin/jvm/functions/Function1;Lt7/a;)V", "drawableId", "startAnimation", "Le7/E;", "K", "(IZ)V", "visibility", "M", "(I)V", "enabled", "L", "(Ljava/lang/Boolean;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class BottomAnimationImageWrapper extends AnimationImageWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomAnimationImageWrapper(@IdRes int i10, String str, Drawable drawable, Drawable drawable2, @Px int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, boolean z9, Function1<? super Integer, AnimationView> findAnimationImageViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        super(i10, str, drawable, drawable2, i11, 0, i12, i13, i14, i15, z9, findAnimationImageViewById, getParentEnabled);
        Intrinsics3.m34267g(findAnimationImageViewById, "findAnimationImageViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: K */
    public void m38369K(int drawableId, boolean startAnimation) {
        m38366x(drawableId, startAnimation);
    }

    /* JADX INFO: renamed from: L */
    public void m38370L(Boolean enabled) {
        m38347D(enabled);
    }

    /* JADX INFO: renamed from: M */
    public void m38371M(int visibility) {
        m38350G(visibility);
    }
}
