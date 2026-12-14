package com.google.android.material.dialog;

/** InsetDialogOnTouchListener.java */
public class InsetDialogOnTouchListener implements android.view.View.OnTouchListener {
    private final android.app.Dialog dialog;
    private final int leftInset;
    private final int prePieSlop;
    private final int topInset;

    public InsetDialogOnTouchListener(android.app.Dialog dialog, android.graphics.Rect rect) {
        this.dialog = dialog;
        int value = rect.left;
        this.leftInset = value;
        int value2 = rect.top;
        this.topInset = value2;
        android.content.Context context = dialog.getContext();
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(context);
        int value3 = viewConfiguration.getScaledWindowTouchSlop();
        this.prePieSlop = value3;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        android.view.View view2 = view.findViewById(0x1020002);
        int value = this.leftInset;
        int value2 = view2.getLeft();
        int value3 = (value + value2);
        int value4 = view2.getWidth();
        int value5 = (value4 + value3);
        int value6 = this.topInset;
        int value7 = view2.getTop();
        int value8 = (value6 + value7);
        int value9 = view2.getHeight();
        int value10 = (value9 + value8);
        float value11 = (float) value3;
        float value12 = (float) value8;
        float value13 = (float) value5;
        float value14 = (float) value10;
        android.graphics.RectF rectF = new android.graphics.RectF(value11, value12, value13, value14);
        float value15 = motionEvent.getX();
        float value16 = motionEvent.getY();
        boolean flag = rectF.contains(value15, value16);
        if (!flag) {
            android.view.MotionEvent motionEvent2 = android.view.MotionEvent.obtain(motionEvent);
            int value17 = motionEvent.getAction();
            if (value17 != 1) {
                view.performClick();
                android.app.Dialog dialog2 = this.dialog;
                return dialog2.onTouchEvent(motionEvent2);
            }
            motionEvent2.setAction(4);
            view.performClick();
            android.app.Dialog dialog3 = this.dialog;
            return dialog3.onTouchEvent(motionEvent2);
        }
        return false;
    }
}
