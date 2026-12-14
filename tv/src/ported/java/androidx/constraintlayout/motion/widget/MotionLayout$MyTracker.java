package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
class MotionLayout$MyTracker implements androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker {
    private static androidx.constraintlayout.motion.widget.MotionLayout$MyTracker me;
    android.view.VelocityTracker tracker;

    static {
        androidx.constraintlayout.motion.widget.MotionLayout$MyTracker myTracker = new androidx.constraintlayout.motion.widget.MotionLayout$MyTracker();
        me = myTracker;
    }

    private MotionLayout$MyTracker() {}

    public static androidx.constraintlayout.motion.widget.MotionLayout$MyTracker obtain() {
        androidx.constraintlayout.motion.widget.MotionLayout$MyTracker myTracker = androidx.constraintlayout.motion.widget.MotionLayout$MyTracker.me;
        android.view.VelocityTracker velocityTracker = android.view.VelocityTracker.obtain();
        myTracker.tracker = velocityTracker;
        return androidx.constraintlayout.motion.widget.MotionLayout$MyTracker.me;
    }

    public void addMovement(android.view.MotionEvent motionEvent) {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return;
        }
        velocityTracker.addMovement(motionEvent);
    }

    public void clear() {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return;
        }
        velocityTracker.clear();
    }

    public void computeCurrentVelocity(int value) {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return;
        }
        velocityTracker.computeCurrentVelocity(value);
    }

    public void computeCurrentVelocity(int value, float value2) {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return;
        }
        velocityTracker.computeCurrentVelocity(value, value2);
    }

    public float getXVelocity() {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        return velocityTracker.getXVelocity();
    }

    public float getXVelocity(int value) {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        return velocityTracker.getXVelocity(value);
    }

    public float getYVelocity() {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        return velocityTracker.getYVelocity();
    }

    public float getYVelocity(int value) {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        return this.getYVelocity(value);
    }

    public void recycle() {
        android.view.VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker == null) {
            return;
        }
        velocityTracker.recycle();
        this.tracker = null;
    }
}
