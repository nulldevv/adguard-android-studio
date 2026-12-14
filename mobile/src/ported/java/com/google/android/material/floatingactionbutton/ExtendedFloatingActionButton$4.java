package com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$4 implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size {
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton this$0;
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size val$matchParentSize;
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size val$wrapContentSize;

    public ExtendedFloatingActionButton$4(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size2) {
        this.this$0 = extendedFloatingActionButton;
        this.val$matchParentSize = size;
        this.val$wrapContentSize = size2;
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
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size3 = this.val$matchParentSize;
        return size3.getHeight();
    }

    public android.view.ViewGroup.LayoutParams getLayoutParams() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        int value = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$300(extendedFloatingActionButton);
        if (value != 0) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton2 = this.this$0;
            int value2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$300(extendedFloatingActionButton2);
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton3 = this.this$0;
            int value3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton3);
            if (value3 != 0) {
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton4 = this.this$0;
                int value4 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton4);
                return new android.view.ViewGroup.LayoutParams(value2, value4);
            }
            return new android.view.ViewGroup.LayoutParams(value2, -2);
        }
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton5 = this.this$0;
        int value5 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton5);
        if (value5 != 0) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton6 = this.this$0;
            int value6 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$200(extendedFloatingActionButton6);
            return new android.view.ViewGroup.LayoutParams(-2, value6);
        }
        return new android.view.ViewGroup.LayoutParams(-2, -2);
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
        int value = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$300(extendedFloatingActionButton);
        if (value != -1) {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton2 = this.this$0;
            int value2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$300(extendedFloatingActionButton2);
            if (value2 == 0) {
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size = this.val$wrapContentSize;
                return size.getWidth();
            }
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton3 = this.this$0;
            int value3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$300(extendedFloatingActionButton3);
            if (value3 != -2) {
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton4 = this.this$0;
                return com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$300(extendedFloatingActionButton4);
            }
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size2 = this.val$wrapContentSize;
            return size2.getWidth();
        }
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size size3 = this.val$matchParentSize;
        return size3.getWidth();
    }
}
