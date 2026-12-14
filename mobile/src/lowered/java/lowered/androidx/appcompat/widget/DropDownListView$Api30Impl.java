package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.DropDownListView$Api30Impl */
public final class DropDownListView$Api30Impl {
    public static boolean sHasMethods;
    /** Ljava/lang/reflect/Method; */
    public static Object sPositionSelector;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetNextSelectedPositionInt;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetSelectedPositionInt;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.widget.AdapterView.class;
                case 1:
                    try {
                        o1 = api.android.widget.AbsListView.class;
                        o2 = "positionSelector";
                        o3 = api.java.lang.Integer.TYPE;
                        o4 = api.android.view.View.class;
                        o5 = api.java.lang.Boolean.TYPE;
                        o6 = api.java.lang.Float.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o6};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o4);
                        api.androidx.appcompat.widget.DropDownListView$Api30Impl.sPositionSelector = o1;
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o1 = "setSelectedPositionInt";
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o4);
                        api.androidx.appcompat.widget.DropDownListView$Api30Impl.sSetSelectedPositionInt = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o1 = "setNextSelectedPositionInt";
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o3);
                        api.androidx.appcompat.widget.DropDownListView$Api30Impl.sSetNextSelectedPositionInt = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                        api.androidx.appcompat.widget.DropDownListView$Api30Impl.sHasMethods = i2;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) o0).printStackTrace();
                case 4:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** canPositionSelectorForHoveredItem()Z */
    public static int canPositionSelectorForHoveredItem() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.widget.DropDownListView$Api30Impl.sHasMethods;
        return i0;
    }

    /** positionSelectorForHoveredItem(Landroidx/appcompat/widget/DropDownListView;ILandroid/view/View;)V */
    public static void positionSelectorForHoveredItem(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.appcompat.widget.DropDownListView$Api30Impl.sPositionSelector;
                        o1 = api.java.lang.Integer.valueOf(arg2);
                        o2 = api.java.lang.Boolean.FALSE;
                        i3 = -1;
                        o4 = api.java.lang.Integer.valueOf(i3);
                        o3 = api.java.lang.Integer.valueOf(i3);
                        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg3, (api.java.lang.Object) o2, (api.java.lang.Object) o4, (api.java.lang.Object) o3};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, arg3);
                        arg3 = api.androidx.appcompat.widget.DropDownListView$Api30Impl.sSetSelectedPositionInt;
                        o0 = api.java.lang.Integer.valueOf(arg2);
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                        ((api.java.lang.reflect.Method) arg3).invoke(arg1, o0);
                        arg3 = api.androidx.appcompat.widget.DropDownListView$Api30Impl.sSetNextSelectedPositionInt;
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        ((api.java.lang.reflect.Method) arg3).invoke(arg1, oA1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 6; continue;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 6; continue;
                case 5:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 6:
                    return;
            }
        }
    }
}
