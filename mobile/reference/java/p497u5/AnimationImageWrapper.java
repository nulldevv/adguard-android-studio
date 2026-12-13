package p497u5;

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
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import java.util.ArrayList;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p464r5.C10075a;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u5.d, reason: use source file name */
/* JADX INFO: compiled from: AnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\bA\b&\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u0019*\u00020\u00122\b\b\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u0019*\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010&\u001a\u00020\u0019*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u0006*\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020\u0006*\u00020*2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u0019*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010'J\u001d\u00100\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u00010\u000fH\u0004¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00192\u0006\u00108\u001a\u000207H\u0004¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\u00192\b\b\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0004¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u000fH\u0004¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u0002H\u0004¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\u00192\b\b\u0001\u0010B\u001a\u00020\u0002H\u0004¢\u0006\u0004\bC\u0010AJ\u0019\u0010D\u001a\u00020\u00192\b\b\u0001\u0010\u001c\u001a\u00020\u0002H\u0004¢\u0006\u0004\bD\u0010AJ\u0019\u0010F\u001a\u00020\u00192\b\u0010E\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\bF\u0010GJ\u001d\u0010I\u001a\u00020\u00192\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0004¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u00020\u00192\b\u0010K\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u0002H\u0004¢\u0006\u0004\bO\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010GR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010T\u001a\u0004\bX\u0010V\"\u0004\bY\u0010GR\"\u0010\t\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010L\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010AR\"\u0010\n\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b]\u0010L\u001a\u0004\b^\u0010[\"\u0004\b_\u0010AR\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010L\u001a\u0004\b`\u0010[\"\u0004\ba\u0010AR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010L\u001a\u0004\bb\u0010[\"\u0004\bc\u0010AR\"\u0010\r\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b`\u0010L\u001a\u0004\bd\u0010[\"\u0004\be\u0010AR\"\u0010\u000e\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010L\u001a\u0004\bg\u0010[\"\u0004\bh\u0010AR\"\u0010\u0010\u001a\u00020\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u00104R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010mR$\u0010r\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010n\u001a\u0004\bf\u0010o\"\u0004\bp\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010sR\u0014\u0010v\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010uR\u0014\u0010w\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010u¨\u0006x"}, m34209d2 = {"Lu5/d;", "", "", "imageViewId", "", "imageTalkback", "Landroid/graphics/drawable/Drawable;", "icon", "iconBackground", "iconSize", "iconVerticalGravity", "iconMarginStart", "iconMarginEnd", "iconMarginTop", "iconMarginBottom", "", "animationStartInfinitely", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findAnimationImageViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIIZLkotlin/jvm/functions/Function1;Lt7/a;)V", "findImageViewById", "Le7/E;", "s", "(Lkotlin/jvm/functions/Function1;)V", "drawableId", "startAnimation", "z", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;IZ)V", "drawable", "A", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V", "Landroid/widget/ImageView;", "", "intArray", "E", "(Landroid/widget/ImageView;[I)V", "l", "(Landroid/graphics/drawable/Drawable;[I)Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/LayerDrawable;", "r", "(Landroid/graphics/drawable/LayerDrawable;[I)Landroid/graphics/drawable/Drawable;", "v", "gainFocus", "isParentEnabled", "k", "(ZZ)V", "enabled", "w", "(Z)V", "D", "(Ljava/lang/Boolean;)V", "LX4/a;", "colorStrategy", "F", "(LX4/a;)V", "x", "(IZ)V", "y", "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "G", "(I)V", "size", "J", "t", "background", "u", "(Landroid/graphics/drawable/Drawable;)V", "listener", "B", "(Lt7/a;)V", "text", "I", "(Ljava/lang/String;)V", "resId", "H", "e", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "Landroid/graphics/drawable/Drawable;", "n", "()Landroid/graphics/drawable/Drawable;", "setIcon", "getIconBackground", "setIconBackground", "getIconSize", "()I", "setIconSize", "m", "getIconVerticalGravity", "setIconVerticalGravity", "p", "setIconMarginStart", "o", "setIconMarginEnd", "getIconMarginTop", "setIconMarginTop", "q", "getIconMarginBottom", "setIconMarginBottom", "Z", "getAnimationStartInfinitely", "()Z", "setAnimationStartInfinitely", "Lt7/a;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "setIconView", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V", "iconView", "Ljava/lang/Boolean;", "iconViewCustomEnabled", "[I", "stateFocusedAndEnabledArray", "stateFocusedAndDisabledArray", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public AnimationView iconView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean iconViewCustomEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final int[] stateFocusedAndEnabledArray;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int[] stateFocusedAndDisabledArray;

    public AnimationImageWrapper(@IdRes int i10, String str, Drawable drawable, Drawable drawable2, @Px int i11, int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16, boolean z9, Function1<? super Integer, AnimationView> findAnimationImageViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(findAnimationImageViewById, "findAnimationImageViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.imageViewId = i10;
        this.imageTalkback = str;
        this.icon = drawable;
        this.iconBackground = drawable2;
        this.iconSize = i11;
        this.iconVerticalGravity = i12;
        this.iconMarginStart = i13;
        this.iconMarginEnd = i14;
        this.iconMarginTop = i15;
        this.iconMarginBottom = i16;
        this.animationStartInfinitely = z9;
        this.getParentEnabled = getParentEnabled;
        Integer numValueOf = Integer.valueOf(R.attr.state_focused);
        this.stateFocusedAndEnabledArray = _Collections.m28192Y0(Collections4.m28627p(numValueOf, Integer.valueOf(R.attr.state_enabled)));
        this.stateFocusedAndDisabledArray = _Collections.m28192Y0(Collections4.m28627p(numValueOf, -16842910));
        m38361s(findAnimationImageViewById);
    }

    /* JADX INFO: renamed from: C */
    public static final void m38343C(InterfaceC10177a listener, View view) {
        Intrinsics3.m34267g(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: renamed from: A */
    public final void m38345A(AnimationView animationView, Drawable drawable, boolean z9) {
        if (drawable == null) {
            animationView.setVisibility(8);
            return;
        }
        animationView.m24171e();
        animationView.setImageDrawable(drawable);
        this.icon = drawable;
        if (animationView.getVisibility() != 0) {
            animationView.setVisibility(0);
        }
        if (z9) {
            animationView.m24170d();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m38346B(final InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            animationView.setOnClickListener(new View.OnClickListener() { // from class: u5.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AnimationImageWrapper.m38343C(listener, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m38347D(Boolean enabled) {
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

    /* JADX INFO: renamed from: E */
    public final void m38348E(ImageView imageView, int[] iArr) {
        Drawable drawableM38355l;
        if (AndroidVersion.f36465a.m33748e()) {
            Drawable drawable = imageView.getDrawable();
            LayerDrawable layerDrawable = drawable instanceof LayerDrawable ? (LayerDrawable) drawable : null;
            if (layerDrawable == null || (drawableM38355l = m38360r(layerDrawable, iArr)) == null) {
                Drawable drawable2 = imageView.getDrawable();
                if (drawable2 == null) {
                    return;
                } else {
                    drawableM38355l = m38355l(drawable2, iArr);
                }
            }
            imageView.setImageDrawable(drawableM38355l);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m38349F(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            ViewColorStrategyExtensions.m13526g(animationView, colorStrategy);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m38350G(int visibility) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setVisibility(visibility);
    }

    /* JADX INFO: renamed from: H */
    public final void m38351H(int resId) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setContentDescription(animationView.getContext().getString(resId));
    }

    /* JADX INFO: renamed from: I */
    public final void m38352I(String text) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setContentDescription(text);
    }

    /* JADX INFO: renamed from: J */
    public final void m38353J(@Px int size) {
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            animationView.getLayoutParams().height = size;
            animationView.getLayoutParams().width = size;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m38354k(boolean gainFocus, boolean isParentEnabled) {
        Boolean bool = this.iconViewCustomEnabled;
        if (bool != null) {
            isParentEnabled = bool.booleanValue();
        }
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        if (gainFocus && isParentEnabled) {
            m38348E(animationView, this.stateFocusedAndEnabledArray);
            m38364v(animationView, this.stateFocusedAndEnabledArray);
        } else if (!gainFocus || isParentEnabled) {
            m38345A(animationView, this.icon, false);
            animationView.setBackground(this.iconBackground);
        } else {
            m38348E(animationView, this.stateFocusedAndDisabledArray);
            m38364v(animationView, this.stateFocusedAndDisabledArray);
        }
    }

    @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    /* JADX INFO: renamed from: l */
    public final Drawable m38355l(Drawable drawable, int[] iArr) {
        Drawable stateDrawable;
        StateListDrawable stateListDrawable = drawable instanceof StateListDrawable ? (StateListDrawable) drawable : null;
        if (stateListDrawable == null) {
            return drawable;
        }
        Integer numValueOf = Integer.valueOf(stateListDrawable.findStateDrawableIndex(iArr));
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        return (num == null || (stateDrawable = stateListDrawable.getStateDrawable(num.intValue())) == null) ? drawable : stateDrawable;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getIconMarginEnd() {
        return this.iconMarginEnd;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getIconMarginStart() {
        return this.iconMarginStart;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final AnimationView getIconView() {
        return this.iconView;
    }

    @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    /* JADX INFO: renamed from: r */
    public final Drawable m38360r(LayerDrawable layerDrawable, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i10 = 0; i10 < numberOfLayers; i10++) {
            Drawable drawable = layerDrawable.getDrawable(i10);
            StateListDrawable stateListDrawable = drawable instanceof StateListDrawable ? (StateListDrawable) drawable : null;
            if (stateListDrawable != null) {
                Integer numValueOf = Integer.valueOf(stateListDrawable.findStateDrawableIndex(iArr));
                Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
                if (num != null) {
                    Drawable stateDrawable = stateListDrawable.getStateDrawable(num.intValue());
                    if (stateDrawable == null) {
                        arrayList.add(drawable);
                    } else {
                        Intrinsics3.m34264d(stateDrawable);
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

    /* JADX INFO: renamed from: s */
    public final void m38361s(Function1<? super Integer, AnimationView> findImageViewById) {
        AnimationView animationViewInvoke = findImageViewById.invoke(Integer.valueOf(this.imageViewId));
        if (animationViewInvoke != null) {
            if (this.iconSize != 0) {
                animationViewInvoke.getLayoutParams().height = this.iconSize;
                animationViewInvoke.getLayoutParams().width = this.iconSize;
            }
            C10075a.m37764a(animationViewInvoke, this.iconVerticalGravity, (480 & 2) != 0 ? 0 : this.iconMarginStart, (480 & 4) != 0 ? 0 : this.iconMarginEnd, (480 & 8) != 0 ? 0 : this.iconMarginTop, (480 & 16) != 0 ? 0 : this.iconMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            m38345A(animationViewInvoke, this.icon, this.animationStartInfinitely);
            animationViewInvoke.setBackground(this.iconBackground);
            animationViewInvoke.setContentDescription(this.imageTalkback);
        } else {
            animationViewInvoke = null;
        }
        this.iconView = animationViewInvoke;
    }

    /* JADX INFO: renamed from: t */
    public final void m38362t(@DrawableRes int drawableId) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setBackgroundResource(drawableId);
        this.iconBackground = animationView.getBackground();
    }

    /* JADX INFO: renamed from: u */
    public final void m38363u(Drawable background) {
        AnimationView animationView = this.iconView;
        if (animationView == null) {
            return;
        }
        animationView.setBackground(background);
        this.iconBackground = background;
    }

    /* JADX INFO: renamed from: v */
    public final void m38364v(ImageView imageView, int[] iArr) {
        Drawable stateDrawable;
        if (AndroidVersion.f36465a.m33748e()) {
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

    /* JADX INFO: renamed from: w */
    public void m38365w(boolean enabled) {
        AnimationView animationView;
        if (this.iconViewCustomEnabled != null || (animationView = this.iconView) == null) {
            return;
        }
        animationView.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: x */
    public final void m38366x(@DrawableRes int drawableId, boolean startAnimation) {
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            m38368z(animationView, drawableId, startAnimation);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m38367y(Drawable icon, boolean startAnimation) {
        AnimationView animationView = this.iconView;
        if (animationView != null) {
            m38345A(animationView, icon, startAnimation);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m38368z(AnimationView animationView, @DrawableRes int i10, boolean z9) {
        if (i10 == 0) {
            animationView.setVisibility(8);
            return;
        }
        animationView.m24171e();
        animationView.setImageResource(i10);
        this.icon = animationView.getDrawable();
        if (animationView.getVisibility() != 0) {
            animationView.setVisibility(0);
        }
        if (z9) {
            animationView.m24170d();
        }
    }
}
