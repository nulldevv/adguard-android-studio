package com.adguard.mobile.multikit.common.p274ui.extension;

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
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import p012B2.ColorExtensions;
import p012B2.DimensionExtensions;
import p444t4.Countable;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.AdaptedFunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.p, reason: use source file name */
/* JADX INFO: compiled from: TypedArrayExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00012\b\b\u0003\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u0010*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00028\u00002\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001a\u001a\u00020\u0017*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"Landroid/content/res/TypedArray;", "", "index", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "attribute", "a", "(Landroid/content/res/TypedArray;ILandroid/content/Context;I)I", "defAttrRes", "defDimenId", "", "b", "(Landroid/content/res/TypedArray;ILandroid/content/Context;II)F", "Landroid/graphics/drawable/Drawable;", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;", "Lt4/e;", "T", "default", "Lkotlin/Function1;", "ofOrNull", "g", "(Landroid/content/res/TypedArray;ILt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "f", "(Landroid/content/res/TypedArray;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "e", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TypedArrayExtensions {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.p$a */
    /* JADX INFO: compiled from: TypedArrayExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "code", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "a", "(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Integer, Ellipsize> {

        /* JADX INFO: renamed from: e */
        public static final a f10951e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Ellipsize m12080a(int i9) {
            Ellipsize ellipsize = (Ellipsize) Countable.a.ofOrNull$default(Ellipsize.INSTANCE, i9, null, 2, null);
            return ellipsize == null ? Ellipsize.None : ellipsize;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Ellipsize invoke(Integer num) {
            return m12080a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.p$b */
    /* JADX INFO: compiled from: TypedArrayExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends AdaptedFunctionReference implements Function1<Integer, Ellipsize> {
        public b(Object obj) {
            super(1, obj, Ellipsize.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
        }

        /* JADX INFO: renamed from: a */
        public final Ellipsize m12081a(int i9) {
            return (Ellipsize) Countable.a.ofOrNull$default((Ellipsize.Companion) this.f16752e, i9, null, 2, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Ellipsize invoke(Integer num) {
            return m12081a(num.intValue());
        }
    }

    @ColorInt
    /* JADX INFO: renamed from: a */
    public static final int m12073a(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i9, Context context, @AttrRes int i10) {
        Intrinsics.m19859f(typedArray, "<this>");
        Intrinsics.m19859f(context, "context");
        int color = typedArray.getColor(i9, 0);
        if (color != 0) {
            return color;
        }
        if (i10 != 0) {
            return ColorExtensions.m275a(context, i10);
        }
        return 0;
    }

    @Px
    /* JADX INFO: renamed from: b */
    public static final float m12074b(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i9, Context context, @AttrRes int i10, @DimenRes int i11) {
        Intrinsics.m19859f(typedArray, "<this>");
        Intrinsics.m19859f(context, "context");
        try {
            int resourceId = typedArray.getResourceId(i9, 0);
            float fM282b = resourceId == 0 ? DimensionExtensions.m282b(context, i10) : DimensionExtensions.m281a(context, resourceId);
            if (fM282b == 0.0f) {
                fM282b = DimensionExtensions.m281a(context, i11);
            }
            return fM282b;
        } catch (RuntimeException e9) {
            Commons3.m12037a().error("The error occurred while getting a dimension", e9);
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ float m12075c(TypedArray typedArray, int i9, Context context, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m12074b(typedArray, i9, context, i10, i11);
    }

    /* JADX INFO: renamed from: d */
    public static final Drawable m12076d(TypedArray typedArray, @StyleableRes int i9) {
        Intrinsics.m19859f(typedArray, "<this>");
        try {
            return typedArray.getDrawable(i9);
        } catch (RuntimeException e9) {
            Commons3.m12037a().error("The error occurred while getting a drawable by " + i9, e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Ellipsize m12077e(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i9) {
        Intrinsics.m19859f(typedArray, "<this>");
        return (Ellipsize) m12079g(typedArray, i9, Ellipsize.End, a.f10951e);
    }

    /* JADX INFO: renamed from: f */
    public static final Ellipsize m12078f(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i9) {
        Intrinsics.m19859f(typedArray, "<this>");
        return (Ellipsize) m12079g(typedArray, i9, Ellipsize.None, new b(Ellipsize.INSTANCE));
    }

    /* JADX INFO: renamed from: g */
    public static final <T extends Countable> T m12079g(TypedArray typedArray, @IntRange(from = 0) @StyleableRes int i9, T t9, Function1<? super Integer, ? extends T> ofOrNull) {
        Intrinsics.m19859f(typedArray, "<this>");
        Intrinsics.m19859f(t9, "default");
        Intrinsics.m19859f(ofOrNull, "ofOrNull");
        T tInvoke = ofOrNull.invoke(Integer.valueOf(typedArray.getInt(i9, t9.getCode())));
        return tInvoke == null ? t9 : tInvoke;
    }
}
