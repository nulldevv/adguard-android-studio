package com.google.android.material.shape;

/** InterpolateOnScrollPositionChangeHelper.java */
public class InterpolateOnScrollPositionChangeHelper {
    private final int[] containerLocation;
    private android.widget.ScrollView containingScrollView;
    private com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable;
    private final android.view.ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final int[] scrollLocation;
    private android.view.View shapedView;

    public InterpolateOnScrollPositionChangeHelper(android.view.View view, com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable, android.widget.ScrollView scrollView) {
        int[] array = new int[2];
        this.scrollLocation = array;
        int[] array2 = new int[2];
        this.containerLocation = array2;
        com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1 item = new com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1(this);
        this.scrollChangedListener = item;
        this.shapedView = view;
        this.materialShapeDrawable = materialShapeDrawable;
        this.containingScrollView = scrollView;
    }

    public void setContainingScrollView(android.widget.ScrollView scrollView) {
        this.containingScrollView = scrollView;
    }

    public void setMaterialShapeDrawable(com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable) {
        this.materialShapeDrawable = materialShapeDrawable;
    }

    public void startListeningForScrollChanges(android.view.ViewTreeObserver viewTreeObserver) {
        android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.scrollChangedListener;
        viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
    }

    public void stopListeningForScrollChanges(android.view.ViewTreeObserver viewTreeObserver) {
        android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.scrollChangedListener;
        viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
    }

    public void updateInterpolationForScreenPosition() {
        android.widget.ScrollView scrollView = this.containingScrollView;
        if (scrollView != null) {
            int value = ((android.view.ViewGroup) scrollView).getChildCount();
            if (value == 0) {
                IllegalStateException illegalStateException = new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
                throw illegalStateException;
            }
            android.widget.ScrollView scrollView2 = this.containingScrollView;
            int[] array = this.scrollLocation;
            ((android.view.View) scrollView2).getLocationInWindow(array);
            android.widget.ScrollView scrollView3 = this.containingScrollView;
            android.view.View view = ((android.view.ViewGroup) scrollView3).getChildAt(0);
            int[] array2 = this.containerLocation;
            view.getLocationInWindow(array2);
            android.view.View view2 = this.shapedView;
            int value2 = view2.getTop();
            int[] array3 = this.scrollLocation;
            int value3 = array3[1];
            int value4 = (value2 - value3);
            int[] array4 = this.containerLocation;
            int value5 = array4[1];
            int value6 = (value4 + value5);
            android.view.View view3 = this.shapedView;
            int value7 = view3.getHeight();
            android.widget.ScrollView scrollView4 = this.containingScrollView;
            int value8 = ((android.view.View) scrollView4).getHeight();
            if (value6 >= 0) {
                int value9 = (value6 + value7);
                if (value9 <= value8) {
                    com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.materialShapeDrawable;
                    float value10 = materialShapeDrawable2.getInterpolation();
                    int value11 = (value10 == 1.0f ? 0 : value10 > 1.0f ? 1 : -1);
                    if (value11 == 0) {
                        return;
                    }
                    com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable3 = this.materialShapeDrawable;
                    materialShapeDrawable3.setInterpolation(1.0f);
                    android.view.View view4 = this.shapedView;
                    view4.invalidate();
                    return;
                }
                int value12 = (value9 - value8);
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable4 = this.materialShapeDrawable;
                float value13 = (float) value12;
                float value14 = (float) value7;
                float value15 = (value13 / value14);
                float value16 = (1.0f - value15);
                float value17 = Math.min(1.0f, value16);
                float value18 = Math.max(0.0f, value17);
                materialShapeDrawable4.setInterpolation(value18);
                android.view.View view5 = this.shapedView;
                view5.invalidate();
                return;
            }
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable5 = this.materialShapeDrawable;
            float value19 = (float) value6;
            float value20 = (float) value7;
            float value21 = (value19 / value20);
            float value22 = (value21 + 1.0f);
            float value23 = Math.min(1.0f, value22);
            float value24 = Math.max(0.0f, value23);
            materialShapeDrawable5.setInterpolation(value24);
            android.view.View view6 = this.shapedView;
            view6.invalidate();
            return;
        }
    }
}
