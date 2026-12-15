package androidx.appcompat.widget;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/** DropDownListView.java */
class DropDownListView$Api30Impl {
    private static boolean sHasMethods;
    private static Method sPositionSelector;
    private static Method sSetNextSelectedPositionInt;
    private static Method sSetSelectedPositionInt;

    static {
        try {
            Class type = int.class;
            Class type2 = boolean.class;
            Class type3 = float.class;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", type, View.class, type2, type3, type3);
            sPositionSelector = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", type);
            sSetSelectedPositionInt = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", type);
            sSetNextSelectedPositionInt = declaredMethod3;
            declaredMethod3.setAccessible(true);
            sHasMethods = true;
        } catch (NoSuchMethodException noSuchMethodException) {
            noSuchMethodException.printStackTrace();
        }
    }

    private DropDownListView$Api30Impl() {
    }

    public static boolean canPositionSelectorForHoveredItem() {
        return sHasMethods;
    }

    public static void positionSelectorForHoveredItem(DropDownListView dropDownListView, int number, View view) {
        try {
            sPositionSelector.invoke(dropDownListView, number, view, Boolean.FALSE, -1, -1);
            sSetSelectedPositionInt.invoke(dropDownListView, number);
            sSetNextSelectedPositionInt.invoke(dropDownListView, number);
        } catch (IllegalAccessException illegalAccessException) {
            illegalAccessException.printStackTrace();
        } catch (InvocationTargetException invocationTargetException) {
            invocationTargetException.printStackTrace();
        }
    }
}
