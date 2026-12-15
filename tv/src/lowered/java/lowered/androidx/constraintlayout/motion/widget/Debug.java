package lowered.androidx.constraintlayout.motion.widget;

/** Debug.java (androidx.constraintlayout.motion.widget.Debug) */
public final class Debug {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** dumpLayoutParams(Landroid/view/ViewGroup$LayoutParams;Ljava/lang/String;)V */
    public static void dumpLayoutParams(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ":";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ") ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "  ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " >>>>>>>>>>>>>>>>>>. dump ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.Object) arg1).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(arg2);
                    arg2 = ((api.java.lang.Object) arg1).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getFields();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                case 3:
                    try {
                        o3 = ((api.java.lang.reflect.Field) o2).get(arg1);
                        o2 = ((api.java.lang.reflect.Field) o2).getName();
                        o4 = "To";
                        i4 = ((api.java.lang.String) o2).contains(o4);
                        if (i4 != 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.lang.Object) o3).$toString();
                        o5 = "-1";
                        i4 = ((api.java.lang.String) o4).$equals(o5);
                        if (i4 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o4 = api.java.lang.System.out;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        o6 = "       ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = " ";
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        ((api.java.lang.StringBuilder) o5).append$2(o3);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.java.io.PrintStream) o4).println(o2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    arg1 = api.java.lang.System.out;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = " <<<<<<<<<<<<<<<<< dump ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.io.PrintStream) arg1).println(arg2);
                    return;
            }
        }
    }

    /** dumpLayoutParams(Landroid/view/ViewGroup;Ljava/lang/String;)V */
    public static void dumpLayoutParams$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ":";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ") ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o0 = "  ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    o2 = api.java.lang.System.out;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg2 = " children ";
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.PrintStream) o2).println(arg2);
                    iA1 = 0;
                    arg2 = null;
                    i2 = iA1;
                case 1:
                    if (i2 >= i1) { block = 12; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    o4 = api.java.lang.System.out;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o6 = "     ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = api.androidx.constraintlayout.motion.widget.Debug.getName(o3);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.io.PrintStream) o4).println(o5);
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = ((api.java.lang.Object) o3).$getClass();
                    o4 = ((api.java.lang.Class) o4).getFields();
                    i5 = iA1;
                case 3:
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i5 >= i6) { block = 11; continue; }
                case 4:
                    o6 = ((Object[]) o4)[i5];
                case 5:
                    try {
                        o7 = ((api.java.lang.reflect.Field) o6).get(o3);
                        o8 = ((api.java.lang.reflect.Field) o6).getName();
                        o9 = "To";
                        i8 = ((api.java.lang.String) o8).contains(o9);
                        if (i8 != 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        o8 = ((api.java.lang.Object) o7).$toString();
                        o9 = "-1";
                        i8 = ((api.java.lang.String) o8).$equals(o9);
                        if (i8 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o8 = api.java.lang.System.out;
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        ((api.java.lang.StringBuilder) o9).append(o0);
                        o10 = "       ";
                        ((api.java.lang.StringBuilder) o9).append(o10);
                        o6 = ((api.java.lang.reflect.Field) o6).getName();
                        ((api.java.lang.StringBuilder) o9).append(o6);
                        o6 = " ";
                        ((api.java.lang.StringBuilder) o9).append(o6);
                        ((api.java.lang.StringBuilder) o9).append$2(o7);
                        o6 = ((api.java.lang.StringBuilder) o9).$toString();
                        ((api.java.io.PrintStream) o8).println(o6);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    return;
            }
        }
    }

    /** dumpPoc(Ljava/lang/Object;)V */
    public static void dumpPoc(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ":";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = api.java.lang.System.out;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o4 = "------------- ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o5 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o5 = " --------------------";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.PrintStream) o2).println(o3);
                    o2 = ((api.java.lang.Class) o1).getFields();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i6 = java.lang.reflect.Array.getLength(o2);
                    if (i3 >= i6) { block = 19; continue; }
                case 2:
                    o6 = ((Object[]) o2)[i3];
                case 3:
                    try {
                        o7 = ((api.java.lang.reflect.Field) o6).get(arg1);
                        o8 = ((api.java.lang.reflect.Field) o6).getName();
                        o9 = "layout_constraint";
                        i8 = ((api.java.lang.String) o8).startsWith(o9);
                        if (i8 != 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 4:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 5:
                    try {
                        i8 = (o7 instanceof api.java.lang.Integer ? 1 : 0);
                        if (i8 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 6:
                    try {
                        o8 = ((api.java.lang.Object) o7).$toString();
                        o9 = "-1";
                        i8 = ((api.java.lang.String) o8).$equals(o9);
                        if (i8 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 7:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 8:
                    try {
                        i8 = (o7 instanceof api.java.lang.Integer ? 1 : 0);
                        if (i8 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 9:
                    try {
                        o8 = ((api.java.lang.Object) o7).$toString();
                        o9 = "0";
                        i8 = ((api.java.lang.String) o8).$equals(o9);
                        if (i8 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 10:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 11:
                    try {
                        i8 = (o7 instanceof api.java.lang.Float ? 1 : 0);
                        if (i8 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 12:
                    try {
                        o8 = ((api.java.lang.Object) o7).$toString();
                        o9 = "1.0";
                        i8 = ((api.java.lang.String) o8).$equals(o9);
                        if (i8 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 13:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 14:
                    try {
                        i8 = (o7 instanceof api.java.lang.Float ? 1 : 0);
                        if (i8 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 15:
                    try {
                        o8 = ((api.java.lang.Object) o7).$toString();
                        o9 = "0.5";
                        i8 = ((api.java.lang.String) o8).$equals(o9);
                        if (i8 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 16:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    try {
                        o8 = api.java.lang.System.out;
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        ((api.java.lang.StringBuilder) o9).append(o0);
                        o10 = "    ";
                        ((api.java.lang.StringBuilder) o9).append(o10);
                        o6 = ((api.java.lang.reflect.Field) o6).getName();
                        ((api.java.lang.StringBuilder) o9).append(o6);
                        o6 = " ";
                        ((api.java.lang.StringBuilder) o9).append(o6);
                        ((api.java.lang.StringBuilder) o9).append$2(o7);
                        o6 = ((api.java.lang.StringBuilder) o9).$toString();
                        ((api.java.io.PrintStream) o8).println(o6);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 19:
                    arg1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o0 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) arg1).println(o0);
                    return;
            }
        }
    }

    /** getActionType(Landroid/view/MotionEvent;)Ljava/lang/String; */
    public static Object getActionType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.MotionEvent) arg1).getAction();
                    o0 = api.android.view.MotionEvent.class;
                    o0 = ((api.java.lang.Class) o0).getFields();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                case 3:
                    try {
                        i3 = ((api.java.lang.reflect.Field) o2).getModifiers();
                        i3 = api.java.lang.reflect.Modifier.isStatic(i3);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.java.lang.reflect.Field) o2).getType();
                        o4 = api.java.lang.Integer.TYPE;
                        i3 = ((api.java.lang.Object) o3).$equals(o4);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i3 = 0;
                        o3 = null;
                        i3 = ((api.java.lang.reflect.Field) o2).getInt(o3);
                        if (i3 != iA0) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) o2).getName();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    arg1 = "---";
                    return arg1;
            }
        }
    }

    /** getCallFrom(I)Ljava/lang/String; */
    public static Object getCallFrom(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        o0 = api.java.lang.Throwable.$allocate();
        ((api.java.lang.Throwable) o0).$init();
        o0 = ((api.java.lang.Throwable) o0).getStackTrace();
        arg1 = arg1 + 2;
        oA0 = ((Object[]) o0)[arg1];
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ".(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.StackTraceElement) oA0).getFileName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ":";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = ((api.java.lang.StackTraceElement) oA0).getLineNumber();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA0 = ")";
        ((api.java.lang.StringBuilder) o0).append(oA0);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA0;
    }

    /** getLoc()Ljava/lang/String; */
    public static Object getLoc() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.Throwable.$allocate();
        ((api.java.lang.Throwable) o0).$init();
        o0 = ((api.java.lang.Throwable) o0).getStackTrace();
        i1 = 1;
        o0 = ((Object[]) o0)[i1];
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ".(";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ":";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
        ((api.java.lang.StringBuilder) o1).append(i2);
        o2 = ") ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o0 = ((api.java.lang.StackTraceElement) o0).getMethodName();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "()";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** getLocation()Ljava/lang/String; */
    public static Object getLocation() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.lang.Throwable.$allocate();
        ((api.java.lang.Throwable) o0).$init();
        o0 = ((api.java.lang.Throwable) o0).getStackTrace();
        i1 = 1;
        o0 = ((Object[]) o0)[i1];
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ".(";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ":";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i0 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** getLocation2()Ljava/lang/String; */
    public static Object getLocation2() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.lang.Throwable.$allocate();
        ((api.java.lang.Throwable) o0).$init();
        o0 = ((api.java.lang.Throwable) o0).getStackTrace();
        i1 = 2;
        o0 = ((Object[]) o0)[i1];
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ".(";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ":";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i0 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** getName(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object getName(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg2 == i0) { block = 2; continue; }
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).getResourceEntryName(arg2);
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = "UNKNOWN";
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "?";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** getName(Landroid/content/Context;[I)Ljava/lang/String; */
    public static Object getName$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        i1 = java.lang.reflect.Array.getLength(arg2);
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = "[";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        i1 = 0;
                        o1 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        i2 = java.lang.reflect.Array.getLength(arg2);
                        if (i1 >= i2) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    o0 = " ";
                    if (i1 != 0) { block = 6; continue; }
                case 4:
                    try {
                        o3 = "";
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.android.content.Context) arg1).getResources();
                        i4 = ((int[]) arg2)[i1];
                        o0 = ((api.android.content.res.Resources) o3).getResourceEntryName(i4);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "? ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        i4 = ((int[]) arg2)[i1];
                        ((api.java.lang.StringBuilder) o3).append(i4);
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o3).$toString();
                        i1 = i1 + 1;
                        block = 1; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                        arg2 = "]";
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    return arg1;
                case 14:
                    arg2 = "DEBUG";
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    api.android.util.Log.v(arg2, arg1);
                    arg1 = "UNKNOWN";
                    return arg1;
            }
        }
    }

    /** getName(Landroid/view/View;)Ljava/lang/String; */
    public static Object getName$3(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.view.View) arg1).getContext();
                        o0 = ((api.android.content.Context) o0).getResources();
                        iA0 = ((api.android.view.View) arg1).getId();
                        arg1 = ((api.android.content.res.Resources) o0).getResourceEntryName(iA0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = "UNKNOWN";
                    return arg1;
            }
        }
    }

    /** getState(Landroidx/constraintlayout/motion/widget/MotionLayout;I)Ljava/lang/String; */
    public static Object getState(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = -1;
        arg1 = api.androidx.constraintlayout.motion.widget.Debug.getState(arg1, arg2, i0);
        return arg1;
    }

    /** getState(Landroidx/constraintlayout/motion/widget/MotionLayout;II)Ljava/lang/String; */
    public static Object getState$2(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg1 = "UNDEFINED";
                    return arg1;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getResourceEntryName(arg2);
                    if (arg3 == i0) { block = 8; continue; }
                case 3:
                    arg2 = ((api.java.lang.String) arg1).length();
                    if (arg2 <= arg3) { block = 5; continue; }
                case 4:
                    oA1 = "([^_])[aeiou]+";
                    o0 = "$1";
                    arg1 = ((api.java.lang.String) arg1).replaceAll(oA1, o0);
                case 5:
                    arg2 = ((api.java.lang.String) arg1).length();
                    if (arg2 <= arg3) { block = 8; continue; }
                case 6:
                    oA1 = "[^_]";
                    o0 = "";
                    oA1 = ((api.java.lang.String) arg1).replaceAll(oA1, o0);
                    arg2 = ((api.java.lang.String) oA1).length();
                    if (arg2 <= 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 - arg3;
                    i0 = i0 / arg2;
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    oA2 = api.java.nio.CharBuffer.allocate(i0);
                    oA2 = ((api.java.nio.CharBuffer) oA2).$toString();
                    i0 = 0;
                    o0 = null;
                    i1 = 46;
                    oA2 = ((api.java.lang.String) oA2).replace(i0, i1);
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    oA2 = "_";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    arg1 = ((api.java.lang.String) arg1).replaceAll(oA1, oA2);
                case 8:
                    return arg1;
            }
        }
    }

    /** logStack(Ljava/lang/String;Ljava/lang/String;I)V */
    public static void logStack(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i1 = i1 - i2;
                    arg3 = api.java.lang.Math.min(arg3, i1);
                    o1 = " ";
                    o3 = o1;
                case 1:
                    if (i2 > arg3) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ".(";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    o5 = ((api.java.lang.StackTraceElement) o5).getFileName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ":";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    i5 = ((api.java.lang.StackTraceElement) o5).getLineNumber();
                    ((api.java.lang.StringBuilder) o4).append(i5);
                    o5 = ") ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    o5 = ((api.java.lang.StackTraceElement) o5).getMethodName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(arg2);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.android.util.Log.v(arg1, o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** printStack(Ljava/lang/String;I)V */
    public static void printStack(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i1 = i1 - i2;
                    arg2 = api.java.lang.Math.min(arg2, i1);
                    o1 = " ";
                    o3 = o1;
                case 1:
                    if (i2 > arg2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ".(";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    o5 = ((api.java.lang.StackTraceElement) o5).getFileName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ":";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    i5 = ((api.java.lang.StackTraceElement) o5).getLineNumber();
                    ((api.java.lang.StringBuilder) o4).append(i5);
                    o5 = ") ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = api.java.lang.System.out;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(arg1);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.io.PrintStream) o5).println(o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
