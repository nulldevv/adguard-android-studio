package p394o4;

import android.R;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.OneShotPreDrawListener;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.StateListExtensions;
import p016B6.InterfaceC0107a;
import p314g4.ExpandedDrawable;
import p344j4.Toggleable;
import p362l2.C6504d;
import p374m4.C6579c;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.f, reason: use source file name */
/* JADX INFO: compiled from: CompoundButtonWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b/\b'\u0018\u0000*\f\b\u0000\u0010\u0003*\u00020\u0001*\u00020\u00022\u00020\u00042\u00020\u0004B§\u0001\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\u001d2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\u00020\u001d2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0002¢\u0006\u0004\b \u0010\u001fJ\u0013\u0010!\u001a\u00020\u001d*\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\u00020\u001d*\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\"J#\u0010'\u001a\u00020\u001d*\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u00020\u001d*\u00028\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010-J+\u0010/\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00072\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0\u0016H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u001d2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u000107H\u0015¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010-J\u000f\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001dH\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010-J\u0019\u0010A\u001a\u00020\u001d2\b\u0010?\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u001d2\b\u0010C\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u00020\u001d2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u001d\u0010O\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u0007¢\u0006\u0004\bO\u0010PR\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010RR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010RR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\"\u0010\r\u001a\u00020\u00058\u0004@\u0005X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010R\u001a\u0004\bY\u0010T\"\u0004\bZ\u0010HR\"\u0010\u000e\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010R\u001a\u0004\b[\u0010T\"\u0004\b\\\u0010HR\"\u0010\u000f\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u0010R\u001a\u0004\b]\u0010T\"\u0004\b^\u0010HR\"\u0010\u0010\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010R\u001a\u0004\b_\u0010T\"\u0004\b`\u0010HR\"\u0010\u0011\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010R\u001a\u0004\ba\u0010T\"\u0004\bb\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010RR\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010RR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010hR$\u0010l\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010i\u001a\u0004\bU\u0010j\"\u0004\bk\u0010*R\u0018\u0010o\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010pR.\u0010w\u001a\u0004\u0018\u0001012\b\u0010r\u001a\u0004\u0018\u0001018\u0004@EX\u0084\u000e¢\u0006\u0012\n\u0004\b/\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u00104¨\u0006x"}, m19802d2 = {"Lo4/f;", "Landroid/widget/CompoundButton;", "Lj4/e;", "T", "", "", "drawableIdRes", "", "interceptClickEvents", "compoundButtonId", "extendedAreaId", "", "buttonTalkback", "compoundButtonMarginStart", "compoundButtonMarginTop", "compoundButtonMarginEnd", "compoundButtonMarginBottom", "compoundButtonVerticalGravity", "Landroid/graphics/drawable/Drawable;", "compoundButtonDrawable", "compoundButtonTintListId", "rippleDiameterPx", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(IZIILjava/lang/String;IIIIILandroid/graphics/drawable/Drawable;IILkotlin/jvm/functions/Function1;LB6/a;)V", "Lm6/E;", "j", "(Lkotlin/jvm/functions/Function1;)V", "k", "m", "(Landroid/view/View;)V", "x", "anchorView", "Lg4/b;", "rippleBackground", "A", "(Landroid/view/View;Landroid/view/View;Lg4/b;)V", "v", "(Landroid/widget/CompoundButton;)V", "checked", "n", "(Z)V", "onCheckChanged", "y", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "u", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "setOnToggleListener", "(LB6/a;)V", "Landroid/view/View$OnClickListener;", "o", "(Landroid/view/View$OnClickListener;)V", "setChecked", "isChecked", "()Z", "toggle", "()V", "enabled", "t", "p", "(Ljava/lang/Boolean;)V", "text", "s", "(Ljava/lang/String;)V", "resId", "r", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "q", "(Landroid/graphics/ColorFilter;)V", "gainFocus", "isParentEnabled", "h", "(ZZ)V", "e", "I", "getDrawableIdRes", "()I", IntegerTokenConverter.CONVERTER_KEY, "Z", "l", "Ljava/lang/String;", "getCompoundButtonMarginStart", "setCheckedValue", "getCompoundButtonMarginTop", "setCompoundButtonMarginTop", "getCompoundButtonMarginEnd", "setCompoundButtonMarginEnd", "getCompoundButtonMarginBottom", "setCompoundButtonMarginBottom", "getCompoundButtonVerticalGravity", "setCompoundButtonVerticalGravity", "Landroid/graphics/drawable/Drawable;", "getCompoundButtonDrawable", "()Landroid/graphics/drawable/Drawable;", "setCompoundButtonDrawable", "(Landroid/graphics/drawable/Drawable;)V", "LB6/a;", "Landroid/widget/CompoundButton;", "()Landroid/widget/CompoundButton;", "setCompoundButtonView", "compoundButtonView", "w", "Ljava/lang/Boolean;", "compoundButtonCustomEnabled", "Landroid/view/View;", "extendedArea", "<set-?>", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getOnCheckedChangeListener", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setOnCheckedChangeListenerValue", "onCheckedChangeListener", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
@SuppressLint({"ClickableViewAccessibility"})
public abstract class CompoundButtonWrapper<T extends CompoundButton & Toggleable> implements Checkable, Toggleable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int drawableIdRes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean interceptClickEvents;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int compoundButtonId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int extendedAreaId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String buttonTalkback;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int compoundButtonMarginStart;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int compoundButtonMarginTop;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int compoundButtonMarginEnd;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int compoundButtonMarginBottom;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int compoundButtonVerticalGravity;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Drawable compoundButtonDrawable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final int compoundButtonTintListId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int rippleDiameterPx;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public T compoundButtonView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Boolean compoundButtonCustomEnabled;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View extendedArea;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public CompoundButton.OnCheckedChangeListener onCheckedChangeListener;

    /* JADX INFO: renamed from: o4.f$a */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m19802d2 = {"Lm6/E;", "run", "()V", "androidx/core/view/ViewKt$doOnPreDraw$1", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f19025e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompoundButton f19026i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CompoundButtonWrapper f19027j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f19028k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int[] f19029l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int[] f19030m;

        public a(View view, CompoundButton compoundButton, CompoundButtonWrapper compoundButtonWrapper, boolean z9, int[] iArr, int[] iArr2) {
            this.f19025e = view;
            this.f19026i = compoundButton;
            this.f19027j = compoundButtonWrapper;
            this.f19028k = z9;
            this.f19029l = iArr;
            this.f19030m = iArr2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorStateList colorStateList = this.f19026i.getContext().getColorStateList(this.f19027j.compoundButtonTintListId);
            Intrinsics.m19858e(colorStateList, "getColorStateList(...)");
            CompoundButton compoundButton = this.f19026i;
            if (this.f19028k) {
                colorStateList = StateListExtensions.m12058a(colorStateList, this.f19029l, this.f19030m);
            }
            compoundButton.setButtonTintList(colorStateList);
        }
    }

    /* JADX INFO: renamed from: o4.f$b */
    /* JADX INFO: compiled from: CompoundButtonWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"o4/f$b", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Lm6/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CompoundButtonWrapper<T> f19031a;

        public b(CompoundButtonWrapper<T> compoundButtonWrapper) {
            this.f19031a = compoundButtonWrapper;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.m19859f(host, "host");
            Intrinsics.m19859f(info, "info");
            CompoundButton compoundButtonM22564i = this.f19031a.m22564i();
            if (compoundButtonM22564i != null) {
                host = compoundButtonM22564i;
            }
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
    }

    /* JADX INFO: renamed from: o4.f$c */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m19801d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010¸\u0006\u0000"}, m19802d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Lm6/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f19033b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f19034c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ExpandedDrawable f19035d;

        public c(View view, View view2, ExpandedDrawable expandedDrawable) {
            this.f19033b = view;
            this.f19034c = view2;
            this.f19035d = expandedDrawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            CompoundButtonWrapper.this.m22562A(this.f19033b, this.f19034c, this.f19035d);
        }
    }

    public CompoundButtonWrapper(@DrawableRes int i9, boolean z9, @IdRes int i10, @IdRes int i11, String str, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, int i16, Drawable drawable, @ColorRes int i17, int i18, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        Intrinsics.m19859f(findViewById, "findViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
        this.drawableIdRes = i9;
        this.interceptClickEvents = z9;
        this.compoundButtonId = i10;
        this.extendedAreaId = i11;
        this.buttonTalkback = str;
        this.compoundButtonMarginStart = i12;
        this.compoundButtonMarginTop = i13;
        this.compoundButtonMarginEnd = i14;
        this.compoundButtonMarginBottom = i15;
        this.compoundButtonVerticalGravity = i16;
        this.compoundButtonDrawable = drawable;
        this.compoundButtonTintListId = i17;
        this.rippleDiameterPx = i18;
        this.getParentEnabled = getParentEnabled;
        m22565j(findViewById);
        m22566k(findViewById);
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setOnTouchListener(new View.OnTouchListener() { // from class: o4.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CompoundButtonWrapper.m22556e(this.f19003e, view, motionEvent);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0024  */
    /* JADX INFO: renamed from: e */
    public static final boolean m22556e(CompoundButtonWrapper this$0, View view, MotionEvent motionEvent) {
        View view2;
        View view3;
        Intrinsics.m19859f(this$0, "this$0");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            view2 = this$0.extendedArea;
            if (view2 != null) {
                view2.setPressed(true);
            }
        } else if (actionMasked == 1) {
            view3 = this$0.extendedArea;
            if (view3 != null) {
                view3.setPressed(false);
            }
        } else if (actionMasked == 2) {
            view2 = this$0.extendedArea;
            if (view2 != null) {
                view2.setPressed(true);
            }
        } else if (actionMasked == 3) {
            view3 = this$0.extendedArea;
            if (view3 != null) {
                view3.setPressed(false);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static final void m22559l(CompoundButtonWrapper this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        T t9 = this$0.compoundButtonView;
        if (t9 != null) {
            t9.performClick();
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m22560w(CompoundButtonWrapper this$0, CompoundButton buttonView, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(buttonView, "buttonView");
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this$0.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(buttonView, z9);
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m22561z(Function1 onCheckChanged, CompoundButton compoundButton, boolean z9) {
        Intrinsics.m19859f(onCheckChanged, "$onCheckChanged");
        Intrinsics.m19859f(compoundButton, "<anonymous parameter 0>");
        onCheckChanged.invoke(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: A */
    public final void m22562A(View view, View view2, ExpandedDrawable expandedDrawable) {
        Integer numValueOf = Integer.valueOf(this.rippleDiameterPx);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (view.getWidth() <= 0 || view.getHeight() <= 0 || view2.getWidth() <= 0 || view2.getHeight() <= 0) {
                view2.addOnLayoutChangeListener(new c(view, view2, expandedDrawable));
                return;
            }
            int left = (view2.getLeft() - view.getLeft()) + (view2.getWidth() / 2);
            int top = (view2.getTop() - view.getTop()) + (view2.getHeight() / 2);
            int i9 = iIntValue / 2;
            expandedDrawable.m15099a(left - i9, top - i9, left + i9, i9 + top);
            view.drawableHotspotChanged(left, top);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m22563h(boolean gainFocus, boolean isParentEnabled) {
        Boolean bool = this.compoundButtonCustomEnabled;
        if (bool != null) {
            isParentEnabled = bool.booleanValue();
        }
        int[] iArr = {R.attr.state_focused, R.attr.state_checked, isParentEnabled ? 16842910 : -16842910};
        int[] iArr2 = {R.attr.state_focused, -16842912, isParentEnabled ? 16842910 : -16842910};
        CompoundButton compoundButton = this.compoundButtonView;
        if (compoundButton == null || this.compoundButtonTintListId == 0) {
            return;
        }
        OneShotPreDrawListener.add(compoundButton, new a(compoundButton, compoundButton, this, gainFocus, iArr, iArr2));
    }

    /* JADX INFO: renamed from: i */
    public final T m22564i() {
        return this.compoundButtonView;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            return t9.isChecked();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m22565j(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.compoundButtonId));
        T t9 = null;
        CompoundButton compoundButton = viewInvoke instanceof CompoundButton ? (CompoundButton) viewInvoke : null;
        if (compoundButton != null) {
            C6579c.m21440a(compoundButton, this.compoundButtonVerticalGravity, (480 & 2) != 0 ? 0 : this.compoundButtonMarginStart, (480 & 4) != 0 ? 0 : this.compoundButtonMarginEnd, (480 & 8) != 0 ? 0 : this.compoundButtonMarginTop, (480 & 16) != 0 ? 0 : this.compoundButtonMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            m22575v(compoundButton);
            compoundButton.setContentDescription(this.buttonTalkback);
            t9 = (T) compoundButton;
        }
        this.compoundButtonView = t9;
    }

    /* JADX INFO: renamed from: k */
    public final void m22566k(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.extendedAreaId));
        this.extendedArea = viewInvoke;
        if (this.interceptClickEvents) {
            if (viewInvoke != null) {
                viewInvoke.setOnClickListener(new View.OnClickListener() { // from class: o4.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CompoundButtonWrapper.m22559l(this.f19006e, view);
                    }
                });
            }
            View view = this.extendedArea;
            if (view != null) {
                view.setClickable(true);
            }
            View view2 = this.extendedArea;
            if (view2 != null) {
                m22576x(view2);
            }
            View view3 = this.extendedArea;
            if (view3 != null) {
                view3.setContentDescription(this.buttonTalkback);
            }
            View view4 = this.extendedArea;
            if (view4 != null) {
                m22567m(view4);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m22567m(View view) {
        view.setAccessibilityDelegate(new b(this));
    }

    /* JADX INFO: renamed from: n */
    public void m22568n(boolean checked) {
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setOnCheckedChangeListener(null);
            t9.setChecked(checked);
            m22575v(t9);
            Drawable drawable = this.compoundButtonDrawable;
            if (drawable != null) {
                t9.setButtonDrawable(drawable);
            }
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: o */
    public void mo21437o(View.OnClickListener listener) {
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setOnClickListener(listener);
        }
        T t10 = this.compoundButtonView;
        if (t10 == null) {
            return;
        }
        t10.setClickable(true);
    }

    /* JADX INFO: renamed from: p */
    public void m22569p(Boolean enabled) {
        this.compoundButtonCustomEnabled = enabled;
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setEnabled(enabled != null ? enabled.booleanValue() : this.getParentEnabled.invoke().booleanValue());
        }
        View view = this.extendedArea;
        if (view == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        view.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: q */
    public void m22570q(ColorFilter colorFilter) {
        T t9 = this.compoundButtonView;
        Drawable buttonDrawable = t9 != null ? t9.getButtonDrawable() : null;
        if (buttonDrawable == null) {
            return;
        }
        buttonDrawable.setColorFilter(colorFilter);
    }

    /* JADX INFO: renamed from: r */
    public void m22571r(int resId) {
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setContentDescription(t9.getContext().getString(resId));
        }
        View view = this.extendedArea;
        if (view != null) {
            view.setContentDescription(view.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: s */
    public void m22572s(String text) {
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setContentDescription(text);
        }
        View view = this.extendedArea;
        if (view == null) {
            return;
        }
        view.setContentDescription(text);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        T t9 = this.compoundButtonView;
        if (t9 == null) {
            return;
        }
        t9.setChecked(checked);
    }

    @Override // p344j4.Toggleable
    public void setOnToggleListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.setOnToggleListener(listener);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m22573t(boolean enabled) {
        if (this.compoundButtonCustomEnabled == null) {
            T t9 = this.compoundButtonView;
            if (t9 != null) {
                t9.setEnabled(enabled);
            }
            View view = this.extendedArea;
            if (view == null) {
                return;
            }
            view.setEnabled(enabled);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        T t9 = this.compoundButtonView;
        if (t9 != null) {
            t9.toggle();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m22574u(CompoundButton.OnCheckedChangeListener listener) {
        this.onCheckedChangeListener = listener;
    }

    /* JADX INFO: renamed from: v */
    public final void m22575v(T t9) {
        Intrinsics.m19859f(t9, "<this>");
        t9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o4.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                CompoundButtonWrapper.m22560w(this.f19004a, compoundButton, z9);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public final void m22576x(View view) {
        ExpandedDrawable expandedDrawable;
        T t9 = this.compoundButtonView;
        if (t9 == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof ExpandedDrawable) {
            expandedDrawable = (ExpandedDrawable) background;
        } else {
            if (background != null) {
                ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
                if (colorDrawable == null || colorDrawable.getAlpha() != 0) {
                    return;
                }
            }
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), C6504d.f17004g);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            RippleDrawable rippleDrawable = drawableMutate instanceof RippleDrawable ? (RippleDrawable) drawableMutate : null;
            if (rippleDrawable == null) {
                return;
            }
            expandedDrawable = new ExpandedDrawable(rippleDrawable);
            view.setBackground(expandedDrawable);
        }
        m22562A(view, t9, expandedDrawable);
    }

    /* JADX INFO: renamed from: y */
    public void m22577y(boolean checked, final Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics.m19859f(onCheckChanged, "onCheckChanged");
        m22568n(checked);
        m22574u(new CompoundButton.OnCheckedChangeListener() { // from class: o4.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                CompoundButtonWrapper.m22561z(onCheckChanged, compoundButton, z9);
            }
        });
    }
}
