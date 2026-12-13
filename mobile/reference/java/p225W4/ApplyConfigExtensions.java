package p225W4;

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
import com.adguard.mobile.multikit.common.p300ui.extension.Commons;
import com.google.android.material.C7204R;
import p323e7.Unit;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W4.a, reason: use source file name */
/* JADX INFO: compiled from: ApplyConfigExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aa\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\b\b\u0003\u0010\t\u001a\u00020\u00012\b\b\u0003\u0010\n\u001a\u00020\u00012\b\b\u0003\u0010\u000b\u001a\u00020\u00012\b\b\u0003\u0010\f\u001a\u00020\u00012\b\b\u0003\u0010\r\u001a\u00020\u00012\b\b\u0003\u0010\u000e\u001a\u00020\u00012\b\b\u0003\u0010\u000f\u001a\u00020\u00012\b\b\u0003\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001am\u0010\u001d\u001a\u00020\u0003*\u00020\u00002\b\b\u0003\u0010\u0013\u001a\u00020\u00012\b\b\u0003\u0010\u0014\u001a\u00020\u00012\b\b\u0003\u0010\u0015\u001a\u00020\u00012\b\b\u0003\u0010\u0016\u001a\u00020\u00012\b\b\u0003\u0010\u0017\u001a\u00020\u00012\b\b\u0003\u0010\u0018\u001a\u00020\u00012\b\b\u0003\u0010\u0019\u001a\u00020\u00012\b\b\u0003\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a5\u0010#\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0001\u0010 \u001a\u00020\u00012\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030!H\u0002¢\u0006\u0004\b#\u0010$\u001a3\u0010%\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030!H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010*\u001a\u00020)2\f\b\u0001\u0010(\u001a\u00020'\"\u00020\u0001H\u0002¢\u0006\u0004\b*\u0010+\u001a-\u0010.\u001a\u00020\u0001*\u00020\u00002\u0006\u0010,\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u0001H\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, m34209d2 = {"Landroid/view/View;", "", "styleId", "Le7/E;", "f", "(Landroid/view/View;I)V", "Landroid/widget/TextView;", "c", "(Landroid/widget/TextView;I)V", "marginStartId", "marginTopId", "marginEndId", "marginBottomId", "paddingStartId", "paddingTopId", "paddingEndId", "paddingBottomId", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;IIIIIIII)V", "bottomToBottomOf", "topToTopOf", "startToStartOf", "endToEndOf", "bottomToTopOf", "topToBottomOf", "startToEndOf", "endToStartOf", "", "verticalBias", "a", "(Landroid/view/View;IIIIIIIIF)V", "unknownValue", "value", "Lkotlin/Function1;", "setter", "j", "(IILkotlin/jvm/functions/Function1;)V", IntegerTokenConverter.CONVERTER_KEY, "(FFLkotlin/jvm/functions/Function1;)V", "", "ints", "", "g", "([I)Z", "attr", "defaultValue", "h", "(Landroid/view/View;III)I", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ApplyConfigExtensions {

    /* JADX INFO: renamed from: W4.a$a */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(F)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Float, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11711e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11711e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12982a(float f10) {
            this.f11711e.verticalBias = f10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f10) {
            m12982a(f10.floatValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$b */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11712e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11712e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12983a(int i10) {
            this.f11712e.bottomToBottom = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12983a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$c */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11713e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11713e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12984a(int i10) {
            this.f11713e.startToStart = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12984a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$d */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11714e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11714e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12985a(int i10) {
            this.f11714e.bottomToTop = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12985a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$e */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11715e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11715e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12986a(int i10) {
            this.f11715e.topToBottom = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12986a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$f */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11716e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11716e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12987a(int i10) {
            this.f11716e.startToEnd = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12987a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$g */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11717e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11717e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12988a(int i10) {
            this.f11717e.endToStart = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12988a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$h */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11718e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11718e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12989a(int i10) {
            this.f11718e.topToTop = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12989a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W4.a$i */
    /* JADX INFO: compiled from: ApplyConfigExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout.LayoutParams f11719e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ConstraintLayout.LayoutParams layoutParams) {
            super(1);
            this.f11719e = layoutParams;
        }

        /* JADX INFO: renamed from: a */
        public final void m12990a(int i10) {
            this.f11719e.endToEnd = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12990a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m12972a(View view, @IdRes int i10, @IdRes int i11, @IdRes int i12, @IdRes int i13, @IdRes int i14, @IdRes int i15, @IdRes int i16, @IdRes int i17, float f10) {
        Intrinsics3.m34267g(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            Commons.m23975a().warn("Layout params is not 'ConstraintLayout.LayoutParams' during applying Constraint config");
            return;
        }
        m12980i(-1.0f, f10, new a(layoutParams2));
        m12981j(-1, i10, new b(layoutParams2));
        m12981j(-1, i12, new c(layoutParams2));
        m12981j(-1, i14, new d(layoutParams2));
        m12981j(-1, i15, new e(layoutParams2));
        m12981j(-1, i16, new f(layoutParams2));
        m12981j(-1, i17, new g(layoutParams2));
        m12981j(-1, i11, new h(layoutParams2));
        m12981j(-1, i13, new i(layoutParams2));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m12973b(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f10, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i10 = -1;
        }
        if ((i18 & 2) != 0) {
            i11 = -1;
        }
        if ((i18 & 4) != 0) {
            i12 = -1;
        }
        if ((i18 & 8) != 0) {
            i13 = -1;
        }
        if ((i18 & 16) != 0) {
            i14 = -1;
        }
        if ((i18 & 32) != 0) {
            i15 = -1;
        }
        if ((i18 & 64) != 0) {
            i16 = -1;
        }
        if ((i18 & 128) != 0) {
            i17 = -1;
        }
        if ((i18 & 256) != 0) {
            f10 = -1.0f;
        }
        m12972a(view, i10, i11, i12, i13, i14, i15, i16, i17, f10);
    }

    /* JADX INFO: renamed from: c */
    public static final void m12974c(TextView textView, @StyleRes int i10) {
        Intrinsics3.m34267g(textView, "<this>");
        textView.setLineHeight(m12979h(textView, C7204R.attr.lineHeight, i10, textView.getLineHeight()));
    }

    /* JADX INFO: renamed from: d */
    public static final void m12975d(View view, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16, @DimenRes int i17) {
        Intrinsics3.m34267g(view, "<this>");
        if (m12978g(i14, i15, i16, i17)) {
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int iM40374c = DimensionExtensions.m40374c(context, i14, view.getPaddingStart());
            Context context2 = view.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int iM40374c2 = DimensionExtensions.m40374c(context2, i15, view.getPaddingTop());
            Context context3 = view.getContext();
            Intrinsics3.m34266f(context3, "getContext(...)");
            int iM40374c3 = DimensionExtensions.m40374c(context3, i16, view.getPaddingEnd());
            Context context4 = view.getContext();
            Intrinsics3.m34266f(context4, "getContext(...)");
            view.setPaddingRelative(iM40374c, iM40374c2, iM40374c3, DimensionExtensions.m40374c(context4, i17, view.getPaddingBottom()));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            Commons.m23975a().warn("Layout params is not 'ViewGroup.MarginLayoutParams' during applying of margin padding config");
            return;
        }
        if (i10 != 0) {
            Context context5 = view.getContext();
            Intrinsics3.m34266f(context5, "getContext(...)");
            marginLayoutParams.setMarginStart(DimensionExtensions.m40374c(context5, i10, marginLayoutParams.getMarginStart()));
        }
        if (i12 != 0) {
            Context context6 = view.getContext();
            Intrinsics3.m34266f(context6, "getContext(...)");
            marginLayoutParams.setMarginEnd(DimensionExtensions.m40374c(context6, i12, marginLayoutParams.getMarginEnd()));
        }
        if (m12978g(i11, i13, i10, i12)) {
            Context context7 = view.getContext();
            Intrinsics3.m34266f(context7, "getContext(...)");
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int iM40374c4 = DimensionExtensions.m40374c(context7, i10, marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0);
            Context context8 = view.getContext();
            Intrinsics3.m34266f(context8, "getContext(...)");
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int iM40374c5 = DimensionExtensions.m40374c(context8, i11, marginLayoutParams3 != null ? marginLayoutParams3.topMargin : 0);
            Context context9 = view.getContext();
            Intrinsics3.m34266f(context9, "getContext(...)");
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            int iM40374c6 = DimensionExtensions.m40374c(context9, i12, marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0);
            Context context10 = view.getContext();
            Intrinsics3.m34266f(context10, "getContext(...)");
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            marginLayoutParams.setMargins(iM40374c4, iM40374c5, iM40374c6, DimensionExtensions.m40374c(context10, i13, marginLayoutParams5 != null ? marginLayoutParams5.bottomMargin : 0));
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m12976e(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i10 = 0;
        }
        if ((i18 & 2) != 0) {
            i11 = 0;
        }
        if ((i18 & 4) != 0) {
            i12 = 0;
        }
        if ((i18 & 8) != 0) {
            i13 = 0;
        }
        if ((i18 & 16) != 0) {
            i14 = 0;
        }
        if ((i18 & 32) != 0) {
            i15 = 0;
        }
        if ((i18 & 64) != 0) {
            i16 = 0;
        }
        if ((i18 & 128) != 0) {
            i17 = 0;
        }
        m12975d(view, i10, i11, i12, i13, i14, i15, i16, i17);
    }

    /* JADX INFO: renamed from: f */
    public static final void m12977f(View view, @StyleRes int i10) {
        Intrinsics3.m34267g(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int iM12979h = m12979h(view, R.attr.layout_marginStart, i10, marginLayoutParams.getMarginStart());
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i11 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
            int iM12979h2 = m12979h(view, R.attr.layout_marginEnd, i10, marginLayoutParams.getMarginEnd());
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            marginLayoutParams.setMargins(iM12979h, i11, iM12979h2, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        }
        view.setPaddingRelative(m12979h(view, R.attr.paddingStart, i10, view.getPaddingStart()), view.getPaddingTop(), m12979h(view, R.attr.paddingEnd, i10, view.getPaddingEnd()), view.getPaddingBottom());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m12978g(@AnyRes int... iArr) {
        for (int i10 : iArr) {
            if (i10 != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final int m12979h(View view, int i10, @StyleRes int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(i11, new int[]{i10});
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i12);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: i */
    public static final void m12980i(float f10, float f11, Function1<? super Float, Unit> function1) {
        if (f11 == f10) {
            return;
        }
        function1.invoke(Float.valueOf(f11));
    }

    /* JADX INFO: renamed from: j */
    public static final void m12981j(int i10, @IdRes int i11, Function1<? super Integer, Unit> function1) {
        if (i11 != i10) {
            function1.invoke(Integer.valueOf(i11));
        }
    }
}
