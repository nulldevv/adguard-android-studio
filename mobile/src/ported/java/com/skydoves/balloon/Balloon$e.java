package com.skydoves.balloon;

/** ViewExtension.kt */
public final class Balloon$e implements Runnable {
    public final android.view.View e;
    public final long i;
    public final t7.a j;

    public Balloon$e(android.view.View view, long value, t7.a item) {
        this.e = view;
        this.i = value;
        this.j = item;
    }

    public final void run() {
        android.view.View view = this.e;
        boolean flag = view.isAttachedToWindow();
        if (!flag) {
            return;
        }
        android.view.View view2 = this.e;
        int value = view2.getLeft();
        android.view.View view3 = this.e;
        int value2 = view3.getRight();
        int value3 = (value + value2);
        int value4 = (value3 / 2);
        android.view.View view4 = this.e;
        int value5 = view4.getTop();
        android.view.View view5 = this.e;
        int value6 = view5.getBottom();
        int value7 = (value5 + value6);
        int value8 = (value7 / 2);
        android.view.View view6 = this.e;
        int value9 = view6.getWidth();
        android.view.View view7 = this.e;
        int value10 = view7.getHeight();
        int value11 = Math.max(value9, value10);
        float value12 = (float) value11;
        android.animation.Animator animator = android.view.ViewAnimationUtils.createCircularReveal(view2, value4, value8, value12, 0.0f);
        long value13 = this.i;
        animator.setDuration(value13);
        animator.start();
        com.skydoves.balloon.Balloon$e$a item = new com.skydoves.balloon.Balloon$e$a(this);
        animator.addListener((android.animation.Animator.AnimatorListener) item);
    }
}
