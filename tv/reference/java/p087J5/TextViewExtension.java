package p087J5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import p105L5.VectorTextViewParams;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J5.c, reason: use source file name */
/* JADX INFO: compiled from: TextViewExtension.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Landroid/widget/TextView;", "LL5/a;", "vectorTextViewParams", "Lm6/E;", "a", "(Landroid/widget/TextView;LL5/a;)V", "balloon_release"}, m19803k = 2, m19804mv = {1, 4, 2})
public final class TextViewExtension {
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m2947a(TextView applyDrawable, VectorTextViewParams vectorTextViewParams) {
        Drawable drawableM2946b;
        Drawable drawableM2946b2;
        Drawable drawableM2946b3;
        Intrinsics.m19859f(applyDrawable, "$this$applyDrawable");
        Intrinsics.m19859f(vectorTextViewParams, "vectorTextViewParams");
        Integer iconHeight = vectorTextViewParams.getIconHeight();
        Drawable drawableM2946b4 = null;
        if (iconHeight == null) {
            Integer heightRes = vectorTextViewParams.getHeightRes();
            if (heightRes != null) {
                int iIntValue = heightRes.intValue();
                Context context = applyDrawable.getContext();
                Intrinsics.m19858e(context, "context");
                iconHeight = Integer.valueOf(context.getResources().getDimensionPixelSize(iIntValue));
            } else {
                iconHeight = null;
            }
        }
        if (iconHeight == null) {
            Integer squareSizeRes = vectorTextViewParams.getSquareSizeRes();
            if (squareSizeRes != null) {
                int iIntValue2 = squareSizeRes.intValue();
                Context context2 = applyDrawable.getContext();
                Intrinsics.m19858e(context2, "context");
                iconHeight = Integer.valueOf(context2.getResources().getDimensionPixelSize(iIntValue2));
            } else {
                iconHeight = null;
            }
        }
        Integer iconWidth = vectorTextViewParams.getIconWidth();
        if (iconWidth == null) {
            Integer widthRes = vectorTextViewParams.getWidthRes();
            if (widthRes != null) {
                int iIntValue3 = widthRes.intValue();
                Context context3 = applyDrawable.getContext();
                Intrinsics.m19858e(context3, "context");
                iconWidth = Integer.valueOf(context3.getResources().getDimensionPixelSize(iIntValue3));
            } else {
                iconWidth = null;
            }
        }
        if (iconWidth == null) {
            Integer squareSizeRes2 = vectorTextViewParams.getSquareSizeRes();
            if (squareSizeRes2 != null) {
                int iIntValue4 = squareSizeRes2.intValue();
                Context context4 = applyDrawable.getContext();
                Intrinsics.m19858e(context4, "context");
                iconWidth = Integer.valueOf(context4.getResources().getDimensionPixelSize(iIntValue4));
            } else {
                iconWidth = null;
            }
        }
        Drawable drawableStart = vectorTextViewParams.getDrawableStart();
        if (drawableStart == null) {
            Integer drawableStartRes = vectorTextViewParams.getDrawableStartRes();
            if (drawableStartRes != null) {
                drawableStart = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableStartRes.intValue());
            } else {
                drawableStart = null;
            }
        }
        if (drawableStart != null) {
            Context context5 = applyDrawable.getContext();
            Intrinsics.m19858e(context5, "context");
            Drawable drawableM2945a = DrawableExtension.m2945a(drawableStart, context5, iconWidth, iconHeight);
            if (drawableM2945a != null) {
                drawableM2946b = DrawableExtension.m2946b(drawableM2945a, vectorTextViewParams.getTintColor());
            } else {
                drawableM2946b = null;
            }
        } else {
            drawableM2946b = null;
        }
        Drawable drawableEnd = vectorTextViewParams.getDrawableEnd();
        if (drawableEnd == null) {
            Integer drawableEndRes = vectorTextViewParams.getDrawableEndRes();
            if (drawableEndRes != null) {
                drawableEnd = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableEndRes.intValue());
            } else {
                drawableEnd = null;
            }
        }
        if (drawableEnd != null) {
            Context context6 = applyDrawable.getContext();
            Intrinsics.m19858e(context6, "context");
            Drawable drawableM2945a2 = DrawableExtension.m2945a(drawableEnd, context6, iconWidth, iconHeight);
            if (drawableM2945a2 != null) {
                drawableM2946b2 = DrawableExtension.m2946b(drawableM2945a2, vectorTextViewParams.getTintColor());
            } else {
                drawableM2946b2 = null;
            }
        } else {
            drawableM2946b2 = null;
        }
        Drawable drawableBottom = vectorTextViewParams.getDrawableBottom();
        if (drawableBottom == null) {
            Integer drawableBottomRes = vectorTextViewParams.getDrawableBottomRes();
            if (drawableBottomRes != null) {
                drawableBottom = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableBottomRes.intValue());
            } else {
                drawableBottom = null;
            }
        }
        if (drawableBottom != null) {
            Context context7 = applyDrawable.getContext();
            Intrinsics.m19858e(context7, "context");
            Drawable drawableM2945a3 = DrawableExtension.m2945a(drawableBottom, context7, iconWidth, iconHeight);
            if (drawableM2945a3 != null) {
                drawableM2946b3 = DrawableExtension.m2946b(drawableM2945a3, vectorTextViewParams.getTintColor());
            } else {
                drawableM2946b3 = null;
            }
        } else {
            drawableM2946b3 = null;
        }
        Drawable drawableTop = vectorTextViewParams.getDrawableTop();
        if (drawableTop == null) {
            Integer drawableTopRes = vectorTextViewParams.getDrawableTopRes();
            if (drawableTopRes != null) {
                drawableTop = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableTopRes.intValue());
            } else {
                drawableTop = null;
            }
        }
        if (drawableTop != null) {
            Context context8 = applyDrawable.getContext();
            Intrinsics.m19858e(context8, "context");
            Drawable drawableM2945a4 = DrawableExtension.m2945a(drawableTop, context8, iconWidth, iconHeight);
            if (drawableM2945a4 != null) {
                drawableM2946b4 = DrawableExtension.m2946b(drawableM2945a4, vectorTextViewParams.getTintColor());
            }
        }
        if (vectorTextViewParams.getIsRtlLayout()) {
            applyDrawable.setCompoundDrawablesWithIntrinsicBounds(drawableM2946b2, drawableM2946b4, drawableM2946b, drawableM2946b3);
        } else {
            applyDrawable.setCompoundDrawablesWithIntrinsicBounds(drawableM2946b, drawableM2946b4, drawableM2946b2, drawableM2946b3);
        }
        Integer compoundDrawablePadding = vectorTextViewParams.getCompoundDrawablePadding();
        if (compoundDrawablePadding != null) {
            applyDrawable.setCompoundDrawablePadding(compoundDrawablePadding.intValue());
            return;
        }
        Integer compoundDrawablePaddingRes = vectorTextViewParams.getCompoundDrawablePaddingRes();
        if (compoundDrawablePaddingRes != null) {
            int iIntValue5 = compoundDrawablePaddingRes.intValue();
            Context context9 = applyDrawable.getContext();
            Intrinsics.m19858e(context9, "context");
            applyDrawable.setCompoundDrawablePadding(context9.getResources().getDimensionPixelSize(iIntValue5));
        }
    }
}
