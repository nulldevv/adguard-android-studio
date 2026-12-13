package com.adguard.mobile.multikit.common.p274ui.view.p277tv;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.core.widget.TextViewCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvProgressButton;
import p012B2.ResourceExtensions;
import p284d4.Animation;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6506f;
import p362l2.C6509i;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TvProgressButton.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0017J-\u0010\u0019\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\r*\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010-¨\u0006/"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "enabled", "Lm6/E;", "setEnabled", "(Z)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "k", "()V", "m", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "isEnabled", "h", "(ZZ)V", "Landroid/widget/TextView;", "Landroid/content/res/ColorStateList;", "colorState", "", "intArray", "j", "(Landroid/widget/TextView;Landroid/content/res/ColorStateList;[I)V", "e", "Landroid/widget/FrameLayout;", "progressButton", "Landroid/widget/TextView;", "textView", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/content/res/ColorStateList;", "textColor", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvProgressButton extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FrameLayout progressButton;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final TextView textView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ProgressBar progressBar;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ColorStateList textColor;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton$a */
    /* JADX INFO: compiled from: TvProgressButton.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Landroid/widget/ProgressBar;", "a", "(Landroid/content/res/TypedArray;)Landroid/widget/ProgressBar;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4455a extends Lambda implements Function1<TypedArray, ProgressBar> {
        public C4455a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ProgressBar invoke(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            TvProgressButton.this.progressButton.setMinimumWidth(useStyledAttributes.getDimensionPixelSize(C6509i.f17259S6, 0));
            int resourceId = useStyledAttributes.getResourceId(C6509i.f17235P6, 0);
            if (resourceId != 0) {
                TextViewCompat.setTextAppearance(TvProgressButton.this.textView, resourceId);
            }
            TvProgressButton.this.textView.setText(useStyledAttributes.getText(C6509i.f17251R6));
            TvProgressButton.this.textColor = useStyledAttributes.getColorStateList(C6509i.f17243Q6);
            TvProgressButton.this.textView.setTextColor(TvProgressButton.this.textColor);
            Drawable drawable = useStyledAttributes.getDrawable(C6509i.f17275U6);
            int color = useStyledAttributes.getColor(C6509i.f17267T6, 0);
            ProgressBar progressBar = TvProgressButton.this.progressBar;
            TvProgressButton tvProgressButton = TvProgressButton.this;
            progressBar.setIndeterminateDrawable(drawable);
            progressBar.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            tvProgressButton.progressBar.setAlpha(0.0f);
            progressBar.setVisibility(8);
            return progressBar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvProgressButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: l */
    public static final void m12470l(TvProgressButton this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.setEnabled(false);
        this$0.setClickable(false);
        this$0.progressBar.setAlpha(0.0f);
        this$0.progressBar.setVisibility(0);
        Animation.m14334g(this$0.progressBar, false, 0L, 0L, null, 30, null);
    }

    /* JADX INFO: renamed from: n */
    public static final void m12471n(TvProgressButton this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.setEnabled(true);
        this$0.setClickable(true);
        Animation.m14337k(this$0.progressBar, false, 0L, 0L, null, 30, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m12472h(boolean gainFocus, boolean isEnabled) {
        Integer numValueOf = Integer.valueOf(R.attr.state_focused);
        int[] iArrM21900Y0 = _Collections.m21900Y0(Collections5.m22328p(numValueOf, Integer.valueOf(R.attr.state_enabled)));
        int[] iArrM21900Y1 = _Collections.m21900Y0(Collections5.m22328p(numValueOf, -16842910));
        if (gainFocus && isEnabled) {
            m12474j(this.textView, this.textColor, iArrM21900Y0);
        } else if (gainFocus) {
            m12474j(this.textView, this.textColor, iArrM21900Y1);
        } else {
            this.textView.setTextColor(this.textColor);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12473i(AttributeSet attrs, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) throws Throwable {
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] TvProgressButton = C6509i.f17227O6;
        Intrinsics.m19858e(TvProgressButton, "TvProgressButton");
        ResourceExtensions.m290c(context, attrs, TvProgressButton, defStyleAttr, defStyleRes, new C4455a());
    }

    /* JADX INFO: renamed from: j */
    public final void m12474j(TextView textView, ColorStateList colorStateList, int[] iArr) {
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(iArr, 0)) : null;
        Integer num = (numValueOf == null || numValueOf.intValue() != 0) ? numValueOf : null;
        if (num != null) {
            textView.setTextColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12475k() {
        getRootView().post(new Runnable() { // from class: s4.h
            @Override // java.lang.Runnable
            public final void run() {
                TvProgressButton.m12470l(this.f20213e);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m12476m() {
        getRootView().post(new Runnable() { // from class: s4.g
            @Override // java.lang.Runnable
            public final void run() {
                TvProgressButton.m12471n(this.f20212e);
            }
        });
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        m12472h(gainFocus, isEnabled());
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.progressBar.setEnabled(enabled);
        this.textView.setEnabled(enabled);
    }

    public /* synthetic */ TvProgressButton(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16946a0 : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvProgressButton(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) throws Throwable {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        LayoutInflater.from(context).inflate(C6506f.f17087o, (ViewGroup) this, true);
        View viewFindViewById = getRootView().findViewById(C6505e.f17020P);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        this.progressButton = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(C6505e.f17040f);
        Intrinsics.m19858e(viewFindViewById2, "findViewById(...)");
        this.textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(C6505e.f17018N);
        Intrinsics.m19858e(viewFindViewById3, "findViewById(...)");
        this.progressBar = (ProgressBar) viewFindViewById3;
        m12473i(attributeSet, i9, i10);
    }
}
