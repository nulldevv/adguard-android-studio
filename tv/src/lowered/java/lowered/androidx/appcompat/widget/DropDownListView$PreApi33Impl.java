package lowered.androidx.appcompat.widget;

/** DropDownListView.java (androidx.appcompat.widget.DropDownListView$PreApi33Impl) */
public final class DropDownListView$PreApi33Impl {
    /** Ljava/lang/reflect/Field; */
    public static Object sIsChildViewEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.android.widget.AbsListView.class;
                        o2 = "mIsChildViewEnabled";
                        o0 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    ((api.java.lang.Throwable) o1).printStackTrace();
                case 4:
                    api.androidx.appcompat.widget.DropDownListView$PreApi33Impl.sIsChildViewEnabled = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isSelectedChildViewEnabled(Landroid/widget/AbsListView;)Z */
    public static int isSelectedChildViewEnabled(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.DropDownListView$PreApi33Impl.sIsChildViewEnabled;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        iA0 = ((api.java.lang.reflect.Field) o0).getBoolean(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA0;
                case 3:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** setSelectedChildViewEnabled(Landroid/widget/AbsListView;Z)V */
    public static void setSelectedChildViewEnabled(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.DropDownListView$PreApi33Impl.sIsChildViewEnabled;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        oA1 = api.java.lang.Boolean.valueOf(arg2);
                        ((api.java.lang.reflect.Field) o0).set(arg1, oA1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 4:
                    return;
            }
        }
    }
}
