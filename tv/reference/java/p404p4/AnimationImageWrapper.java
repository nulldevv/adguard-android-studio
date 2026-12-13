package p404p4;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p184U3.ViewColorStrategyExtensions;
import p374m4.C6579c;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.d, reason: use source file name */
/* JADX INFO: compiled from: AnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b@\b&\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u0019*\u00020\u00122\b\b\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u0019*\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010&\u001a\u00020\u0019*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u0006*\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020\u0006*\u00020*2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u0019*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010'J\u001d\u00100\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u00010\u000fH\u0004¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00192\u0006\u00108\u001a\u000207H\u0004¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\u00192\b\b\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0004¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u000fH\u0004¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u0002H\u0004¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\u00192\b\b\u0001\u0010B\u001a\u00020\u0002H\u0004¢\u0006\u0004\bC\u0010AJ\u0019\u0010D\u001a\u00020\u00192\b\b\u0001\u0010\u001c\u001a\u00020\u0002H\u0004¢\u0006\u0004\bD\u0010AJ\u0019\u0010F\u001a\u00020\u00192\b\u0010E\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\bF\u0010GJ\u001d\u0010I\u001a\u00020\u00192\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0004¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u00020\u00192\b\u0010K\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u0002H\u0004¢\u0006\u0004\bO\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010GR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010U\u001a\u0004\bZ\u0010W\"\u0004\b[\u0010GR\"\u0010\t\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010Q\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010AR\"\u0010\n\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010Q\u001a\u0004\b_\u0010]\"\u0004\b`\u0010AR\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010Q\u001a\u0004\bT\u0010]\"\u0004\ba\u0010AR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010Q\u001a\u0004\bR\u0010]\"\u0004\bb\u0010AR\"\u0010\r\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b-\u0010Q\u001a\u0004\bc\u0010]\"\u0004\bd\u0010AR\"\u0010\u000e\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u0010Q\u001a\u0004\be\u0010]\"\u0004\bf\u0010AR\"\u0010\u0010\u001a\u00020\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u00104R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010kR$\u0010p\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010l\u001a\u0004\bY\u0010m\"\u0004\bn\u0010oR\u0018\u0010r\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010qR\u0014\u0010t\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010sR\u0014\u0010v\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010s¨\u0006w"}, m19802d2 = {"Lp4/d;", "", "", "imageViewId", "", "imageTalkback", "Landroid/graphics/drawable/Drawable;", "icon", "iconBackground", "iconSize", "iconVerticalGravity", "iconMarginStart", "iconMarginEnd", "iconMarginTop", "iconMarginBottom", "", "animationStartInfinitely", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findAnimationImageViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIIZLkotlin/jvm/functions/Function1;LB6/a;)V", "findImageViewById", "Lm6/E;", "m", "(Lkotlin/jvm/functions/Function1;)V", "drawableId", "startAnimation", "t", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;IZ)V", "drawable", "u", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V", "Landroid/widget/ImageView;", "", "intArray", "y", "(Landroid/widget/ImageView;[I)V", "g", "(Landroid/graphics/drawable/Drawable;[I)Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/LayerDrawable;", "l", "(Landroid/graphics/drawable/LayerDrawable;[I)Landroid/graphics/drawable/Drawable;", "p", "gainFocus", "isParentEnabled", "f", "(ZZ)V", "enabled", "q", "(Z)V", "x", "(Ljava/lang/Boolean;)V", "LU3/a;", "colorStrategy", "z", "(LU3/a;)V", "r", "(IZ)V", "s", "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "A", "(I)V", "size", "D", "n", "background", "o", "(Landroid/graphics/drawable/Drawable;)V", "listener", "v", "(LB6/a;)V", "text", "C", "(Ljava/lang/String;)V", "resId", "B", "e", "I", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "Landroid/graphics/drawable/Drawable;", "h", "()Landroid/graphics/drawable/Drawable;", "setIcon", "k", "getIconBackground", "setIconBackground", "getIconSize", "()I", "setIconSize", "getIconVerticalGravity", "setIconVerticalGravity", "setIconMarginStart", "setIconMarginEnd", "getIconMarginTop", "setIconMarginTop", "getIconMarginBottom", "setIconMarginBottom", "Z", "getAnimationStartInfinitely", "()Z", "setAnimationStartInfinitely", "LB6/a;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "setIconView", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V", "iconView", "Ljava/lang/Boolean;", "iconViewCustomEnabled", "[I", "stateFocusedAndEnabledArray", "w", "stateFocusedAndDisabledArray", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AnimationImageWrapper {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int imageViewId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String imageTalkback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Drawable icon;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Drawable iconBackground;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int iconSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int iconVerticalGravity;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int iconMarginStart;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int iconMarginEnd;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int iconMarginTop;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int iconMarginBottom;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean animationStartInfinitely;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public AnimationView iconView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean iconViewCustomEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final int[] stateFocusedAndEnabledArray;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int[] stateFocusedAndDisabledArray;

    public AnimationImageWrapper(@IdRes int i9, String str, Drawable drawable, Drawable drawable2, @Px int i10, int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, boolean z9, Function1<? super Integer, AnimationView> findAnimationImageViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        Intrinsics.m19859f(findAnimationImageViewById, "findAnimationImageViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
        this.imageViewId = i9;
        this.imageTalkback = str;
        this.icon = drawable;
        this.iconBackground = drawable2;
        this.iconSize = i10;
        this.iconVerticalGravity = i11;
        this.iconMarginStart = i12;
        this.iconMarginEnd = i13;
        this.iconMarginTop = i14;
        this.iconMarginBottom = i15;
        this.animationStartInfinitely = z9;
        this.getParentEnabled = getParentEnabled;
        Integer numValueOf = Integer.valueOf(R.attr.state_focused);
        this.stateFocusedAndEnabledArray = _Collections.m21900Y0(Collections5.m22328p(numValueOf, Integer.valueOf(R.attr.state_enabled)));
        this.stateFocusedAndDisabledArray = _Collections.m21900Y0(Collections5.m22328p(numValueOf, -16842910));
        m23107m(findAnimationImageViewById);
    }

    /* JADX INFO: renamed from: w */
    public static final void m23095w(InterfaceC0107a listener, View view) {
        Intrinsics.m19859f(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: renamed from: A */
    public final void m23096A(int visibility) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setVisibility(visibility);
    }

    /* JADX INFO: renamed from: B */
    public final void m23097B(int resId) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setContentDescription(animationView.getContext().getString(resId));
    }

    /* JADX INFO: renamed from: C */
    public final void m23098C(String text) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setContentDescription(text);
    }

    /* JADX INFO: renamed from: D */
    public final void m23099D(@Px int size) {
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            animationView.getLayoutParams().height = size;
            animationView.getLayoutParams().width = size;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m23100f(boolean gainFocus, boolean isParentEnabled) {
        Boolean bool = this.iconViewCustomEnabled;
        if (bool != null) {
            isParentEnabled = bool.booleanValue();
        }
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        if (gainFocus && isParentEnabled) {
            m23118y(animationView, this.stateFocusedAndEnabledArray);
            m23110p(animationView, this.stateFocusedAndEnabledArray);
        } else if (!gainFocus || isParentEnabled) {
            m23115u(animationView, this.icon, false);
            animationView.setBackground(this.iconBackground);
        } else {
            m23118y(animationView, this.stateFocusedAndDisabledArray);
            m23110p(animationView, this.stateFocusedAndDisabledArray);
        }
    }

    @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    /* JADX INFO: renamed from: g */
    public final Drawable m23101g(Drawable drawable, int[] iArr) {
        Drawable stateDrawable;
        StateListDrawable stateListDrawable = drawable instanceof StateListDrawable ? (StateListDrawable) drawable : null;
        if (stateListDrawable == null) {
            return drawable;
        }
        Integer numValueOf = Integer.valueOf(stateListDrawable.findStateDrawableIndex(iArr));
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        return (num == null || (stateDrawable = stateListDrawable.getStateDrawable(num.intValue())) == null) ? drawable : stateDrawable;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getIconMarginEnd() {
        return this.iconMarginEnd;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getIconMarginStart() {
        return this.iconMarginStart;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final AnimationView getIconView() {
        return this.iconView;
    }

    @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    /* JADX INFO: renamed from: l */
    public final Drawable m23106l(LayerDrawable layerDrawable, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i9 = 0; i9 < numberOfLayers; i9++) {
            Drawable drawable = layerDrawable.getDrawable(i9);
            StateListDrawable stateListDrawable = drawable instanceof StateListDrawable ? (StateListDrawable) drawable : null;
            if (stateListDrawable != null) {
                Integer numValueOf = Integer.valueOf(stateListDrawable.findStateDrawableIndex(iArr));
                Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
                if (num != null) {
                    Drawable stateDrawable = stateListDrawable.getStateDrawable(num.intValue());
                    if (stateDrawable == null) {
                        arrayList.add(drawable);
                    } else {
                        Intrinsics.m19856c(stateDrawable);
                        arrayList.add(stateDrawable);
                    }
                } else {
                    arrayList.add(drawable);
                }
            } else {
                arrayList.add(drawable);
            }
        }
        return new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
    }

    /* JADX INFO: renamed from: m */
    public final void m23107m(Function1<? super Integer, AnimationView> findImageViewById) {
        AnimationView animationViewInvoke = findImageViewById.invoke(Integer.valueOf(this.imageViewId));
        if (animationViewInvoke != null) {
            if (this.iconSize != 0) {
                animationViewInvoke.getLayoutParams().height = this.iconSize;
                animationViewInvoke.getLayoutParams().width = this.iconSize;
            }
            C6579c.m21440a(animationViewInvoke, this.iconVerticalGravity, (480 & 2) != 0 ? 0 : this.iconMarginStart, (480 & 4) != 0 ? 0 : this.iconMarginEnd, (480 & 8) != 0 ? 0 : this.iconMarginTop, (480 & 16) != 0 ? 0 : this.iconMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            m23115u(animationViewInvoke, this.icon, this.animationStartInfinitely);
            animationViewInvoke.setBackground(this.iconBackground);
            animationViewInvoke.setContentDescription(this.imageTalkback);
        } else {
            animationViewInvoke = null;
        }
        this.iconView = animationViewInvoke;
    }

    /* JADX INFO: renamed from: n */
    public final void m23108n(@DrawableRes int drawableId) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setBackgroundResource(drawableId);
        this.iconBackground = animationView.getBackground();
    }

    /* JADX INFO: renamed from: o */
    public final void m23109o(Drawable background) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setBackground(background);
        this.iconBackground = background;
    }

    /* JADX INFO: renamed from: p */
    public final void m23110p(ImageView imageView, int[] iArr) {
        Drawable stateDrawable;
        if (AndroidVersion.f18740a.m21832e()) {
            Drawable background = imageView.getBackground();
            StateListDrawable stateListDrawable = background instanceof StateListDrawable ? (StateListDrawable) background : null;
            if (stateListDrawable == null) {
                return;
            }
            Integer numValueOf = Integer.valueOf(stateListDrawable.findStateDrawableIndex(iArr));
            Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
            if (num == null || (stateDrawable = stateListDrawable.getStateDrawable(num.intValue())) == null) {
                return;
            }
            imageView.setBackground(stateDrawable);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m23111q(boolean enabled) {
        AnimationView animationView;
        if (this.iconViewCustomEnabled != null || (animationView = this.iconView) == null) {
            return;
        }
        animationView.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: r */
    public final void m23112r(@DrawableRes int drawableId, boolean startAnimation) {
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            m23114t(animationView, drawableId, startAnimation);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m23113s(Drawable icon, boolean startAnimation) {
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            m23115u(animationView, icon, startAnimation);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m23114t(AnimationView animationView, @DrawableRes int i9, boolean z9) {
        if (i9 == 0) {
            animationView.setVisibility(8);
            return;
        }
        animationView.m12132e();
        animationView.setImageResource(i9);
        this.icon = animationView.getDrawable();
        if (animationView.getVisibility() != 0) {
            animationView.setVisibility(0);
        }
        if (z9) {
            animationView.m12131d();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m23115u(AnimationView animationView, Drawable drawable, boolean z9) {
        if (drawable == null) {
            animationView.setVisibility(8);
            return;
        }
        animationView.m12132e();
        animationView.setImageDrawable(drawable);
        this.icon = drawable;
        if (animationView.getVisibility() != 0) {
            animationView.setVisibility(0);
        }
        if (z9) {
            animationView.m12131d();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m23116v(final InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            animationView.setOnClickListener(new View.OnClickListener() { // from class: p4.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AnimationImageWrapper.m23095w(listener, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m23117x(Boolean enabled) {
        this.iconViewCustomEnabled = enabled;
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        animationView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: y */
    public final void m23118y(ImageView imageView, int[] iArr) {
        Drawable drawableM23101g;
        if (AndroidVersion.f18740a.m21832e()) {
            Drawable drawable = imageView.getDrawable();
            LayerDrawable layerDrawable = drawable instanceof LayerDrawable ? (LayerDrawable) drawable : null;
            if (layerDrawable == null || (drawableM23101g = m23106l(layerDrawable, iArr)) == null) {
                Drawable drawable2 = imageView.getDrawable();
                if (drawable2 == null) {
                    return;
                } else {
                    drawableM23101g = m23101g(drawable2, iArr);
                }
            }
            imageView.setImageDrawable(drawableM23101g);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m23119z(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            ViewColorStrategyExtensions.m6516a(animationView, colorStrategy);
        }
    }
}
