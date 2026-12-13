package p464r5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p225W4.ListenerExtensions;
import p225W4.VisibilityExtensions;
import p323e7.Unit;
import p363i3.C8499f;
import p363i3.C8503j;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: r5.b, reason: use source file name */
/* JADX INFO: compiled from: ProgressWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000bB1\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, m34209d2 = {"Lr5/b;", "", "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "progressColor", "backgroundColor", "<init>", "(Lkotlin/jvm/functions/Function1;II)V", "Le7/E;", "a", "(Lkotlin/jvm/functions/Function1;)V", "value", "b", "(I)V", TypedValues.Custom.S_COLOR, DateTokenConverter.CONVERTER_KEY, "c", "I", "Landroid/view/View;", "getProgressbar", "()Landroid/view/View;", "setProgressbar", "(Landroid/view/View;)V", "progressbar", "getProgressbarBackground", "setProgressbarBackground", "progressbarBackground", "e", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProgressWrapper {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int progressColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int backgroundColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public View progressbar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View progressbarBackground;

    /* JADX INFO: renamed from: r5.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProgressWrapper.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lr5/b$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lr5/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;)Lr5/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: r5.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProgressWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lr5/b;", "a", "(Landroid/content/res/TypedArray;)Lr5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11679a extends Lambda implements Function1<TypedArray, ProgressWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, View> f39579e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11679a(Function1<? super Integer, ? extends View> function1) {
                super(1);
                this.f39579e = function1;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProgressWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new ProgressWrapper(this.f39579e, useStyledAttributes.getResourceId(C8503j.f33677w4, 0), useStyledAttributes.getResourceId(C8503j.f33670v4, 0));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ProgressWrapper m37770a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            int[] Progress = C8503j.f33663u4;
            Intrinsics3.m34266f(Progress, "Progress");
            return (ProgressWrapper) ResourceExtensions.m40385d(context, set, Progress, defStyleAttr, defStyleRes, new C11679a(findViewById));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: r5.b$b */
    /* JADX INFO: compiled from: ProgressWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f39580e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(1);
            this.f39580e = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m37772a(View it) {
            Intrinsics3.m34267g(it, "it");
            this.f39580e.setVisibility(4);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m37772a(view);
            return Unit.f31232a;
        }
    }

    public ProgressWrapper(Function1<? super Integer, ? extends View> findViewById, @ColorRes int i10, @ColorRes int i11) {
        Intrinsics3.m34267g(findViewById, "findViewById");
        this.progressColor = i10;
        this.backgroundColor = i11;
        m37766a(findViewById);
    }

    /* JADX INFO: renamed from: a */
    public final void m37766a(Function1<? super Integer, ? extends View> findViewById) {
        Intrinsics3.m34267g(findViewById, "findViewById");
        View viewInvoke = findViewById.invoke(Integer.valueOf(C8499f.f33201L));
        View view = null;
        if (viewInvoke != null) {
            viewInvoke.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(viewInvoke.getContext(), this.progressColor)));
            ListenerExtensions.m13000b(viewInvoke, new b(viewInvoke));
        } else {
            viewInvoke = null;
        }
        this.progressbar = viewInvoke;
        View viewInvoke2 = findViewById.invoke(Integer.valueOf(C8499f.f33202M));
        if (viewInvoke2 != null) {
            viewInvoke2.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(viewInvoke2.getContext(), this.backgroundColor)));
            view = viewInvoke2;
        }
        this.progressbarBackground = view;
    }

    /* JADX INFO: renamed from: b */
    public void m37767b(int value) {
        View view = this.progressbar;
        if (view != null) {
            View view2 = this.progressbarBackground;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = (view2.getWidth() * value) / 100;
                }
                view.setLayoutParams(layoutParams2);
                view.requestLayout();
            }
            VisibilityExtensions.m13036c(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37768c(int color) {
        View view = this.progressbarBackground;
        if (view == null) {
            return;
        }
        view.setBackgroundTintList(ColorStateList.valueOf(color));
    }

    /* JADX INFO: renamed from: d */
    public void m37769d(int color) {
        View view = this.progressbar;
        if (view == null) {
            return;
        }
        view.setBackgroundTintList(ColorStateList.valueOf(color));
    }
}
