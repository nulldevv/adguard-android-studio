package com.adguard.mobile.multikit.common.p300ui.extension;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.IntRange;
import androidx.annotation.Px;
import androidx.annotation.StyleableRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import p530x5.Countable;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.o, reason: use source file name */
/* JADX INFO: compiled from: TypedArrayExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00012\b\b\u0003\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u0010*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00028\u00002\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001a\u001a\u00020\u0017*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Landroid/content/res/TypedArray;", "", "index", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "attribute", "a", "(Landroid/content/res/TypedArray;ILandroid/content/Context;I)I", "defAttrRes", "defDimenId", "", "b", "(Landroid/content/res/TypedArray;ILandroid/content/Context;II)F", "Landroid/graphics/drawable/Drawable;", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;", "Lx5/e;", "T", "default", "Lkotlin/Function1;", "ofOrNull", "g", "(Landroid/content/res/TypedArray;ILx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "f", "(Landroid/content/res/TypedArray;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "e", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class TypedArrayExtensions {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.o$a */
    /* JADX INFO: compiled from: TypedArrayExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "code", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "a", "(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Integer, Ellipsize> {

        /* JADX INFO: renamed from: e */
        public static final a f25269e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Ellipsize m24015a(int i10) {
            Ellipsize ellipsize = (Ellipsize) Countable.a.ofOrNull$default(Ellipsize.INSTANCE, i10, null, 2, null);
            return ellipsize == null ? Ellipsize.None : ellipsize;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Ellipsize invoke(Integer num) {
            return m24015a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.o$b */
    /* JADX INFO: compiled from: TypedArrayExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends AdaptedFunctionReference implements Function1<Integer, Ellipsize> {
        public b(Object obj) {
            super(1, obj, Ellipsize.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
        }

        /* JADX INFO: renamed from: a */
        public final Ellipsize m24016a(int i10) {
            return (Ellipsize) Countable.a.ofOrNull$default((Ellipsize.Companion) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Ellipsize invoke(Integer num) {
            return m24016a(num.intValue());
        }
    }

    @ColorInt
    /* JADX INFO: renamed from: a */
    public static final int m24008a(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i10, Context context, @AttrRes int i11) {
        Intrinsics3.m34267g(typedArray, "<this>");
        Intrinsics3.m34267g(context, "context");
        int color = typedArray.getColor(i10, 0);
        if (color != 0) {
            return color;
        }
        if (i11 != 0) {
            return ColorExtensions.m40365a(context, i11);
        }
        return 0;
    }

    @Px
    /* JADX INFO: renamed from: b */
    public static final float m24009b(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i10, Context context, @AttrRes int i11, @DimenRes int i12) {
        Intrinsics3.m34267g(typedArray, "<this>");
        Intrinsics3.m34267g(context, "context");
        try {
            int resourceId = typedArray.getResourceId(i10, 0);
            float fM40373b = resourceId == 0 ? DimensionExtensions.m40373b(context, i11) : DimensionExtensions.m40372a(context, resourceId);
            if (fM40373b == 0.0f) {
                fM40373b = DimensionExtensions.m40372a(context, i12);
            }
            return fM40373b;
        } catch (RuntimeException e10) {
            Commons.m23975a().error("The error occurred while getting a dimension", e10);
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ float m24010c(TypedArray typedArray, int i10, Context context, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return m24009b(typedArray, i10, context, i11, i12);
    }

    /* JADX INFO: renamed from: d */
    public static final Drawable m24011d(TypedArray typedArray, @StyleableRes int i10) {
        Intrinsics3.m34267g(typedArray, "<this>");
        try {
            return typedArray.getDrawable(i10);
        } catch (RuntimeException e10) {
            Commons.m23975a().error("The error occurred while getting a drawable by " + i10, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Ellipsize m24012e(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i10) {
        Intrinsics3.m34267g(typedArray, "<this>");
        return (Ellipsize) m24014g(typedArray, i10, Ellipsize.End, a.f25269e);
    }

    /* JADX INFO: renamed from: f */
    public static final Ellipsize m24013f(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i10) {
        Intrinsics3.m34267g(typedArray, "<this>");
        return (Ellipsize) m24014g(typedArray, i10, Ellipsize.None, new b(Ellipsize.INSTANCE));
    }

    /* JADX INFO: renamed from: g */
    public static final <T extends Countable> T m24014g(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i10, T t10, Function1<? super Integer, ? extends T> ofOrNull) {
        Intrinsics3.m34267g(typedArray, "<this>");
        Intrinsics3.m34267g(t10, "default");
        Intrinsics3.m34267g(ofOrNull, "ofOrNull");
        T tInvoke = ofOrNull.invoke(Integer.valueOf(typedArray.getInt(i10, t10.getCode())));
        return tInvoke == null ? t10 : tInvoke;
    }
}
