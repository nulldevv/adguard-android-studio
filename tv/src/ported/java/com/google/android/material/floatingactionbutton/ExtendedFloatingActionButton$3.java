package com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$3 implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size {
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton this$0;
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size val$wrapContentSize;

    public ExtendedFloatingActionButton$3(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size) {
        this.this$0 = extendedFloatingActionButton;
        this.val$wrapContentSize = size;
    }

    public int getHeight() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        int value = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton);
        if (value != -1) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton2 = this.this$0;
            int value2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton2);
            if (value2 == 0) {
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size = this.val$wrapContentSize;
                return size.getHeight();
            }
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton3 = this.this$0;
            int value3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton3);
            if (value3 != -2) {
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton4 = this.this$0;
                return com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton4);
            }
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size2 = this.val$wrapContentSize;
            return size2.getHeight();
        }
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton5 = this.this$0;
        android.view.ViewParent viewParent = ((android.view.View) extendedFloatingActionButton5).getParent();
        boolean flag = viewParent instanceof android.view.View;
        if (flag) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton6 = this.this$0;
            android.view.ViewParent viewParent2 = ((android.view.View) extendedFloatingActionButton6).getParent();
            android.view.View view = (android.view.View) viewParent2;
            android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                int value4 = view.getPaddingTop();
                int value5 = view.getPaddingBottom();
                int value6 = (value4 + value5);
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton7 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams2 = ((android.view.View) extendedFloatingActionButton7).getLayoutParams();
                boolean flag2 = layoutParams2 instanceof android.view.ViewGroup.MarginLayoutParams;
                if (!flag2) {
                    int value7 = view.getHeight();
                    int value8 = (value7 - 0);
                    return (value8 - value6);
                }
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton8 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams3 = ((android.view.View) extendedFloatingActionButton8).getLayoutParams();
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams3;
                if (marginLayoutParams == null) {
                    int value9 = view.getHeight();
                    int value10 = (value9 - 0);
                    return (value10 - value6);
                }
                int value11 = marginLayoutParams.topMargin;
                int value12 = marginLayoutParams.bottomMargin;
                int value13 = (value11 + value12);
                int value14 = view.getHeight();
                int value15 = (value14 - value13);
                return (value15 - value6);
            }
            int value16 = layoutParams.height;
            if (value16 != -2) {
                int value17 = view.getPaddingTop();
                int value18 = view.getPaddingBottom();
                int value19 = (value17 + value18);
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton9 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams4 = ((android.view.View) extendedFloatingActionButton9).getLayoutParams();
                boolean flag3 = layoutParams4 instanceof android.view.ViewGroup.MarginLayoutParams;
                if (!flag3) {
                    int value20 = view.getHeight();
                    int value21 = (value20 - 0);
                    return (value21 - value19);
                }
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton10 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams5 = ((android.view.View) extendedFloatingActionButton10).getLayoutParams();
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams2 = (android.view.ViewGroup.MarginLayoutParams) layoutParams5;
                if (marginLayoutParams2 == null) {
                    int value22 = view.getHeight();
                    int value23 = (value22 - 0);
                    return (value23 - value19);
                }
                int value24 = marginLayoutParams2.topMargin;
                int value25 = marginLayoutParams2.bottomMargin;
                int value26 = (value24 + value25);
                int value27 = view.getHeight();
                int value28 = (value27 - value26);
                return (value28 - value19);
            }
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size3 = this.val$wrapContentSize;
            return size3.getHeight();
        }
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size4 = this.val$wrapContentSize;
        return size4.getHeight();
    }

    public android.view.ViewGroup.LayoutParams getLayoutParams() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        int value = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton);
        if (value != 0) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton2 = this.this$0;
            int value2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton2);
            return new android.view.ViewGroup.LayoutParams(-1, value2);
        }
        return new android.view.ViewGroup.LayoutParams(-1, -2);
    }

    public int getPaddingEnd() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$100(extendedFloatingActionButton);
    }

    public int getPaddingStart() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$000(extendedFloatingActionButton);
    }

    public int getWidth() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        android.view.ViewParent viewParent = ((android.view.View) extendedFloatingActionButton).getParent();
        boolean flag = viewParent instanceof android.view.View;
        if (flag) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton2 = this.this$0;
            android.view.ViewParent viewParent2 = ((android.view.View) extendedFloatingActionButton2).getParent();
            android.view.View view = (android.view.View) viewParent2;
            android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                int value = view.getPaddingLeft();
                int value2 = view.getPaddingRight();
                int value3 = (value + value2);
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton3 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams2 = ((android.view.View) extendedFloatingActionButton3).getLayoutParams();
                boolean flag2 = layoutParams2 instanceof android.view.ViewGroup.MarginLayoutParams;
                if (!flag2) {
                    int value4 = view.getWidth();
                    int value5 = (value4 - 0);
                    return (value5 - value3);
                }
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton4 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams3 = ((android.view.View) extendedFloatingActionButton4).getLayoutParams();
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams3;
                if (marginLayoutParams == null) {
                    int value6 = view.getWidth();
                    int value7 = (value6 - 0);
                    return (value7 - value3);
                }
                int value8 = marginLayoutParams.leftMargin;
                int value9 = marginLayoutParams.rightMargin;
                int value10 = (value8 + value9);
                int value11 = view.getWidth();
                int value12 = (value11 - value10);
                return (value12 - value3);
            }
            int value13 = layoutParams.width;
            if (value13 != -2) {
                int value14 = view.getPaddingLeft();
                int value15 = view.getPaddingRight();
                int value16 = (value14 + value15);
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton5 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams4 = ((android.view.View) extendedFloatingActionButton5).getLayoutParams();
                boolean flag3 = layoutParams4 instanceof android.view.ViewGroup.MarginLayoutParams;
                if (!flag3) {
                    int value17 = view.getWidth();
                    int value18 = (value17 - 0);
                    return (value18 - value16);
                }
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton6 = this.this$0;
                android.view.ViewGroup.LayoutParams layoutParams5 = ((android.view.View) extendedFloatingActionButton6).getLayoutParams();
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams2 = (android.view.ViewGroup.MarginLayoutParams) layoutParams5;
                if (marginLayoutParams2 == null) {
                    int value19 = view.getWidth();
                    int value20 = (value19 - 0);
                    return (value20 - value16);
                }
                int value21 = marginLayoutParams2.leftMargin;
                int value22 = marginLayoutParams2.rightMargin;
                int value23 = (value21 + value22);
                int value24 = view.getWidth();
                int value25 = (value24 - value23);
                return (value25 - value16);
            }
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size = this.val$wrapContentSize;
            return size.getWidth();
        }
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size2 = this.val$wrapContentSize;
        return size2.getWidth();
    }
}
