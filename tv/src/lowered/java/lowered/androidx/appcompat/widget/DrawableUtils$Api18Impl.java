package lowered.androidx.appcompat.widget;

/** DrawableUtils.java (androidx.appcompat.widget.DrawableUtils$Api18Impl) */
public final class DrawableUtils$Api18Impl {
    /** Ljava/lang/reflect/Field; */
    public static Object sBottom;
    /** Ljava/lang/reflect/Method; */
    public static Object sGetOpticalInsets;
    /** Ljava/lang/reflect/Field; */
    public static Object sLeft;
    public static boolean sReflectionSuccessful;
    /** Ljava/lang/reflect/Field; */
    public static Object sRight;
    /** Ljava/lang/reflect/Field; */
    public static Object sTop;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = "android.graphics.Insets";
                        o3 = api.java.lang.Class.forName(o3);
                        o4 = api.android.graphics.drawable.Drawable.class;
                        o5 = "getOpticalInsets";
                        o4 = ((api.java.lang.Class) o4).getMethod(o5, o1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 2:
                    try {
                        o5 = "left";
                        o5 = ((api.java.lang.Class) o3).getField(o5);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        o6 = "top";
                        o6 = ((api.java.lang.Class) o3).getField(o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o7 = "right";
                        o7 = ((api.java.lang.Class) o3).getField(o7);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o8 = "bottom";
                        o3 = ((api.java.lang.Class) o3).getField(o8);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 6:
                    i8 = i0;
                    block = 22; continue;
                case 7:
                    o7 = o1;
                    block = 21; continue;
                case 8:
                    o6 = o1;
                case 9:
                    o7 = o6;
                    block = 21; continue;
                case 10:
                    o6 = o1;
                    block = 9; continue;
                case 11:
                    o6 = o1;
                    block = 9; continue;
                case 12:
                    o5 = o1;
                case 13:
                    o6 = o5;
                    block = 9; continue;
                case 14:
                    o5 = o1;
                case 15:
                    o6 = o5;
                    block = 9; continue;
                case 16:
                    o5 = o1;
                case 17:
                    o6 = o5;
                    block = 9; continue;
                case 18:
                    o4 = o1;
                    o5 = o4;
                    block = 13; continue;
                case 19:
                    o4 = o1;
                    o5 = o4;
                    block = 15; continue;
                case 20:
                    o4 = o1;
                    o5 = o4;
                    block = 17; continue;
                case 21:
                    o3 = o1;
                    i8 = i2;
                case 22:
                    if (i8 == 0) { block = 24; continue; }
                case 23:
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sGetOpticalInsets = o4;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sLeft = o5;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sTop = o6;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sRight = o7;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sBottom = o3;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sReflectionSuccessful = i0;
                    block = 25; continue;
                case 24:
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sGetOpticalInsets = o1;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sLeft = o1;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sTop = o1;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sRight = o1;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sBottom = o1;
                    api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sReflectionSuccessful = i2;
                case 25:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getOpticalInsets(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Rect; */
    public static Object getOpticalInsets(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    i0 = api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sReflectionSuccessful;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    try {
                        o0 = api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sGetOpticalInsets;
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = api.android.graphics.Rect.$allocate();
                        o1 = api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sLeft;
                        i1 = ((api.java.lang.reflect.Field) o1).getInt(arg1);
                        o2 = api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sTop;
                        i2 = ((api.java.lang.reflect.Field) o2).getInt(arg1);
                        o3 = api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sRight;
                        i3 = ((api.java.lang.reflect.Field) o3).getInt(arg1);
                        o4 = api.androidx.appcompat.widget.DrawableUtils$Api18Impl.sBottom;
                        iA0 = ((api.java.lang.reflect.Field) o4).getInt(arg1);
                        ((api.android.graphics.Rect) o0).$init(i1, i2, i3, iA0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    arg1 = api.androidx.appcompat.widget.DrawableUtils.INSETS_NONE;
                    return arg1;
            }
        }
    }
}
