package p035D4;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.ToggleButton;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputLayout;
import p225W4.ViewGroupExtensions;
import p323e7.Unit;
import p354h5.Animation;
import p363i3.C8498e;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D4.m, reason: use source file name */
/* JADX INFO: compiled from: DialogProgressAnimation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001b\u0010\u0019\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0017*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u001a\u0010+\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b&\u0010*¨\u0006,"}, m34209d2 = {"LD4/m;", "LD4/j;", "Landroid/view/ViewGroup;", "rootView", "LD4/o;", "progressBarSide", "Landroid/widget/Button;", "button", "", "text", "progressText", "", TypedValues.Custom.S_COLOR, "LD4/n;", "disableStrategy", "<init>", "(Landroid/view/ViewGroup;LD4/o;Landroid/widget/Button;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILD4/n;)V", "Le7/E;", "start", "()V", "stop", "h", "g", "", "enabled", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;Z)V", "Landroid/view/View;", "f", "(Landroid/view/View;)Z", "a", "Landroid/view/ViewGroup;", "b", "LD4/o;", "c", "Landroid/widget/Button;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/CharSequence;", "e", "LD4/n;", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", "progressBar", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DialogProgressAnimation2 implements DialogProgressAnimation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ViewGroup rootView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Buttons4 progressBarSide;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Button button;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CharSequence text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CharSequence progressText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final DialogProgressAnimation3 disableStrategy;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ProgressBar progressBar;

    /* JADX INFO: renamed from: D4.m$a */
    /* JADX INFO: compiled from: DialogProgressAnimation.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogProgressAnimation2.this.m1788h();
        }
    }

    /* JADX INFO: renamed from: D4.m$b */
    /* JADX INFO: compiled from: DialogProgressAnimation.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogProgressAnimation2.this.m1787g();
        }
    }

    public DialogProgressAnimation2(ViewGroup rootView, Buttons4 progressBarSide, Button button, CharSequence text, CharSequence charSequence, @ColorInt int i10, DialogProgressAnimation3 disableStrategy) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(progressBarSide, "progressBarSide");
        Intrinsics3.m34267g(button, "button");
        Intrinsics3.m34267g(text, "text");
        Intrinsics3.m34267g(disableStrategy, "disableStrategy");
        this.rootView = rootView;
        this.progressBarSide = progressBarSide;
        this.button = button;
        this.text = text;
        this.progressText = charSequence;
        this.disableStrategy = disableStrategy;
        ProgressBar progressBar = new ProgressBar(rootView.getContext());
        progressBar.setIndeterminateDrawable(ContextCompat.getDrawable(progressBar.getRootView().getContext(), C8498e.f33188g));
        progressBar.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
        progressBar.setAlpha(0.0f);
        progressBar.setVisibility(8);
        this.progressBar = progressBar;
    }

    /* JADX INFO: renamed from: j */
    public static final void m1783j(DialogProgressAnimation2 this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.progressBar.setAlpha(0.0f);
        this$0.progressBar.setVisibility(0);
        Animation.m29558g(this$0.progressBar, false, 0L, 0L, this$0.new a(), 14, null);
        DialogProgressAnimation3 dialogProgressAnimation3 = this$0.disableStrategy;
        if (Intrinsics3.m34262b(dialogProgressAnimation3, DialogProgressAnimation3.b.f1092a)) {
            this$0.m1789i(this$0.rootView, false);
        } else if (Intrinsics3.m34262b(dialogProgressAnimation3, DialogProgressAnimation3.a.f1091a)) {
            ViewGroupExtensions.m13032a(this$0.rootView, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m1784k(DialogProgressAnimation2 this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        Animation.m29561k(this$0.progressBar, false, 0L, 0L, this$0.new b(), 14, null);
        DialogProgressAnimation3 dialogProgressAnimation3 = this$0.disableStrategy;
        if (Intrinsics3.m34262b(dialogProgressAnimation3, DialogProgressAnimation3.b.f1092a)) {
            this$0.m1789i(this$0.rootView, true);
        } else if (Intrinsics3.m34262b(dialogProgressAnimation3, DialogProgressAnimation3.a.f1091a)) {
            ViewGroupExtensions.m13032a(this$0.rootView, true);
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1786f(View view) {
        return (view instanceof Button) || (view instanceof EditText) || (view instanceof CheckBox) || (view instanceof RadioButton) || (view instanceof Switch) || (view instanceof SwitchCompat) || (view instanceof SwitchMaterial) || (view instanceof ToggleButton) || (view instanceof SeekBar) || (view instanceof Spinner) || (view instanceof ImageButton) || (view instanceof TextInputLayout) || (view instanceof ConstructBase);
    }

    /* JADX INFO: renamed from: g */
    public final void m1787g() {
        this.button.setText(this.text);
    }

    /* JADX INFO: renamed from: h */
    public final void m1788h() {
        if (this.progressBarSide == Buttons4.Center) {
            this.button.setText("");
            return;
        }
        Button button = this.button;
        CharSequence charSequence = this.progressText;
        if (charSequence == null) {
            charSequence = this.text;
        }
        button.setText(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public final void m1789i(ViewGroup viewGroup, boolean z9) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            Intrinsics3.m34264d(childAt);
            if (m1786f(childAt)) {
                childAt.setEnabled(z9);
            }
            if (childAt instanceof ViewGroup) {
                m1789i((ViewGroup) childAt, z9);
            }
        }
    }

    @Override // p035D4.DialogProgressAnimation
    public void start() {
        this.rootView.post(new Runnable() { // from class: D4.l
            @Override // java.lang.Runnable
            public final void run() {
                DialogProgressAnimation2.m1783j(this.f1081e);
            }
        });
    }

    @Override // p035D4.DialogProgressAnimation
    public void stop() {
        this.rootView.post(new Runnable() { // from class: D4.k
            @Override // java.lang.Runnable
            public final void run() {
                DialogProgressAnimation2.m1784k(this.f1080e);
            }
        });
    }
}
