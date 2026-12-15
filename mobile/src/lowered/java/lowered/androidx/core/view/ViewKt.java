package lowered.androidx.core.view;

/** View.kt (androidx.core.view.ViewKt) */
public final class ViewKt {

    /** a(Lt7/a;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.core.view.ViewKt.postOnAnimationDelayed$lambda$1(arg1);
        return;
    }

    /** doOnAttach(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void doOnAttach(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.view.ViewKt$doOnAttach$1.$allocate();
                    ((api.androidx.core.view.ViewKt$doOnAttach$1) o0).$init(arg1, arg2);
                    ((api.android.view.View) arg1).addOnAttachStateChangeListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** doOnDetach(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void doOnDetach(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.view.ViewKt$doOnDetach$1.$allocate();
                    ((api.androidx.core.view.ViewKt$doOnDetach$1) o0).$init(arg1, arg2);
                    ((api.android.view.View) arg1).addOnAttachStateChangeListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** doOnLayout(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void doOnLayout(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isLaidOut();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).isLayoutRequested();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.core.view.ViewKt$doOnLayout$$inlined$doOnNextLayout$1.$allocate();
                    ((api.androidx.core.view.ViewKt$doOnLayout$$inlined$doOnNextLayout$1) o0).$init(arg2);
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
                case 4:
                    return;
            }
        }
    }

    /** doOnNextLayout(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void doOnNextLayout(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewKt$doOnNextLayout$1.$allocate();
        ((api.androidx.core.view.ViewKt$doOnNextLayout$1) o0).$init(arg2);
        ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
        return;
    }

    /** doOnPreDraw(Landroid/view/View;Lkotlin/jvm/functions/Function1;)Landroidx/core/view/OneShotPreDrawListener; */
    public static Object doOnPreDraw(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewKt$doOnPreDraw$1.$allocate();
        ((api.androidx.core.view.ViewKt$doOnPreDraw$1) o0).$init(arg2, arg1);
        arg1 = api.androidx.core.view.OneShotPreDrawListener.add(arg1, o0);
        return arg1;
    }

