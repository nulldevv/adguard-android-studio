package lowered.androidx.core.view;

/** Menu.kt (androidx.core.view.MenuKt) */
public final class MenuKt {

    /** contains(Landroid/view/Menu;Landroid/view/MenuItem;)Z */
    public static int contains(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.Menu) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.Menu) arg1).getItem(i2);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, arg2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** forEach(Landroid/view/Menu;Lkotlin/jvm/functions/Function1;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.Menu) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.Menu) arg1).getItem(i1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** forEachIndexed(Landroid/view/Menu;Lkotlin/jvm/functions/Function2;)V */
    public static void forEachIndexed(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.Menu) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.android.view.Menu) arg1).getItem(i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** get(Landroid/view/Menu;I)Landroid/view/MenuItem; */
    public static Object get(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.android.view.Menu) arg1).getItem(arg2);
        return arg1;
    }

    /** getChildren(Landroid/view/Menu;)LM8/h; */
    public static Object getChildren(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.MenuKt$children$1.$allocate();
        ((api.androidx.core.view.MenuKt$children$1) o0).$init(arg1);
        return o0;
    }

    /** getSize(Landroid/view/Menu;)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.Menu) arg1).size();
        return iA0;
    }

    /** isEmpty(Landroid/view/Menu;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.Menu) arg1).size();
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

    /** isNotEmpty(Landroid/view/Menu;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.Menu) arg1).size();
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

    /** iterator(Landroid/view/Menu;)Ljava/util/Iterator; */
    public static Object iterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.MenuKt$iterator$1.$allocate();
        ((api.androidx.core.view.MenuKt$iterator$1) o0).$init(arg1);
        return o0;
    }

    /** minusAssign(Landroid/view/Menu;Landroid/view/MenuItem;)V */
    public static void minusAssign(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.MenuItem) arg2).getItemId();
        ((api.android.view.Menu) arg1).removeItem(iA1);
        return;
    }

    /** removeItemAt(Landroid/view/Menu;I)V */
    public static void removeItemAt(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.view.Menu) arg1).getItem(arg2);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.MenuItem) oA1).getItemId();
                    ((api.android.view.Menu) arg1).removeItem(arg2);
                    arg1 = api.e7.Unit.a;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
