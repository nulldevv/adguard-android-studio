package p073H2;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p225W4.ApplyConfigExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H2.e, reason: use source file name */
/* JADX INFO: compiled from: StackedBarChart2Wrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001f\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f2\b\b\u0001\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010!\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f2\b\b\u0001\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m34209d2 = {"LH2/e;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "barsTopMargin", "minBarWidth", "zeroBarWidth", "startValue", "startColor", "endValue", "endColor", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "<init>", "(Landroid/content/Context;IIIIIIILkotlin/jvm/functions/Function1;)V", "start", "end", "Le7/E;", "g", "(II)V", "", "h", "(JJ)V", "b", "()V", "widthPx", "f", "(Landroid/view/View;I)V", TypedValues.Custom.S_COLOR, DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;I)V", "c", "a", "Landroid/content/Context;", "I", "minBarWidthPx", "zeroBarWidthPx", "Landroid/view/ViewGroup;", "e", "Landroid/view/ViewGroup;", "barsContainer", "Landroid/view/View;", "startBar", "endBar", "divider", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "lastValues", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StackedBarChart2Wrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int barsTopMargin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int minBarWidthPx;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int zeroBarWidthPx;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ViewGroup barsContainer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public View startBar;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public View endBar;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public View divider;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<Long> lastValues;

    public StackedBarChart2Wrapper(Context context, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, int i13, @ColorInt int i14, int i15, @ColorInt int i16, Function1<? super Integer, ? extends View> findViewById) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(findViewById, "findViewById");
        this.context = context;
        this.barsTopMargin = i10;
        this.minBarWidthPx = context.getResources().getDimensionPixelSize(i11);
        this.zeroBarWidthPx = context.getResources().getDimensionPixelSize(i12);
        this.lastValues = Collections4.m28624m();
        m4279d(findViewById, i14);
        m4278c(findViewById, i16);
        this.divider = findViewById.invoke(Integer.valueOf(C7990f.f27816X2));
        View viewInvoke = findViewById.invoke(Integer.valueOf(C7990f.f28026q1));
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = viewInvoke instanceof ViewGroup ? (ViewGroup) viewInvoke : null;
        if (viewGroup2 != null) {
            viewGroup2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: H2.d
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24) {
                    StackedBarChart2Wrapper.m4276e(this.f3090a, view, i17, i18, i19, i20, i21, i22, i23, i24);
                }
            });
            viewGroup = viewGroup2;
        }
        this.barsContainer = viewGroup;
        m4281g(i13, i15);
    }

    /* JADX INFO: renamed from: e */
    public static final void m4276e(StackedBarChart2Wrapper this$0, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m4277b();
    }

    /* JADX INFO: renamed from: b */
    public final void m4277b() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.barsContainer;
        if (viewGroup == null) {
            return;
        }
        List listM28629r = Collections4.m28629r(this.startBar, this.endBar);
        if (listM28629r.size() != this.lastValues.size()) {
            return;
        }
        View view = this.divider;
        int width = ((viewGroup.getWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - ((view == null || (layoutParams = view.getLayoutParams()) == null) ? 0 : layoutParams.width);
        if (width <= 0) {
            return;
        }
        for (Tuples tuples : _Collections.m28210h1(listM28629r, StackedBarWidthCalculator.f3112a.m4293a(this.lastValues, Pixels.m4270b(width), Pixels.m4270b(this.minBarWidthPx), Pixels.m4270b(this.zeroBarWidthPx)))) {
            m4280f((View) tuples.m27664a(), ((Pixels) tuples.m27665b()).getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4278c(Function1<? super Integer, ? extends View> findViewById, @ColorInt int color) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C7990f.f28050s3));
        Drawable drawable = ContextCompat.getDrawable(this.context, C7989e.f27430a);
        if (drawable == null) {
            drawable = null;
        } else if (color != 0) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP));
        }
        viewInvoke.setBackground(drawable);
        ApplyConfigExtensions.m12976e(viewInvoke, 0, this.barsTopMargin, 0, 0, 0, 0, 0, 0, 253, null);
        this.endBar = viewInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final void m4279d(Function1<? super Integer, ? extends View> findViewById, @ColorInt int color) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C7990f.f27789U8));
        Drawable drawable = ContextCompat.getDrawable(this.context, C7989e.f27440c);
        if (drawable == null) {
            drawable = null;
        } else if (color != 0) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP));
        }
        viewInvoke.setBackground(drawable);
        ApplyConfigExtensions.m12976e(viewInvoke, 0, this.barsTopMargin, 0, 0, 0, 0, 0, 0, 253, null);
        this.startBar = viewInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final void m4280f(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.width = i10;
            layoutParams2.weight = 0.0f;
            view.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m4281g(int start, int end) {
        m4282h(start, end);
    }

    /* JADX INFO: renamed from: h */
    public void m4282h(long start, long end) {
        this.lastValues = Collections4.m28627p(Long.valueOf(start), Long.valueOf(end));
        m4277b();
    }
}
