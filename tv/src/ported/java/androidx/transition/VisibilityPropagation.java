package androidx.transition;

/** VisibilityPropagation.java */
public abstract class VisibilityPropagation extends androidx.transition.TransitionPropagation {
    private static final String PROPNAME_VIEW_CENTER = "android:visibilityPropagation:center";
    private static final String PROPNAME_VISIBILITY = "android:visibilityPropagation:visibility";
    private static final String[] VISIBILITY_PROPAGATION_VALUES;

    static {
        String[] array = new String[] {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};
        VISIBILITY_PROPAGATION_VALUES = array;
    }

    public VisibilityPropagation() {
        super();
    }

    private static int getViewCoordinate(androidx.transition.TransitionValues transitionValues, int value) {
        if (transitionValues != null) {
            java.util.Map map = transitionValues.values;
            Object object = map.get((Object) "android:visibilityPropagation:center");
            int[] array = (int[]) object;
            if (array != null) {
                return array[value];
            }
            return -1;
        }
        return -1;
    }

    public void captureValues(androidx.transition.TransitionValues transitionValues) {
        android.view.View view = transitionValues.view;
        java.util.Map map = transitionValues.values;
        Object object = map.get((Object) "android:visibility:visibility");
        Integer integer = (Integer) object;
        if (integer != null) {
            java.util.Map map2 = transitionValues.values;
            map2.put((Object) "android:visibilityPropagation:visibility", (Object) integer);
            int[] array = new int[2];
            view.getLocationOnScreen(array);
            int value = array[0];
            float value2 = view.getTranslationX();
            int value3 = Math.round(value2);
            int value4 = (value + value3);
            array[0] = value4;
            int value5 = view.getWidth();
            int value6 = (value5 / 2);
            int value7 = (value4 + value6);
            array[0] = value7;
            int value8 = array[1];
            float value9 = view.getTranslationY();
            int value10 = Math.round(value9);
            int value11 = (value8 + value10);
            array[1] = value11;
            int value12 = view.getHeight();
            int value13 = (value12 / 2);
            int value14 = (value11 + value13);
            array[1] = value14;
            java.util.Map map3 = transitionValues.values;
            map3.put((Object) "android:visibilityPropagation:center", (Object) array);
            return;
        }
        int value15 = view.getVisibility();
        Integer integer2 = Integer.valueOf(value15);
        java.util.Map map4 = transitionValues.values;
        map4.put((Object) "android:visibilityPropagation:visibility", (Object) integer2);
        int[] array2 = new int[2];
        view.getLocationOnScreen(array2);
        int value16 = array2[0];
        float value17 = view.getTranslationX();
        int value18 = Math.round(value17);
        int value19 = (value16 + value18);
        array2[0] = value19;
        int value20 = view.getWidth();
        int value21 = (value20 / 2);
        int value22 = (value19 + value21);
        array2[0] = value22;
        int value23 = array2[1];
        float value24 = view.getTranslationY();
        int value25 = Math.round(value24);
        int value26 = (value23 + value25);
        array2[1] = value26;
        int value27 = view.getHeight();
        int value28 = (value27 / 2);
        int value29 = (value26 + value28);
        array2[1] = value29;
        java.util.Map map5 = transitionValues.values;
        map5.put((Object) "android:visibilityPropagation:center", (Object) array2);
    }

    public String[] getPropagationProperties() {
        return androidx.transition.VisibilityPropagation.VISIBILITY_PROPAGATION_VALUES;
    }

    public int getViewVisibility(androidx.transition.TransitionValues transitionValues) {
        if (transitionValues != null) {
            java.util.Map map = transitionValues.values;
            Object object = map.get((Object) "android:visibilityPropagation:visibility");
            Integer integer = (Integer) object;
            if (integer != null) {
                return integer.intValue();
            }
            return 8;
        }
        return 8;
    }

    public int getViewX(androidx.transition.TransitionValues transitionValues) {
        return androidx.transition.VisibilityPropagation.getViewCoordinate(transitionValues, 0);
    }

    public int getViewY(androidx.transition.TransitionValues transitionValues) {
        return androidx.transition.VisibilityPropagation.getViewCoordinate(transitionValues, 1);
    }
}
