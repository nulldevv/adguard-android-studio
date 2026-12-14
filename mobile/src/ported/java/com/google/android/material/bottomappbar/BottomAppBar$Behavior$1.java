package com.google.android.material.bottomappbar;

/** BottomAppBar.java */
class BottomAppBar$Behavior$1 implements android.view.View.OnLayoutChangeListener {
    final com.google.android.material.bottomappbar.BottomAppBar$Behavior this$0;

    public BottomAppBar$Behavior$1(com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior) {
        this.this$0 = behavior;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior = this.this$0;
        java.lang.ref.WeakReference weakReference = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2500(behavior);
        Object object = ((java.lang.ref.Reference) weakReference).get();
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar = (com.google.android.material.bottomappbar.BottomAppBar) object;
        if (bottomAppBar == null) {
            view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
            return;
        }
        boolean flag = view instanceof com.google.android.material.floatingactionbutton.FloatingActionButton;
        if (flag) {
            int value9 = view.getHeight();
            boolean flag2 = view instanceof com.google.android.material.floatingactionbutton.FloatingActionButton;
            if (!flag2) {
                android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams;
                com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior2 = this.this$0;
                int value10 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2700(behavior2);
                if (value10 != 0) {
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value11 = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar);
                if (value11 != 1) {
                    int value12 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = value12;
                    int value13 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = value13;
                    boolean flag3 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
                    if (!flag3) {
                        int value14 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        int value15 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                        int value16 = (value14 + value15);
                        ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = value16;
                        com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                        return;
                    }
                    int value17 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    int value18 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                    int value19 = (value17 + value18);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = value19;
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value20 = view.getMeasuredHeight();
                int value21 = (value20 - value9);
                int value22 = (value21 / 2);
                android.content.res.Resources resources = ((android.view.View) bottomAppBar).getResources();
                int value23 = com.google.android.material.R.dimen.mtrl_bottomappbar_fab_bottom_margin;
                int value24 = resources.getDimensionPixelOffset(value23);
                int value25 = (value24 - value22);
                int value26 = com.google.android.material.bottomappbar.BottomAppBar.access$2800(bottomAppBar);
                int value27 = (value26 + value25);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = value27;
                int value28 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = value28;
                int value29 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = value29;
                boolean flag4 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
                if (!flag4) {
                    int value30 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    int value31 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                    int value32 = (value30 + value31);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = value32;
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value33 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                int value34 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                int value35 = (value33 + value34);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = value35;
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = (com.google.android.material.floatingactionbutton.FloatingActionButton) view;
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior3 = this.this$0;
            android.graphics.Rect rect = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2600(behavior3);
            floatingActionButton.getMeasuredContentRect(rect);
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior4 = this.this$0;
            android.graphics.Rect rect2 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2600(behavior4);
            int value36 = rect2.height();
            bottomAppBar.setFabDiameter(value36);
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = floatingActionButton.getShapeAppearanceModel();
            com.google.android.material.shape.CornerSize cornerSize = shapeAppearanceModel.getTopLeftCornerSize();
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior5 = this.this$0;
            android.graphics.Rect rect3 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2600(behavior5);
            android.graphics.RectF rectF = new android.graphics.RectF(rect3);
            float value37 = cornerSize.getCornerSize(rectF);
            bottomAppBar.setFabCornerSize(value37);
            android.view.ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams4 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams3;
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior6 = this.this$0;
            int value38 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2700(behavior6);
            if (value38 != 0) {
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            int value39 = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar);
            if (value39 != 1) {
                int value40 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = value40;
                int value41 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = value41;
                boolean flag5 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
                if (!flag5) {
                    int value42 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                    int value43 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                    int value44 = (value42 + value43);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = value44;
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value45 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).leftMargin;
                int value46 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                int value47 = (value45 + value46);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = value47;
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            int value48 = view.getMeasuredHeight();
            int value49 = (value48 - value36);
            int value50 = (value49 / 2);
            android.content.res.Resources resources2 = ((android.view.View) bottomAppBar).getResources();
            int value51 = com.google.android.material.R.dimen.mtrl_bottomappbar_fab_bottom_margin;
            int value52 = resources2.getDimensionPixelOffset(value51);
            int value53 = (value52 - value50);
            int value54 = com.google.android.material.bottomappbar.BottomAppBar.access$2800(bottomAppBar);
            int value55 = (value54 + value53);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = value55;
            int value56 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = value56;
            int value57 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = value57;
            boolean flag6 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
            if (!flag6) {
                int value58 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                int value59 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                int value60 = (value58 + value59);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = value60;
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            int value61 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).leftMargin;
            int value62 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
            int value63 = (value61 + value62);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = value63;
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            return;
        }
        boolean flag7 = view instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
        if (flag7) {
            int value64 = view.getHeight();
            boolean flag8 = view instanceof com.google.android.material.floatingactionbutton.FloatingActionButton;
            if (!flag8) {
                android.view.ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams6 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams5;
                com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior7 = this.this$0;
                int value65 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2700(behavior7);
                if (value65 != 0) {
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value66 = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar);
                if (value66 != 1) {
                    int value67 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = value67;
                    int value68 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = value68;
                    boolean flag9 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
                    if (!flag9) {
                        int value69 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).rightMargin;
                        int value70 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                        int value71 = (value69 + value70);
                        ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = value71;
                        com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                        return;
                    }
                    int value72 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).leftMargin;
                    int value73 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                    int value74 = (value72 + value73);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = value74;
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value75 = view.getMeasuredHeight();
                int value76 = (value75 - value64);
                int value77 = (value76 / 2);
                android.content.res.Resources resources3 = ((android.view.View) bottomAppBar).getResources();
                int value78 = com.google.android.material.R.dimen.mtrl_bottomappbar_fab_bottom_margin;
                int value79 = resources3.getDimensionPixelOffset(value78);
                int value80 = (value79 - value77);
                int value81 = com.google.android.material.bottomappbar.BottomAppBar.access$2800(bottomAppBar);
                int value82 = (value81 + value80);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = value82;
                int value83 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = value83;
                int value84 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = value84;
                boolean flag10 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
                if (!flag10) {
                    int value85 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).rightMargin;
                    int value86 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                    int value87 = (value85 + value86);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = value87;
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value88 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).leftMargin;
                int value89 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                int value90 = (value88 + value89);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = value90;
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = (com.google.android.material.floatingactionbutton.FloatingActionButton) view;
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior8 = this.this$0;
            android.graphics.Rect rect4 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2600(behavior8);
            floatingActionButton2.getMeasuredContentRect(rect4);
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior9 = this.this$0;
            android.graphics.Rect rect5 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2600(behavior9);
            int value91 = rect5.height();
            bottomAppBar.setFabDiameter(value91);
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = floatingActionButton2.getShapeAppearanceModel();
            com.google.android.material.shape.CornerSize cornerSize2 = shapeAppearanceModel2.getTopLeftCornerSize();
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior10 = this.this$0;
            android.graphics.Rect rect6 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2600(behavior10);
            android.graphics.RectF rectF2 = new android.graphics.RectF(rect6);
            float value92 = cornerSize2.getCornerSize(rectF2);
            bottomAppBar.setFabCornerSize(value92);
            android.view.ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams8 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams7;
            com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior11 = this.this$0;
            int value93 = com.google.android.material.bottomappbar.BottomAppBar$Behavior.access$2700(behavior11);
            if (value93 != 0) {
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            int value94 = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar);
            if (value94 != 1) {
                int value95 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).leftMargin = value95;
                int value96 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = value96;
                boolean flag11 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
                if (!flag11) {
                    int value97 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).rightMargin;
                    int value98 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                    int value99 = (value97 + value98);
                    ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = value99;
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    return;
                }
                int value100 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).leftMargin;
                int value101 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                int value102 = (value100 + value101);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).leftMargin = value102;
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            int value103 = view.getMeasuredHeight();
            int value104 = (value103 - value91);
            int value105 = (value104 / 2);
            android.content.res.Resources resources4 = ((android.view.View) bottomAppBar).getResources();
            int value106 = com.google.android.material.R.dimen.mtrl_bottomappbar_fab_bottom_margin;
            int value107 = resources4.getDimensionPixelOffset(value106);
            int value108 = (value107 - value105);
            int value109 = com.google.android.material.bottomappbar.BottomAppBar.access$2800(bottomAppBar);
            int value110 = (value109 + value108);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin = value110;
            int value111 = com.google.android.material.bottomappbar.BottomAppBar.access$2900(bottomAppBar);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).leftMargin = value111;
            int value112 = com.google.android.material.bottomappbar.BottomAppBar.access$3000(bottomAppBar);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = value112;
            boolean flag12 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
            if (!flag12) {
                int value113 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).rightMargin;
                int value114 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
                int value115 = (value113 + value114);
                ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = value115;
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                return;
            }
            int value116 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).leftMargin;
            int value117 = com.google.android.material.bottomappbar.BottomAppBar.access$3100(bottomAppBar);
            int value118 = (value116 + value117);
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams8).leftMargin = value118;
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            return;
        }
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
    }
}
