package p374m4;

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
import p012B2.ResourceExtensions;
import p175T3.ListenerExtensions;
import p175T3.VisibilityExtensions;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m4.d, reason: use source file name */
/* JADX INFO: compiled from: ProgressWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000bB1\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, m19802d2 = {"Lm4/d;", "", "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "progressColor", "backgroundColor", "<init>", "(Lkotlin/jvm/functions/Function1;II)V", "Lm6/E;", "a", "(Lkotlin/jvm/functions/Function1;)V", "value", "b", "(I)V", TypedValues.Custom.S_COLOR, DateTokenConverter.CONVERTER_KEY, "c", "I", "Landroid/view/View;", "getProgressbar", "()Landroid/view/View;", "setProgressbar", "(Landroid/view/View;)V", "progressbar", "getProgressbarBackground", "setProgressbarBackground", "progressbarBackground", "e", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: m4.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProgressWrapper.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lm4/d$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lm4/d;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;)Lm4/d;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: m4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProgressWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm4/d;", "a", "(Landroid/content/res/TypedArray;)Lm4/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7835a extends Lambda implements Function1<TypedArray, ProgressWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, View> f18384e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7835a(Function1<? super Integer, ? extends View> function1) {
                super(1);
                this.f18384e = function1;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProgressWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new ProgressWrapper(this.f18384e, useStyledAttributes.getResourceId(C6509i.f17392j4, 0), useStyledAttributes.getResourceId(C6509i.f17384i4, 0));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ProgressWrapper m21446a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            int[] Progress = C6509i.f17376h4;
            Intrinsics.m19858e(Progress, "Progress");
            return (ProgressWrapper) ResourceExtensions.m290c(context, set, Progress, defStyleAttr, defStyleRes, new C7835a(findViewById));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: m4.d$b */
    /* JADX INFO: compiled from: ProgressWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f18385e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(1);
            this.f18385e = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21448a(View it) {
            Intrinsics.m19859f(it, "it");
            this.f18385e.setVisibility(4);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21448a(view);
            return Unit.f18551a;
        }
    }

    public ProgressWrapper(Function1<? super Integer, ? extends View> findViewById, @ColorRes int i9, @ColorRes int i10) {
        Intrinsics.m19859f(findViewById, "findViewById");
        this.progressColor = i9;
        this.backgroundColor = i10;
        m21442a(findViewById);
    }

    /* JADX INFO: renamed from: a */
    public final void m21442a(Function1<? super Integer, ? extends View> findViewById) {
        Intrinsics.m19859f(findViewById, "findViewById");
        View viewInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17018N));
        View view = null;
        if (viewInvoke != null) {
            viewInvoke.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(viewInvoke.getContext(), this.progressColor)));
            ListenerExtensions.m6314b(viewInvoke, new b(viewInvoke));
        } else {
            viewInvoke = null;
        }
        this.progressbar = viewInvoke;
        View viewInvoke2 = findViewById.invoke(Integer.valueOf(C6505e.f17019O));
        if (viewInvoke2 != null) {
            viewInvoke2.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(viewInvoke2.getContext(), this.backgroundColor)));
            view = viewInvoke2;
        }
        this.progressbarBackground = view;
    }

    /* JADX INFO: renamed from: b */
    public void m21443b(int value) {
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
            VisibilityExtensions.m6346c(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21444c(int color) {
        View view = this.progressbarBackground;
        if (view == null) {
            return;
        }
        view.setBackgroundTintList(ColorStateList.valueOf(color));
    }

    /* JADX INFO: renamed from: d */
    public void m21445d(int color) {
        View view = this.progressbar;
        if (view == null) {
            return;
        }
        view.setBackgroundTintList(ColorStateList.valueOf(color));
    }
}
