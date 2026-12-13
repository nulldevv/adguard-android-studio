package p175T3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.AnyRes;
import androidx.annotation.DimenRes;
import androidx.annotation.IdRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.Commons3;
import com.google.android.material.C4606R;
import p012B2.DimensionExtensions;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T3.a, reason: use source file name */
/* JADX INFO: compiled from: ApplyConfigExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aa\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\b\b\u0003\u0010\t\u001a\u00020\u00012\b\b\u0003\u0010\n\u001a\u00020\u00012\b\b\u0003\u0010\u000b\u001a\u00020\u00012\b\b\u0003\u0010\f\u001a\u00020\u00012\b\b\u0003\u0010\r\u001a\u00020\u00012\b\b\u0003\u0010\u000e\u001a\u00020\u00012\b\b\u0003\u0010\u000f\u001a\u00020\u00012\b\b\u0003\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001am\u0010\u001d\u001a\u00020\u0003*\u00020\u00002\b\b\u0003\u0010\u0013\u001a\u00020\u00012\b\b\u0003\u0010\u0014\u001a\u00020\u00012\b\b\u0003\u0010\u0015\u001a\u00020\u00012\b\b\u0003\u0010\u0016\u001a\u00020\u00012\b\b\u0003\u0010\u0017\u001a\u00020\u00012\b\b\u0003\u0010\u0018\u001a\u00020\u00012\b\b\u0003\u0010\u0019\u001a\u00020\u00012\b\b\u0003\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a5\u0010#\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0001\u0010 \u001a\u00020\u00012\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030!H\u0002¢\u0006\u0004\b#\u0010$\u001a3\u0010%\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030!H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010*\u001a\u00020)2\f\b\u0001\u0010(\u001a\u00020'\"\u00020\u0001H\u0002¢\u0006\u0004\b*\u0010+\u001a-\u0010.\u001a\u00020\u0001*\u00020\u00002\u0006\u0010,\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u0001H\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, m19802d2 = {"Landroid/view/View;", "", "styleId", "Lm6/E;", "f", "(Landroid/view/View;I)V", "Landroid/widget/TextView;", "c", "(Landroid/widget/TextView;I)V", "marginStartId", "marginTopId", "marginEndId", "marginBottomId", "paddingStartId", "paddingTopId", "paddingEndId", "paddingBottomId", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;IIIIIIII)V", "bottomToBottomOf", "topToTopOf", "startToStartOf", "endToEndOf", "bottomToTopOf", "topToBottomOf", "startToEndOf", "endToStartOf", "", "verticalBias", "a", "(Landroid/view/View;IIIIIIIIF)V", "unknownValue", "value", "Lkotlin/Function1;", "setter", "j", "(IILkotlin/jvm/functions/Function1;)V", IntegerTokenConverter.CONVERTER_KEY, "(FFLkotlin/jvm/functions/Function1;)V", "", "ints", "", "g", "([I)Z", "attr", "defaultValue", "h", "(Landroid/view/View;III)I", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ApplyConfigExtensions {

    /* JADX INFO: renamed from: T3.a$a */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(F)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Float, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5456e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6299a(float f9) {
            this.f5456e.verticalBias = f9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f9) {
            m6299a(f9.floatValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$b */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5457e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5457e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6300a(int i9) {
            this.f5457e.bottomToBottom = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6300a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$c */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5458e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5458e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6301a(int i9) {
            this.f5458e.startToStart = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6301a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$d */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5459e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5459e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6302a(int i9) {
            this.f5459e.bottomToTop = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6302a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$e */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5460e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5460e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6303a(int i9) {
            this.f5460e.topToBottom = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6303a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$f */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5461e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5461e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6304a(int i9) {
            this.f5461e.startToEnd = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6304a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$g */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5462e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5462e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6305a(int i9) {
            this.f5462e.endToStart = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6305a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$h */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5463e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5463e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6306a(int i9) {
            this.f5463e.topToTop = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6306a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: T3.a$i */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f5464e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f5464e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m6307a(int i9) {
            this.f5464e.endToEnd = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m6307a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m6289a(View view, @IdRes int i9, @IdRes int i10, @IdRes int i11, @IdRes int i12, @IdRes int i13, @IdRes int i14, @IdRes int i15, @IdRes int i16, float f9) {
        Intrinsics.m19859f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            Commons3.m12037a().warn("Layout params is not 'ConstraintLayout.LayoutParams' during applying Constraint config");
            return;
        }
        m6297i(-1.0f, f9, new a(layoutParams2));
        m6298j(-1, i9, new b(layoutParams2));
        m6298j(-1, i11, new c(layoutParams2));
        m6298j(-1, i13, new d(layoutParams2));
        m6298j(-1, i14, new e(layoutParams2));
        m6298j(-1, i15, new f(layoutParams2));
        m6298j(-1, i16, new g(layoutParams2));
        m6298j(-1, i10, new h(layoutParams2));
        m6298j(-1, i12, new i(layoutParams2));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6290b(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f9, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i9 = -1;
        }
        if ((i17 & 2) != 0) {
            i10 = -1;
        }
        if ((i17 & 4) != 0) {
            i11 = -1;
        }
        if ((i17 & 8) != 0) {
            i12 = -1;
        }
        if ((i17 & 16) != 0) {
            i13 = -1;
        }
        if ((i17 & 32) != 0) {
            i14 = -1;
        }
        if ((i17 & 64) != 0) {
            i15 = -1;
        }
        if ((i17 & 128) != 0) {
            i16 = -1;
        }
        if ((i17 & 256) != 0) {
            f9 = -1.0f;
        }
        m6289a(view, i9, i10, i11, i12, i13, i14, i15, i16, f9);
    }

    /* JADX INFO: renamed from: c */
    public static final void m6291c(TextView textView, @StyleRes int i9) {
        Intrinsics.m19859f(textView, "<this>");
        textView.setLineHeight(m6296h(textView, C4606R.attr.lineHeight, i9, textView.getLineHeight()));
    }

    /* JADX INFO: renamed from: d */
    public static final void m6292d(View view, @DimenRes int i9, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16) {
        Intrinsics.m19859f(view, "<this>");
        if (m6295g(i13, i14, i15, i16)) {
            Context context = view.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            int iM283c = DimensionExtensions.m283c(context, i13, view.getPaddingStart());
            Context context2 = view.getContext();
            Intrinsics.m19858e(context2, "getContext(...)");
            int iM283c2 = DimensionExtensions.m283c(context2, i14, view.getPaddingTop());
            Context context3 = view.getContext();
            Intrinsics.m19858e(context3, "getContext(...)");
            int iM283c3 = DimensionExtensions.m283c(context3, i15, view.getPaddingEnd());
            Context context4 = view.getContext();
            Intrinsics.m19858e(context4, "getContext(...)");
            view.setPaddingRelative(iM283c, iM283c2, iM283c3, DimensionExtensions.m283c(context4, i16, view.getPaddingBottom()));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            Commons3.m12037a().warn("Layout params is not 'ViewGroup.MarginLayoutParams' during applying of margin padding config");
            return;
        }
        if (i9 != 0) {
            Context context5 = view.getContext();
            Intrinsics.m19858e(context5, "getContext(...)");
            marginLayoutParams.setMarginStart(DimensionExtensions.m283c(context5, i9, marginLayoutParams.getMarginStart()));
        }
        if (i11 != 0) {
            Context context6 = view.getContext();
            Intrinsics.m19858e(context6, "getContext(...)");
            marginLayoutParams.setMarginEnd(DimensionExtensions.m283c(context6, i11, marginLayoutParams.getMarginEnd()));
        }
        if (m6295g(i10, i12, i9, i11)) {
            Context context7 = view.getContext();
            Intrinsics.m19858e(context7, "getContext(...)");
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int iM283c4 = DimensionExtensions.m283c(context7, i9, marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0);
            Context context8 = view.getContext();
            Intrinsics.m19858e(context8, "getContext(...)");
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int iM283c5 = DimensionExtensions.m283c(context8, i10, marginLayoutParams3 != null ? marginLayoutParams3.topMargin : 0);
            Context context9 = view.getContext();
            Intrinsics.m19858e(context9, "getContext(...)");
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            int iM283c6 = DimensionExtensions.m283c(context9, i11, marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0);
            Context context10 = view.getContext();
            Intrinsics.m19858e(context10, "getContext(...)");
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            marginLayoutParams.setMargins(iM283c4, iM283c5, iM283c6, DimensionExtensions.m283c(context10, i12, marginLayoutParams5 != null ? marginLayoutParams5.bottomMargin : 0));
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m6293e(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i9 = 0;
        }
        if ((i17 & 2) != 0) {
            i10 = 0;
        }
        if ((i17 & 4) != 0) {
            i11 = 0;
        }
        if ((i17 & 8) != 0) {
            i12 = 0;
        }
        if ((i17 & 16) != 0) {
            i13 = 0;
        }
        if ((i17 & 32) != 0) {
            i14 = 0;
        }
        if ((i17 & 64) != 0) {
            i15 = 0;
        }
        if ((i17 & 128) != 0) {
            i16 = 0;
        }
        m6292d(view, i9, i10, i11, i12, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: f */
    public static final void m6294f(View view, @StyleRes int i9) {
        Intrinsics.m19859f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int iM6296h = m6296h(view, R.attr.layout_marginStart, i9, marginLayoutParams.getMarginStart());
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i10 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
            int iM6296h2 = m6296h(view, R.attr.layout_marginEnd, i9, marginLayoutParams.getMarginEnd());
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            marginLayoutParams.setMargins(iM6296h, i10, iM6296h2, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        }
        view.setPaddingRelative(m6296h(view, R.attr.paddingStart, i9, view.getPaddingStart()), view.getPaddingTop(), m6296h(view, R.attr.paddingEnd, i9, view.getPaddingEnd()), view.getPaddingBottom());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m6295g(@AnyRes int... iArr) {
        for (int i9 : iArr) {
            if (i9 != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final int m6296h(View view, int i9, @StyleRes int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(i10, new int[]{i9});
        Intrinsics.m19858e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: i */
    public static final void m6297i(float f9, float f10, Function1<? super Float, Unit> function1) {
        if (f10 == f9) {
            return;
        }
        function1.invoke(Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: j */
    public static final void m6298j(int i9, @IdRes int i10, Function1<? super Integer, Unit> function1) {
        if (i10 != i9) {
            function1.invoke(Integer.valueOf(i10));
        }
    }
}
