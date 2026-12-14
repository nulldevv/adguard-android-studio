package B6;

/** ViewExtension.kt */
public final class e$a implements Runnable {
    public final android.view.View e;
    public final long i;

    public e$a(android.view.View view, long value) {
        this.e = view;
        this.i = value;
    }

    public final void run() {
        android.view.View view = this.e;
        boolean flag = view.isAttachedToWindow();
        if (!flag) {
            return;
        }
        android.view.View view2 = this.e;
        view2.setVisibility(0);
        android.view.View view3 = this.e;
        int value = view3.getLeft();
        android.view.View view4 = this.e;
        int value2 = view4.getRight();
        int value3 = (value + value2);
        int value4 = (value3 / 2);
        android.view.View view5 = this.e;
        int value5 = view5.getTop();
        android.view.View view6 = this.e;
        int value6 = view6.getBottom();
        int value7 = (value5 + value6);
        int value8 = (value7 / 2);
        android.view.View view7 = this.e;
        int value9 = view7.getWidth();
        android.view.View view8 = this.e;
        int value10 = view8.getHeight();
        int value11 = Math.max(value9, value10);
        float value12 = (float) value11;
        android.animation.Animator animator = android.view.ViewAnimationUtils.createCircularReveal(view3, value4, value8, 0.0f, value12);
        long value13 = this.i;
        animator.setDuration(value13);
        animator.start();
    }
}
