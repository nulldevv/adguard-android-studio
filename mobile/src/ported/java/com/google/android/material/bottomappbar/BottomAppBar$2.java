package com.google.android.material.bottomappbar;

/** BottomAppBar.java */
class BottomAppBar$2 implements com.google.android.material.animation.TransformationCallback {
    final com.google.android.material.bottomappbar.BottomAppBar this$0;

    public BottomAppBar$2(com.google.android.material.bottomappbar.BottomAppBar bottomAppBar) {
        this.this$0 = bottomAppBar;
    }

    public void onScaleChanged(android.view.View view) {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = (com.google.android.material.floatingactionbutton.FloatingActionButton) view;
        this.onScaleChanged(floatingActionButton);
    }

    public void onScaleChanged(com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton) {
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar = this.this$0;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar);
        int value = ((android.view.View) floatingActionButton).getVisibility();
        if (value != 0) {
            materialShapeDrawable.setInterpolation(0.0f);
            return;
        }
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar2 = this.this$0;
        int value2 = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar2);
        if (value2 != 1) {
            materialShapeDrawable.setInterpolation(0.0f);
            return;
        }
        float value3 = ((android.view.View) floatingActionButton).getScaleY();
        materialShapeDrawable.setInterpolation(value3);
    }

    public void onTranslationChanged(android.view.View view) {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = (com.google.android.material.floatingactionbutton.FloatingActionButton) view;
        this.onTranslationChanged(floatingActionButton);
    }

    public void onTranslationChanged(com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton) {
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar = this.this$0;
        int value = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar);
        if (value == 1) {
            float value2 = ((android.view.View) floatingActionButton).getTranslationX();
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar2 = this.this$0;
            com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment bottomAppBarTopEdgeTreatment = com.google.android.material.bottomappbar.BottomAppBar.access$600(bottomAppBar2);
            float value3 = bottomAppBarTopEdgeTreatment.getHorizontalOffset();
            int value4 = (value3 == value2 ? 0 : value3 > value2 ? 1 : -1);
            if (value4 == 0) {
                float value5 = ((android.view.View) floatingActionButton).getTranslationY();
                float value6 = -value5;
                float value7 = Math.max(0.0f, value6);
                com.google.android.material.bottomappbar.BottomAppBar bottomAppBar3 = this.this$0;
                com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment bottomAppBarTopEdgeTreatment2 = com.google.android.material.bottomappbar.BottomAppBar.access$600(bottomAppBar3);
                float value8 = bottomAppBarTopEdgeTreatment2.getCradleVerticalOffset();
                int value9 = (value8 == value7 ? 0 : value8 > value7 ? 1 : -1);
                if (value9 == 0) {
                    com.google.android.material.bottomappbar.BottomAppBar bottomAppBar4 = this.this$0;
                    com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar4);
                    int value10 = ((android.view.View) floatingActionButton).getVisibility();
                    if (value10 != 0) {
                        materialShapeDrawable.setInterpolation(0.0f);
                        return;
                    }
                    float value11 = ((android.view.View) floatingActionButton).getScaleY();
                    materialShapeDrawable.setInterpolation(value11);
                    return;
                }
                com.google.android.material.bottomappbar.BottomAppBar bottomAppBar5 = this.this$0;
                com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment bottomAppBarTopEdgeTreatment3 = com.google.android.material.bottomappbar.BottomAppBar.access$600(bottomAppBar5);
                bottomAppBarTopEdgeTreatment3.setCradleVerticalOffset(value7);
                com.google.android.material.bottomappbar.BottomAppBar bottomAppBar6 = this.this$0;
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar6);
                materialShapeDrawable2.invalidateSelf();
                com.google.android.material.bottomappbar.BottomAppBar bottomAppBar7 = this.this$0;
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable3 = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar7);
                int value12 = ((android.view.View) floatingActionButton).getVisibility();
                if (value12 != 0) {
                    materialShapeDrawable3.setInterpolation(0.0f);
                    return;
                }
                float value13 = ((android.view.View) floatingActionButton).getScaleY();
                materialShapeDrawable3.setInterpolation(value13);
                return;
            }
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar8 = this.this$0;
            com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment bottomAppBarTopEdgeTreatment4 = com.google.android.material.bottomappbar.BottomAppBar.access$600(bottomAppBar8);
            bottomAppBarTopEdgeTreatment4.setHorizontalOffset(value2);
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar9 = this.this$0;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable4 = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar9);
            materialShapeDrawable4.invalidateSelf();
            float value14 = ((android.view.View) floatingActionButton).getTranslationY();
            float value15 = -value14;
            float value16 = Math.max(0.0f, value15);
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar10 = this.this$0;
            com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment bottomAppBarTopEdgeTreatment5 = com.google.android.material.bottomappbar.BottomAppBar.access$600(bottomAppBar10);
            float value17 = bottomAppBarTopEdgeTreatment5.getCradleVerticalOffset();
            int value18 = (value17 == value16 ? 0 : value17 > value16 ? 1 : -1);
            if (value18 == 0) {
                com.google.android.material.bottomappbar.BottomAppBar bottomAppBar11 = this.this$0;
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable5 = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar11);
                int value19 = ((android.view.View) floatingActionButton).getVisibility();
                if (value19 != 0) {
                    materialShapeDrawable5.setInterpolation(0.0f);
                    return;
                }
                float value20 = ((android.view.View) floatingActionButton).getScaleY();
                materialShapeDrawable5.setInterpolation(value20);
                return;
            }
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar12 = this.this$0;
            com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment bottomAppBarTopEdgeTreatment6 = com.google.android.material.bottomappbar.BottomAppBar.access$600(bottomAppBar12);
            bottomAppBarTopEdgeTreatment6.setCradleVerticalOffset(value16);
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar13 = this.this$0;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable6 = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar13);
            materialShapeDrawable6.invalidateSelf();
            com.google.android.material.bottomappbar.BottomAppBar bottomAppBar14 = this.this$0;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable7 = com.google.android.material.bottomappbar.BottomAppBar.access$500(bottomAppBar14);
            int value21 = ((android.view.View) floatingActionButton).getVisibility();
            if (value21 != 0) {
                materialShapeDrawable7.setInterpolation(0.0f);
                return;
            }
            float value22 = ((android.view.View) floatingActionButton).getScaleY();
            materialShapeDrawable7.setInterpolation(value22);
            return;
        }
    }
}
