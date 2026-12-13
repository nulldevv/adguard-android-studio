package p475s5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p225W4.ApplyConfigExtensions;
import p225W4.FontStyleExtensions;
import p488t7.InterfaceC10177a;
import p538y3.ColorStateListExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s5.a, reason: use source file name */
/* JADX INFO: compiled from: ButtonWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b*\b\u0016\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0004\u0012\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\fH\u0004¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\"2\b\b\u0001\u0010%\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\"2\b\b\u0001\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u0010'J\u0017\u00102\u001a\u00020\"2\b\b\u0001\u00101\u001a\u00020\u0004¢\u0006\u0004\b2\u0010'J\u0015\u00104\u001a\u00020\"2\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b4\u0010'J\u0017\u00106\u001a\u00020\"2\b\b\u0001\u00105\u001a\u00020\u0004¢\u0006\u0004\b6\u0010'J\u0017\u00108\u001a\u00020\"2\b\b\u0001\u00107\u001a\u00020\u0004¢\u0006\u0004\b8\u0010'J\u0017\u0010:\u001a\u00020\"2\b\b\u0001\u00109\u001a\u00020\u0004¢\u0006\u0004\b:\u0010'J\u0015\u0010<\u001a\u00020\"2\u0006\u0010;\u001a\u00020\f¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\"¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u00020\"2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010CR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010DR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010FR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010GR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010CR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010CR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010CR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010CR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010HR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010CR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010CR\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010CR\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010CR\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010CR\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010CR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, m34209d2 = {"Ls5/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "buttonId", "", "buttonText", "Landroid/content/res/ColorStateList;", "buttonTextColor", "", "buttonTextSize", "", "buttonTextAllCaps", "buttonTextMarginStart", "buttonTextMarginTop", "buttonTextMarginEnd", "buttonTextMarginBottom", "Landroid/graphics/drawable/Drawable;", "buttonBackground", "buttonMinWidth", "buttonMinHeight", "buttonTextPaddingStart", "buttonTextPaddingTop", "buttonTextPaddingEnd", "buttonTextPaddingBottom", "Lkotlin/Function1;", "Landroid/widget/Button;", "findButtonViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/Context;ILjava/lang/CharSequence;Landroid/content/res/ColorStateList;FZIIIILandroid/graphics/drawable/Drawable;IIIIIILkotlin/jvm/functions/Function1;Lt7/a;)V", "enabled", "Le7/E;", "m", "(Ljava/lang/Boolean;)V", "textId", "g", "(I)V", "text", "h", "(Ljava/lang/CharSequence;)V", "Landroid/view/View$OnClickListener;", "listener", "c", "(Landroid/view/View$OnClickListener;)V", "colorRes", "j", "colorAttr", "k", "visibility", "l", "backgroundRes", "b", "minHeight", "e", "minWidth", "f", "allCaps", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", DateTokenConverter.CONVERTER_KEY, "()V", "a", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "I", "Ljava/lang/CharSequence;", "Landroid/content/res/ColorStateList;", "F", "Z", "Landroid/graphics/drawable/Drawable;", "n", "o", "p", "q", "r", "Lt7/a;", "s", "Landroid/widget/Button;", "button", "t", "Ljava/lang/Boolean;", "buttonViewCustomEnabled", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ButtonWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int buttonId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CharSequence buttonText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ColorStateList buttonTextColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float buttonTextSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean buttonTextAllCaps;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int buttonTextMarginStart;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int buttonTextMarginTop;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int buttonTextMarginEnd;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int buttonTextMarginBottom;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Drawable buttonBackground;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int buttonMinWidth;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int buttonMinHeight;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int buttonTextPaddingStart;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int buttonTextPaddingTop;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int buttonTextPaddingEnd;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int buttonTextPaddingBottom;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean buttonViewCustomEnabled;

    public ButtonWrapper(Context context, @IdRes int i10, CharSequence charSequence, ColorStateList colorStateList, @Px float f10, boolean z9, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, Drawable drawable, @Px int i15, @Px int i16, @DimenRes int i17, @DimenRes int i18, @DimenRes int i19, @DimenRes int i20, Function1<? super Integer, ? extends Button> findButtonViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(findButtonViewById, "findButtonViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.context = context;
        this.buttonId = i10;
        this.buttonText = charSequence;
        this.buttonTextColor = colorStateList;
        this.buttonTextSize = f10;
        this.buttonTextAllCaps = z9;
        this.buttonTextMarginStart = i11;
        this.buttonTextMarginTop = i12;
        this.buttonTextMarginEnd = i13;
        this.buttonTextMarginBottom = i14;
        this.buttonBackground = drawable;
        this.buttonMinWidth = i15;
        this.buttonMinHeight = i16;
        this.buttonTextPaddingStart = i17;
        this.buttonTextPaddingTop = i18;
        this.buttonTextPaddingEnd = i19;
        this.buttonTextPaddingBottom = i20;
        this.getParentEnabled = getParentEnabled;
        m37953a(findButtonViewById);
    }

    /* JADX INFO: renamed from: a */
    public final void m37953a(Function1<? super Integer, ? extends Button> findButtonViewById) {
        Button buttonInvoke = findButtonViewById.invoke(Integer.valueOf(this.buttonId));
        if (buttonInvoke != null) {
            FontStyleExtensions.m12997b(buttonInvoke, 0, this.buttonTextColor, this.buttonTextSize, this.buttonTextAllCaps, 1, null);
            ApplyConfigExtensions.m12975d(buttonInvoke, this.buttonTextMarginStart, this.buttonTextMarginTop, this.buttonTextMarginEnd, this.buttonTextMarginBottom, this.buttonTextPaddingStart, this.buttonTextPaddingTop, this.buttonTextPaddingEnd, this.buttonTextPaddingBottom);
            buttonInvoke.setBackground(this.buttonBackground);
            Context context = buttonInvoke.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            buttonInvoke.setMinWidth(DimensionExtensions.m40374c(context, this.buttonMinWidth, buttonInvoke.getMinWidth()));
            Context context2 = buttonInvoke.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            buttonInvoke.setMinHeight(DimensionExtensions.m40374c(context2, this.buttonMinHeight, buttonInvoke.getMinHeight()));
            CharSequence charSequence = this.buttonText;
            if (charSequence == null) {
                buttonInvoke.setVisibility(8);
            } else {
                buttonInvoke.setText(charSequence);
            }
        } else {
            buttonInvoke = null;
        }
        this.button = buttonInvoke;
    }

    /* JADX INFO: renamed from: b */
    public final void m37954b(@DrawableRes int backgroundRes) {
        Button button = this.button;
        if (button != null) {
            button.setBackgroundResource(backgroundRes);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m37955c(View.OnClickListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        Button button = this.button;
        if (button != null) {
            button.setOnClickListener(listener);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m37956d() {
        Button button = this.button;
        if (button != null) {
            button.setFocusable(true);
        }
        Button button2 = this.button;
        if (button2 == null) {
            return;
        }
        button2.setFocusableInTouchMode(false);
    }

    /* JADX INFO: renamed from: e */
    public final void m37957e(@DimenRes int minHeight) {
        Button button = this.button;
        if (button == null) {
            return;
        }
        button.setMinHeight(DimensionExtensions.m40374c(this.context, minHeight, 0));
    }

    /* JADX INFO: renamed from: f */
    public final void m37958f(@DimenRes int minWidth) {
        Button button = this.button;
        if (button == null) {
            return;
        }
        button.setMinWidth(DimensionExtensions.m40374c(this.context, minWidth, 0));
    }

    /* JADX INFO: renamed from: g */
    public final void m37959g(@StringRes int textId) {
        Button button = this.button;
        if (button != null) {
            button.setText(textId);
        }
        Button button2 = this.button;
        if (button2 == null) {
            return;
        }
        button2.setVisibility(0);
    }

    /* JADX INFO: renamed from: h */
    public final void m37960h(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        Button button = this.button;
        if (button != null) {
            button.setText(text);
        }
        Button button2 = this.button;
        if (button2 == null) {
            return;
        }
        button2.setVisibility(0);
    }

    /* JADX INFO: renamed from: i */
    public final void m37961i(boolean allCaps) {
        Button button = this.button;
        if (button == null) {
            return;
        }
        button.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: j */
    public final void m37962j(@ColorRes int colorRes) {
        ColorStateList colorStateList = this.context.getColorStateList(colorRes);
        this.buttonTextColor = colorStateList;
        Button button = this.button;
        if (button != null) {
            button.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m37963k(@AttrRes int colorAttr) {
        ColorStateList colorStateListM40368a = ColorStateListExtensions.m40368a(this.context, colorAttr);
        this.buttonTextColor = colorStateListM40368a;
        Button button = this.button;
        if (button != null) {
            button.setTextColor(colorStateListM40368a);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m37964l(int visibility) {
        Button button = this.button;
        if (button == null) {
            return;
        }
        button.setVisibility(visibility);
    }

    /* JADX INFO: renamed from: m */
    public final void m37965m(Boolean enabled) {
        this.buttonViewCustomEnabled = enabled;
        Button button = this.button;
        if (button == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        button.setEnabled(enabled.booleanValue());
    }
}
