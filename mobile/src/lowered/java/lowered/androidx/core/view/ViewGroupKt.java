package lowered.androidx.core.view;

/** ViewGroup.kt (androidx.core.view.ViewGroupKt) */
public final class ViewGroupKt {

    /** contains(Landroid/view/ViewGroup;Landroid/view/View;)Z */
    public static int contains(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.ViewGroup) arg1).indexOfChild(arg2);
                    iA1 = -1;
                    if (iA0 == iA1) { block = 2; continue; }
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

    /** forEach(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** forEachIndexed(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V */
    public static void forEachIndexed(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** get(Landroid/view/ViewGroup;I)Landroid/view/View; */
    public static Object get(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.ViewGroup) arg1).getChildAt(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Index: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ", Size: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    iA0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getChildren(Landroid/view/ViewGroup;)LM8/h; */
    public static Object getChildren(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewGroupKt$children$1.$allocate();
        ((api.androidx.core.view.ViewGroupKt$children$1) o0).$init(arg1);
        return o0;
    }

    /** getDescendants(Landroid/view/ViewGroup;)LM8/h; */
    public static Object getDescendants(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewGroupKt$special$$inlined$Sequence$1.$allocate();
        ((api.androidx.core.view.ViewGroupKt$special$$inlined$Sequence$1) o0).$init(arg1);
        return o0;
    }

    /** getIndices(Landroid/view/ViewGroup;)Lz7/h; */
    public static Object getIndices(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        i0 = 0;
        o0 = null;
        iA0 = ((api.android.view.ViewGroup) arg1).getChildCount();
        arg1 = api.z7.l.q(i0, iA0);
        return arg1;
    }

    /** getSize(Landroid/view/ViewGroup;)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.ViewGroup) arg1).getChildCount();
        return iA0;
    }

    /** isEmpty(Landroid/view/ViewGroup;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.ViewGroup) arg1).getChildCount();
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

    /** isNotEmpty(Landroid/view/ViewGroup;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (iA0 == 0) { block = 2; continue; }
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

    /** iterator(Landroid/view/ViewGroup;)Ljava/util/Iterator; */
    public static Object iterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewGroupKt$iterator$1.$allocate();
        ((api.androidx.core.view.ViewGroupKt$iterator$1) o0).$init(arg1);
        return o0;
    }

    /** minusAssign(Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void minusAssign(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.ViewGroup) arg1).removeView(arg2);
        return;
    }

    /** plusAssign(Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void plusAssign(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.ViewGroup) arg1).addView(arg2);
        return;
    }

    /** setMargins(Landroid/view/ViewGroup$MarginLayoutParams;I)V */
    public static void setMargins(Object arg1, int arg2) throws Throwable {
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMargins(arg2, arg2, arg2, arg2);
        return;
    }

    /** updateMargins(Landroid/view/ViewGroup$MarginLayoutParams;IIII)V */
    public static void updateMargins(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMargins(arg2, arg3, arg4, arg5);
        return;
    }

    /** updateMargins$default(Landroid/view/ViewGroup$MarginLayoutParams;IIIIILjava/lang/Object;)V */
    public static void updateMargins$default(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
                case 8:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMargins(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** updateMarginsRelative(Landroid/view/ViewGroup$MarginLayoutParams;IIII)V */
    public static void updateMarginsRelative(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMarginStart(arg2);
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin = arg3;
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMarginEnd(arg4);
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin = arg5;
        return;
    }

    /** updateMarginsRelative$default(Landroid/view/ViewGroup$MarginLayoutParams;IIIIILjava/lang/Object;)V */
    public static void updateMarginsRelative$default(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).getMarginStart();
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).getMarginEnd();
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
                case 8:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMarginStart(arg2);
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin = arg3;
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).setMarginEnd(arg4);
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin = arg5;
                    return;
            }
        }
    }
}
