package lowered.J5;

/** TextViewExtension.kt (J5.c) */
public final class TextViewExtension {

    /** a(Landroid/widget/TextView;LL5/a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$applyDrawable";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "vectorTextViewParams";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.L5.VectorTextViewParams) arg2).getIconHeight();
                    o1 = "context";
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = ((api.L5.VectorTextViewParams) arg2).getHeightRes();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o3 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    o3 = ((api.android.content.Context) o3).getResources();
                    i0 = ((api.android.content.res.Resources) o3).getDimensionPixelSize(i0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o0 = ((api.L5.VectorTextViewParams) arg2).getSquareSizeRes();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o3 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    o3 = ((api.android.content.Context) o3).getResources();
                    i0 = ((api.android.content.res.Resources) o3).getDimensionPixelSize(i0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 10; continue;
                case 9:
                    o0 = o2;
                case 10:
                    o3 = ((api.L5.VectorTextViewParams) arg2).getIconWidth();
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    o3 = ((api.L5.VectorTextViewParams) arg2).getWidthRes();
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o1);
                    o4 = ((api.android.content.Context) o4).getResources();
                    i3 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i3);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 15; continue;
                case 14:
                    o3 = o2;
                case 15:
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    block = 20; continue;
                case 17:
                    o3 = ((api.L5.VectorTextViewParams) arg2).getSquareSizeRes();
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o1);
                    o4 = ((api.android.content.Context) o4).getResources();
                    i3 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i3);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 20; continue;
                case 19:
                    o3 = o2;
                case 20:
                    o4 = ((api.L5.VectorTextViewParams) arg2).getDrawableStart();
                    if (o4 == null) { block = 22; continue; }
                case 21:
                    block = 25; continue;
                case 22:
                    o4 = ((api.L5.VectorTextViewParams) arg2).getDrawableStartRes();
                    if (o4 == null) { block = 24; continue; }
                case 23:
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = ((api.android.view.View) arg1).getContext();
                    o4 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o5, i4);
                    block = 25; continue;
                case 24:
                    o4 = o2;
                case 25:
                    if (o4 == null) { block = 28; continue; }
                case 26:
                    o5 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o1);
                    o4 = api.J5.DrawableExtension.a(o4, o5, o3, o0);
                    if (o4 == null) { block = 28; continue; }
                case 27:
                    o5 = ((api.L5.VectorTextViewParams) arg2).getTintColor();
                    o4 = api.J5.DrawableExtension.b(o4, o5);
                    block = 29; continue;
                case 28:
                    o4 = o2;
                case 29:
                    o5 = ((api.L5.VectorTextViewParams) arg2).getDrawableEnd();
                    if (o5 == null) { block = 31; continue; }
                case 30:
                    block = 34; continue;
                case 31:
                    o5 = ((api.L5.VectorTextViewParams) arg2).getDrawableEndRes();
                    if (o5 == null) { block = 33; continue; }
                case 32:
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o6 = ((api.android.view.View) arg1).getContext();
                    o5 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o6, i5);
                    block = 34; continue;
                case 33:
                    o5 = o2;
                case 34:
                    if (o5 == null) { block = 37; continue; }
                case 35:
                    o6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o1);
                    o5 = api.J5.DrawableExtension.a(o5, o6, o3, o0);
                    if (o5 == null) { block = 37; continue; }
                case 36:
                    o6 = ((api.L5.VectorTextViewParams) arg2).getTintColor();
                    o5 = api.J5.DrawableExtension.b(o5, o6);
                    block = 38; continue;
                case 37:
                    o5 = o2;
                case 38:
                    o6 = ((api.L5.VectorTextViewParams) arg2).getDrawableBottom();
                    if (o6 == null) { block = 40; continue; }
                case 39:
                    block = 43; continue;
                case 40:
                    o6 = ((api.L5.VectorTextViewParams) arg2).getDrawableBottomRes();
                    if (o6 == null) { block = 42; continue; }
                case 41:
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o7 = ((api.android.view.View) arg1).getContext();
                    o6 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o7, i6);
                    block = 43; continue;
                case 42:
                    o6 = o2;
                case 43:
                    if (o6 == null) { block = 46; continue; }
                case 44:
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o1);
                    o6 = api.J5.DrawableExtension.a(o6, o7, o3, o0);
                    if (o6 == null) { block = 46; continue; }
                case 45:
                    o7 = ((api.L5.VectorTextViewParams) arg2).getTintColor();
                    o6 = api.J5.DrawableExtension.b(o6, o7);
                    block = 47; continue;
                case 46:
                    o6 = o2;
                case 47:
                    o7 = ((api.L5.VectorTextViewParams) arg2).getDrawableTop();
                    if (o7 == null) { block = 49; continue; }
                case 48:
                    block = 52; continue;
                case 49:
                    o7 = ((api.L5.VectorTextViewParams) arg2).getDrawableTopRes();
                    if (o7 == null) { block = 51; continue; }
                case 50:
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o8 = ((api.android.view.View) arg1).getContext();
                    o7 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o8, i7);
                    block = 52; continue;
                case 51:
                    o7 = o2;
                case 52:
                    if (o7 == null) { block = 55; continue; }
                case 53:
                    o8 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o1);
                    o0 = api.J5.DrawableExtension.a(o7, o8, o3, o0);
                    if (o0 == null) { block = 55; continue; }
                case 54:
                    o2 = ((api.L5.VectorTextViewParams) arg2).getTintColor();
                    o2 = api.J5.DrawableExtension.b(o0, o2);
                case 55:
                    i0 = ((api.L5.VectorTextViewParams) arg2).isRtlLayout();
                    if (i0 == 0) { block = 57; continue; }
                case 56:
                    ((api.android.widget.TextView) arg1).setCompoundDrawablesWithIntrinsicBounds(o5, o2, o4, o6);
                    block = 58; continue;
                case 57:
                    ((api.android.widget.TextView) arg1).setCompoundDrawablesWithIntrinsicBounds(o4, o2, o5, o6);
                case 58:
                    o0 = ((api.L5.VectorTextViewParams) arg2).getCompoundDrawablePadding();
                    if (o0 == null) { block = 60; continue; }
                case 59:
                    iA1 = ((api.java.lang.Number) o0).intValue();
                    ((api.android.widget.TextView) arg1).setCompoundDrawablePadding(iA1);
                    block = 62; continue;
                case 60:
                    arg2 = ((api.L5.VectorTextViewParams) arg2).getCompoundDrawablePaddingRes();
                    if (arg2 == null) { block = 62; continue; }
                case 61:
                    iA1 = ((api.java.lang.Number) arg2).intValue();
                    o0 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = ((api.android.content.Context) o0).getResources();
                    iA1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(iA1);
                    ((api.android.widget.TextView) arg1).setCompoundDrawablePadding(iA1);
                case 62:
                    return;
            }
        }
    }
}
