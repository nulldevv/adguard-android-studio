package androidx.recyclerview.widget;

/** ScrollbarHelper.java */
class ScrollbarHelper {
    private ScrollbarHelper() {}

    public static int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State state, androidx.recyclerview.widget.OrientationHelper orientationHelper, android.view.View view, android.view.View view2, androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, boolean flag) {
        int value = layoutManager.getChildCount();
        if (value == 0) {
            return 0;
        }
        int value2 = state.getItemCount();
        if (value2 == 0) {
            return 0;
        }
        if (view == null) {
            return 0;
        }
        if (view2 != null) {
            if (flag) {
                int value3 = orientationHelper.getDecoratedEnd(view2);
                int value4 = orientationHelper.getDecoratedStart(view);
                int value5 = (value3 - value4);
                int value6 = orientationHelper.getTotalSpace();
                return Math.min(value6, value5);
            }
            int value7 = layoutManager.getPosition(view);
            int value8 = layoutManager.getPosition(view2);
            int value9 = (value7 - value8);
            int value10 = Math.abs(value9);
            return (value10 + 1);
        }
        return 0;
    }

    public static int computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State state, androidx.recyclerview.widget.OrientationHelper orientationHelper, android.view.View view, android.view.View view2, androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, boolean flag, boolean flag2) {
        int value = layoutManager.getChildCount();
        if (value == 0) {
            return 0;
        }
        int value2 = state.getItemCount();
        if (value2 == 0) {
            return 0;
        }
        if (view == null) {
            return 0;
        }
        if (view2 != null) {
            int value3 = layoutManager.getPosition(view);
            int value4 = layoutManager.getPosition(view2);
            int value5 = Math.min(value3, value4);
            int value6 = layoutManager.getPosition(view);
            int value7 = layoutManager.getPosition(view2);
            int value8 = Math.max(value6, value7);
            if (!flag2) {
                int value9 = Math.max(0, value5);
                if (flag) {
                    int value10 = orientationHelper.getDecoratedEnd(view2);
                    int value11 = orientationHelper.getDecoratedStart(view);
                    int value12 = (value10 - value11);
                    int value13 = Math.abs(value12);
                    int value14 = layoutManager.getPosition(view);
                    int value15 = layoutManager.getPosition(view2);
                    int value16 = (value14 - value15);
                    int value17 = Math.abs(value16);
                    int value18 = (value17 + 1);
                    float value19 = (float) value13;
                    float value20 = (float) value18;
                    float value21 = (value19 / value20);
                    float value22 = (float) value9;
                    float value23 = (value22 * value21);
                    int value24 = orientationHelper.getStartAfterPadding();
                    int value25 = orientationHelper.getDecoratedStart(view);
                    int value26 = (value24 - value25);
                    float value27 = (float) value26;
                    float value28 = (value23 + value27);
                    return Math.round(value28);
                }
                return value9;
            }
            int value29 = state.getItemCount();
            int value30 = (value29 - value8);
            int value31 = (value30 + -1);
            int value32 = Math.max(0, value31);
            if (flag) {
                int value33 = orientationHelper.getDecoratedEnd(view2);
                int value34 = orientationHelper.getDecoratedStart(view);
                int value35 = (value33 - value34);
                int value36 = Math.abs(value35);
                int value37 = layoutManager.getPosition(view);
                int value38 = layoutManager.getPosition(view2);
                int value39 = (value37 - value38);
                int value40 = Math.abs(value39);
                int value41 = (value40 + 1);
                float value42 = (float) value36;
                float value43 = (float) value41;
                float value44 = (value42 / value43);
                float value45 = (float) value32;
                float value46 = (value45 * value44);
                int value47 = orientationHelper.getStartAfterPadding();
                int value48 = orientationHelper.getDecoratedStart(view);
                int value49 = (value47 - value48);
                float value50 = (float) value49;
                float value51 = (value46 + value50);
                return Math.round(value51);
            }
            return value32;
        }
        return 0;
    }

    public static int computeScrollRange(androidx.recyclerview.widget.RecyclerView$State state, androidx.recyclerview.widget.OrientationHelper orientationHelper, android.view.View view, android.view.View view2, androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, boolean flag) {
        int value = layoutManager.getChildCount();
        if (value == 0) {
            return 0;
        }
        int value2 = state.getItemCount();
        if (value2 == 0) {
            return 0;
        }
        if (view == null) {
            return 0;
        }
        if (view2 != null) {
            if (flag) {
                int value3 = orientationHelper.getDecoratedEnd(view2);
                int value4 = orientationHelper.getDecoratedStart(view);
                int value5 = (value3 - value4);
                int value6 = layoutManager.getPosition(view);
                int value7 = layoutManager.getPosition(view2);
                int value8 = (value6 - value7);
                int value9 = Math.abs(value8);
                int value10 = (value9 + 1);
                float value11 = (float) value5;
                float value12 = (float) value10;
                float value13 = (value11 / value12);
                int value14 = state.getItemCount();
                float value15 = (float) value14;
                float value16 = (value13 * value15);
                return (int) value16;
            }
            return state.getItemCount();
        }
        return 0;
    }
}