    /** drawToBitmap(Landroid/view/View;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap; */
    public static Object drawToBitmap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isLaidOut();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    i1 = ((api.android.view.View) arg1).getHeight();
                    arg2 = api.android.graphics.Bitmap.createBitmap(i0, i1, arg2);
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init(arg2);
                    i1 = ((api.android.view.View) arg1).getScrollX();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    i2 = ((api.android.view.View) arg1).getScrollY();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    ((api.android.graphics.Canvas) o0).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).draw(o0);
                    return arg2;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "View needs to be laid out before calling drawToBitmap()";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** drawToBitmap$default(Landroid/view/View;Landroid/graphics/Bitmap$Config;ILjava/lang/Object;)Landroid/graphics/Bitmap; */
    public static Object drawToBitmap$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.android.graphics.Bitmap$Config.ARGB_8888;
                case 2:
                    arg1 = api.androidx.core.view.ViewKt.drawToBitmap(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getAllViews(Landroid/view/View;)LM8/h; */
    public static Object getAllViews(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.core.view.ViewKt$allViews$1.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.view.ViewKt$allViews$1) o0).$init(arg1, o1);
        arg1 = api.M8.k.b(o0);
        return arg1;
    }

    /** getAncestors(Landroid/view/View;)LM8/h; */
    public static Object getAncestors(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.view.View) arg1).getParent();
        o0 = api.androidx.core.view.ViewKt$ancestors$1.INSTANCE;
        arg1 = api.M8.k.h(arg1, o0);
        return arg1;
    }

    /** getMarginBottom(Landroid/view/View;)I */
    public static int getMarginBottom(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** getMarginEnd(Landroid/view/View;)I */
    public static int getMarginEnd(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).getMarginEnd();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getMarginLeft(Landroid/view/View;)I */
    public static int getMarginLeft(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** getMarginRight(Landroid/view/View;)I */
    public static int getMarginRight(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** getMarginStart(Landroid/view/View;)I */
    public static int getMarginStart(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).getMarginStart();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getMarginTop(Landroid/view/View;)I */
    public static int getMarginTop(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** isGone(Landroid/view/View;)Z */
    public static int isGone(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.View) arg1).getVisibility();
                    i0 = 8;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isInvisible(Landroid/view/View;)Z */
    public static int isInvisible(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.View) arg1).getVisibility();
                    i0 = 4;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isVisible(Landroid/view/View;)Z */
    public static int isVisible(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.View) arg1).getVisibility();
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** postDelayed(Landroid/view/View;JLt7/a;)Ljava/lang/Runnable; */
    public static Object postDelayed(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewKt$postDelayed$runnable$1.$allocate();
        ((api.androidx.core.view.ViewKt$postDelayed$runnable$1) o0).$init(arg3);
        ((api.android.view.View) arg1).postDelayed(o0, arg2);
        return o0;
    }

    /** postOnAnimationDelayed(Landroid/view/View;JLt7/a;)Ljava/lang/Runnable; */
    public static Object postOnAnimationDelayed(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.H.$allocate();
        ((api.androidx.core.view.H) o0).$init(arg3);
        ((api.android.view.View) arg1).postOnAnimationDelayed(o0, arg2);
        return o0;
    }

    /** postOnAnimationDelayed$lambda$1(Lt7/a;)V */
    public static void postOnAnimationDelayed$lambda$1(Object arg1) throws Throwable {
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** setGone(Landroid/view/View;Z)V */
    public static void setIsGone(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 8;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA1 = null;
                case 3:
                    ((api.android.view.View) arg1).setVisibility(arg2);
                    return;
            }
        }
    }

    /** setInvisible(Landroid/view/View;Z)V */
    public static void setIsInvisible(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 4;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA1 = null;
                case 3:
                    ((api.android.view.View) arg1).setVisibility(arg2);
                    return;
            }
        }
    }

    /** setPadding(Landroid/view/View;I)V */
    public static void setPadding(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setPadding(arg2, arg2, arg2, arg2);
        return;
    }

    /** setVisible(Landroid/view/View;Z)V */
    public static void setIsVisible(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    arg2 = 8;
                case 3:
                    ((api.android.view.View) arg1).setVisibility(arg2);
                    return;
            }
        }
    }

    /** updateLayoutParams(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void updateLayoutParams(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    ((api.android.view.View) arg1).setLayoutParams(o0);
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateLayoutParamsTyped(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void updateLayoutParams2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        i1 = 1;
        o2 = "T";
        api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
        ((api.android.view.View) arg1).setLayoutParams(o0);
        return;
    }

    /** updatePadding(Landroid/view/View;IIII)V */
    public static void updatePadding(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.View) arg1).setPadding(arg2, arg3, arg4, arg5);
        return;
    }

    /** updatePadding$default(Landroid/view/View;IIIIILjava/lang/Object;)V */
    public static void updatePadding$default(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg1).getPaddingLeft();
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.android.view.View) arg1).getPaddingTop();
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.android.view.View) arg1).getPaddingRight();
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.android.view.View) arg1).getPaddingBottom();
                case 8:
                    ((api.android.view.View) arg1).setPadding(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** updatePaddingRelative(Landroid/view/View;IIII)V */
    public static void updatePaddingRelative(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.View) arg1).setPaddingRelative(arg2, arg3, arg4, arg5);
        return;
    }

    /** updatePaddingRelative$default(Landroid/view/View;IIIIILjava/lang/Object;)V */
    public static void updatePaddingRelative$default(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg1).getPaddingStart();
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.android.view.View) arg1).getPaddingTop();
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.android.view.View) arg1).getPaddingEnd();
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.android.view.View) arg1).getPaddingBottom();
                case 8:
                    ((api.android.view.View) arg1).setPaddingRelative(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }
}
