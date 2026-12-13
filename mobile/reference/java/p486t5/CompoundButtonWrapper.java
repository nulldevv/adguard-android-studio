package p486t5;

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
import android.widget.CompoundButton;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.OneShotPreDrawListener;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.StateListExtensions;
import p323e7.Unit;
import p363i3.C8498e;
import p387k5.ExpandedDrawable;
import p442p5.Toggleable;
import p464r5.C10075a;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t5.f, reason: use source file name */
/* JADX INFO: compiled from: CompoundButtonWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b0\b'\u0018\u0000*\f\b\u0000\u0010\u0003*\u00020\u0001*\u00020\u00022\u00020\u00042\u00020\u0005B§\u0001\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u001e2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u001e2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b!\u0010 J\u0013\u0010\"\u001a\u00020\u001e*\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\u001e*\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010#J#\u0010(\u001a\u00020\u001e*\u00020\u00182\u0006\u0010%\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u00020\u001e*\u00028\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010.J+\u00100\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\b2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e0\u0017H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u001e2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\u001e2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020\u001e2\b\u00103\u001a\u0004\u0018\u000108H\u0015¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010.J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010.J\u0019\u0010B\u001a\u00020\u001e2\b\u0010@\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010E\u001a\u00020\u001e2\b\u0010D\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010L\u001a\u00020\u001e2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u001d\u0010P\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020\b¢\u0006\u0004\bP\u0010QR\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010SR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010SR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\"\u0010\u000e\u001a\u00020\u00068\u0004@\u0005X\u0084\u000e¢\u0006\u0012\n\u0004\b\"\u0010S\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010IR\"\u0010\u000f\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b9\u0010S\u001a\u0004\b\\\u0010U\"\u0004\b]\u0010IR\"\u0010\u0010\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bB\u0010S\u001a\u0004\b^\u0010U\"\u0004\b_\u0010IR\"\u0010\u0011\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bH\u0010S\u001a\u0004\b`\u0010U\"\u0004\ba\u0010IR\"\u0010\u0012\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u0010S\u001a\u0004\bb\u0010U\"\u0004\bc\u0010IR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010SR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010SR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR$\u0010n\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010k\u001a\u0004\bV\u0010l\"\u0004\bm\u0010+R\u0018\u0010p\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010oR\u0018\u0010s\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR.\u0010y\u001a\u0004\u0018\u0001022\b\u0010t\u001a\u0004\u0018\u0001028\u0004@EX\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u00105¨\u0006z"}, m34209d2 = {"Lt5/f;", "Landroid/widget/CompoundButton;", "Lp5/o;", "T", "Lp5/b;", "", "", "drawableIdRes", "", "interceptClickEvents", "compoundButtonId", "extendedAreaId", "", "buttonTalkback", "compoundButtonMarginStart", "compoundButtonMarginTop", "compoundButtonMarginEnd", "compoundButtonMarginBottom", "compoundButtonVerticalGravity", "Landroid/graphics/drawable/Drawable;", "compoundButtonDrawable", "compoundButtonTintListId", "rippleDiameterPx", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(IZIILjava/lang/String;IIIIILandroid/graphics/drawable/Drawable;IILkotlin/jvm/functions/Function1;Lt7/a;)V", "Le7/E;", "j", "(Lkotlin/jvm/functions/Function1;)V", "k", "m", "(Landroid/view/View;)V", "v", "anchorView", "Lk5/f;", "rippleBackground", "y", "(Landroid/view/View;Landroid/view/View;Lk5/f;)V", "t", "(Landroid/widget/CompoundButton;)V", "checked", "setCheckedQuietly", "(Z)V", "onCheckChanged", "w", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "s", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "setOnToggleListener", "(Lt7/a;)V", "Landroid/view/View$OnClickListener;", "n", "(Landroid/view/View$OnClickListener;)V", "setChecked", "isChecked", "()Z", "toggle", "()V", "enabled", "r", "o", "(Ljava/lang/Boolean;)V", "text", "q", "(Ljava/lang/String;)V", "resId", "p", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setCompoundButtonDrawableColorFilter", "(Landroid/graphics/ColorFilter;)V", "gainFocus", "isParentEnabled", "h", "(ZZ)V", "e", "I", "getDrawableIdRes", "()I", IntegerTokenConverter.CONVERTER_KEY, "Z", "l", "Ljava/lang/String;", "getCompoundButtonMarginStart", "setCheckedValue", "getCompoundButtonMarginTop", "setCompoundButtonMarginTop", "getCompoundButtonMarginEnd", "setCompoundButtonMarginEnd", "getCompoundButtonMarginBottom", "setCompoundButtonMarginBottom", "getCompoundButtonVerticalGravity", "setCompoundButtonVerticalGravity", "Landroid/graphics/drawable/Drawable;", "getCompoundButtonDrawable", "()Landroid/graphics/drawable/Drawable;", "setCompoundButtonDrawable", "(Landroid/graphics/drawable/Drawable;)V", "u", "Lt7/a;", "Landroid/widget/CompoundButton;", "()Landroid/widget/CompoundButton;", "setCompoundButtonView", "compoundButtonView", "Ljava/lang/Boolean;", "compoundButtonCustomEnabled", "x", "Landroid/view/View;", "extendedArea", "<set-?>", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getOnCheckedChangeListener", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setOnCheckedChangeListenerValue", "onCheckedChangeListener", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
@SuppressLint({"ClickableViewAccessibility"})
public abstract class CompoundButtonWrapper<T extends CompoundButton & Toggleable> implements p442p5.CompoundButton {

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
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public T compoundButtonView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Boolean compoundButtonCustomEnabled;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View extendedArea;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public CompoundButton.OnCheckedChangeListener onCheckedChangeListener;

    /* JADX INFO: renamed from: t5.f$a */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"Le7/E;", "run", "()V", "androidx/core/view/ViewKt$doOnPreDraw$1", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f39895e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompoundButton f39896i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CompoundButtonWrapper f39897j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f39898k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int[] f39899l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int[] f39900m;

        public a(View view, CompoundButton compoundButton, CompoundButtonWrapper compoundButtonWrapper, boolean z9, int[] iArr, int[] iArr2) {
            this.f39895e = view;
            this.f39896i = compoundButton;
            this.f39897j = compoundButtonWrapper;
            this.f39898k = z9;
            this.f39899l = iArr;
            this.f39900m = iArr2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorStateList colorStateList = this.f39896i.getContext().getColorStateList(this.f39897j.compoundButtonTintListId);
            Intrinsics3.m34266f(colorStateList, "getColorStateList(...)");
            CompoundButton compoundButton = this.f39896i;
            if (this.f39898k) {
                colorStateList = StateListExtensions.m24007a(colorStateList, this.f39899l, this.f39900m);
            }
            compoundButton.setButtonTintList(colorStateList);
        }
    }

    /* JADX INFO: renamed from: t5.f$b */
    /* JADX INFO: compiled from: CompoundButtonWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"t5/f$b", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CompoundButtonWrapper<T> f39901a;

        public b(CompoundButtonWrapper<T> compoundButtonWrapper) {
            this.f39901a = compoundButtonWrapper;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(info, "info");
            CompoundButton compoundButtonM38107i = this.f39901a.m38107i();
            if (compoundButtonM38107i != null) {
                host = compoundButtonM38107i;
            }
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
    }

    /* JADX INFO: renamed from: t5.f$c */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010¸\u0006\u0000"}, m34209d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Le7/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f39903b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f39904c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ExpandedDrawable f39905d;

        public c(View view, View view2, ExpandedDrawable expandedDrawable) {
            this.f39903b = view;
            this.f39904c = view2;
            this.f39905d = expandedDrawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            CompoundButtonWrapper.this.m38119y(this.f39903b, this.f39904c, this.f39905d);
        }
    }

    public CompoundButtonWrapper(@DrawableRes int i10, boolean z9, @IdRes int i11, @IdRes int i12, String str, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16, int i17, Drawable drawable, @ColorRes int i18, int i19, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(findViewById, "findViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.drawableIdRes = i10;
        this.interceptClickEvents = z9;
        this.compoundButtonId = i11;
        this.extendedAreaId = i12;
        this.buttonTalkback = str;
        this.compoundButtonMarginStart = i13;
        this.compoundButtonMarginTop = i14;
        this.compoundButtonMarginEnd = i15;
        this.compoundButtonMarginBottom = i16;
        this.compoundButtonVerticalGravity = i17;
        this.compoundButtonDrawable = drawable;
        this.compoundButtonTintListId = i18;
        this.rippleDiameterPx = i19;
        this.getParentEnabled = getParentEnabled;
        m38108j(findViewById);
        m38109k(findViewById);
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setOnTouchListener(new View.OnTouchListener() { // from class: t5.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CompoundButtonWrapper.m38099e(this.f39873e, view, motionEvent);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0024  */
    /* JADX INFO: renamed from: e */
    public static final boolean m38099e(CompoundButtonWrapper this$0, View view, MotionEvent motionEvent) {
        View view2;
        View view3;
        Intrinsics3.m34267g(this$0, "this$0");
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
    public static final void m38102l(CompoundButtonWrapper this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        T t10 = this$0.compoundButtonView;
        if (t10 != null) {
            t10.performClick();
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m38103m(View view) {
        view.setAccessibilityDelegate(new b(this));
    }

    /* JADX INFO: renamed from: u */
    public static final void m38104u(CompoundButtonWrapper this$0, CompoundButton buttonView, boolean z9) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(buttonView, "buttonView");
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this$0.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(buttonView, z9);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m38105x(Function1 onCheckChanged, CompoundButton compoundButton, boolean z9) {
        Intrinsics3.m34267g(onCheckChanged, "$onCheckChanged");
        Intrinsics3.m34267g(compoundButton, "<anonymous parameter 0>");
        onCheckChanged.invoke(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: h */
    public final void m38106h(boolean gainFocus, boolean isParentEnabled) {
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
    public final T m38107i() {
        return this.compoundButtonView;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            return t10.isChecked();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m38108j(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.compoundButtonId));
        T t10 = null;
        CompoundButton compoundButton = viewInvoke instanceof CompoundButton ? (CompoundButton) viewInvoke : null;
        if (compoundButton != null) {
            C10075a.m37764a(compoundButton, this.compoundButtonVerticalGravity, (480 & 2) != 0 ? 0 : this.compoundButtonMarginStart, (480 & 4) != 0 ? 0 : this.compoundButtonMarginEnd, (480 & 8) != 0 ? 0 : this.compoundButtonMarginTop, (480 & 16) != 0 ? 0 : this.compoundButtonMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            m38116t(compoundButton);
            compoundButton.setContentDescription(this.buttonTalkback);
            t10 = (T) compoundButton;
        }
        this.compoundButtonView = t10;
    }

    /* JADX INFO: renamed from: k */
    public final void m38109k(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.extendedAreaId));
        this.extendedArea = viewInvoke;
        if (this.interceptClickEvents) {
            if (viewInvoke != null) {
                viewInvoke.setOnClickListener(new View.OnClickListener() { // from class: t5.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CompoundButtonWrapper.m38102l(this.f39876e, view);
                    }
                });
            }
            View view = this.extendedArea;
            if (view != null) {
                view.setClickable(true);
            }
            View view2 = this.extendedArea;
            if (view2 != null) {
                m38117v(view2);
            }
            View view3 = this.extendedArea;
            if (view3 != null) {
                view3.setContentDescription(this.buttonTalkback);
            }
            View view4 = this.extendedArea;
            if (view4 != null) {
                m38103m(view4);
            }
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: n */
    public void mo38110n(View.OnClickListener listener) {
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setOnClickListener(listener);
        }
        T t11 = this.compoundButtonView;
        if (t11 == null) {
            return;
        }
        t11.setClickable(true);
    }

    /* JADX INFO: renamed from: o */
    public void m38111o(Boolean enabled) {
        this.compoundButtonCustomEnabled = enabled;
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setEnabled(enabled != null ? enabled.booleanValue() : this.getParentEnabled.invoke().booleanValue());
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

    /* JADX INFO: renamed from: p */
    public void m38112p(int resId) {
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setContentDescription(t10.getContext().getString(resId));
        }
        View view = this.extendedArea;
        if (view != null) {
            view.setContentDescription(view.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: q */
    public void m38113q(String text) {
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setContentDescription(text);
        }
        View view = this.extendedArea;
        if (view == null) {
            return;
        }
        view.setContentDescription(text);
    }

    /* JADX INFO: renamed from: r */
    public void m38114r(boolean enabled) {
        if (this.compoundButtonCustomEnabled == null) {
            T t10 = this.compoundButtonView;
            if (t10 != null) {
                t10.setEnabled(enabled);
            }
            View view = this.extendedArea;
            if (view == null) {
                return;
            }
            view.setEnabled(enabled);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m38115s(CompoundButton.OnCheckedChangeListener listener) {
        this.onCheckedChangeListener = listener;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        T t10 = this.compoundButtonView;
        if (t10 == null) {
            return;
        }
        t10.setChecked(checked);
    }

    public void setCheckedQuietly(boolean checked) {
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setOnCheckedChangeListener(null);
            t10.setChecked(checked);
            m38116t(t10);
            Drawable drawable = this.compoundButtonDrawable;
            if (drawable != null) {
                t10.setButtonDrawable(drawable);
            }
        }
    }

    @Override // p442p5.CompoundButton
    public void setCompoundButtonDrawableColorFilter(ColorFilter colorFilter) {
        T t10 = this.compoundButtonView;
        Drawable buttonDrawable = t10 != null ? t10.getButtonDrawable() : null;
        if (buttonDrawable == null) {
            return;
        }
        buttonDrawable.setColorFilter(colorFilter);
    }

    @Override // p442p5.Toggleable
    public void setOnToggleListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.setOnToggleListener(listener);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m38116t(T t10) {
        Intrinsics3.m34267g(t10, "<this>");
        t10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t5.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                CompoundButtonWrapper.m38104u(this.f39874a, compoundButton, z9);
            }
        });
    }

    @Override // android.widget.Checkable
    public void toggle() {
        T t10 = this.compoundButtonView;
        if (t10 != null) {
            t10.toggle();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m38117v(View view) {
        ExpandedDrawable expandedDrawable;
        T t10 = this.compoundButtonView;
        if (t10 == null) {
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
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), C8498e.f33189h);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            RippleDrawable rippleDrawable = drawableMutate instanceof RippleDrawable ? (RippleDrawable) drawableMutate : null;
            if (rippleDrawable == null) {
                return;
            }
            expandedDrawable = new ExpandedDrawable(rippleDrawable);
            view.setBackground(expandedDrawable);
        }
        m38119y(view, t10, expandedDrawable);
    }

    /* JADX INFO: renamed from: w */
    public void m38118w(boolean checked, final Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
        setCheckedQuietly(checked);
        m38115s(new CompoundButton.OnCheckedChangeListener() { // from class: t5.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                CompoundButtonWrapper.m38105x(onCheckChanged, compoundButton, z9);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public final void m38119y(View view, View view2, ExpandedDrawable expandedDrawable) {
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
            int i10 = iIntValue / 2;
            expandedDrawable.m33760a(left - i10, top - i10, left + i10, i10 + top);
            view.drawableHotspotChanged(left, top);
        }
    }
}
