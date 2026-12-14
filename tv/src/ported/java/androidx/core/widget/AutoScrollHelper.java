package androidx.core.widget;

/** AutoScrollHelper.java */
public abstract class AutoScrollHelper implements android.view.View.OnTouchListener {
    private static final int DEFAULT_ACTIVATION_DELAY;
    private static final int DEFAULT_EDGE_TYPE = 1;
    private static final float DEFAULT_MAXIMUM_EDGE = 3.4028235E38f;
    private static final int DEFAULT_MAXIMUM_VELOCITY_DIPS = 1575;
    private static final int DEFAULT_MINIMUM_VELOCITY_DIPS = 315;
    private static final int DEFAULT_RAMP_DOWN_DURATION = 500;
    private static final int DEFAULT_RAMP_UP_DURATION = 500;
    private static final float DEFAULT_RELATIVE_EDGE = 0.2f;
    private static final float DEFAULT_RELATIVE_VELOCITY = 1.0f;
    public static final int EDGE_TYPE_INSIDE = 0;
    public static final int EDGE_TYPE_INSIDE_EXTEND = 1;
    public static final int EDGE_TYPE_OUTSIDE = 2;
    private static final int HORIZONTAL = 0;
    public static final float NO_MAX = 3.4028235E38f;
    public static final float NO_MIN = 0.0f;
    public static final float RELATIVE_UNSPECIFIED = 0.0f;
    private static final int VERTICAL = 1;
    private int mActivationDelay;
    private boolean mAlreadyDelayed;
    boolean mAnimating;
    private final android.view.animation.Interpolator mEdgeInterpolator;
    private int mEdgeType;
    private boolean mEnabled;
    private boolean mExclusive;
    private float[] mMaximumEdges;
    private float[] mMaximumVelocity;
    private float[] mMinimumVelocity;
    boolean mNeedsCancel;
    boolean mNeedsReset;
    private float[] mRelativeEdges;
    private float[] mRelativeVelocity;
    private Runnable mRunnable;
    final androidx.core.widget.AutoScrollHelper$ClampedScroller mScroller;
    final android.view.View mTarget;

    static {
        int value = android.view.ViewConfiguration.getTapTimeout();
        DEFAULT_ACTIVATION_DELAY = value;
    }

    public AutoScrollHelper(android.view.View view) {
        androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = new androidx.core.widget.AutoScrollHelper$ClampedScroller();
        this.mScroller = clampedScroller;
        android.view.animation.AccelerateInterpolator accelerateInterpolator = new android.view.animation.AccelerateInterpolator();
        this.mEdgeInterpolator = accelerateInterpolator;
        float[] array = new float[2];
        array[0] = 0.0f;
        array[1] = 0.0f;
        this.mRelativeEdges = array;
        float[] array2 = new float[2];
        array2[0] = 3.4028234663852886e+38f;
        array2[1] = 3.4028234663852886e+38f;
        this.mMaximumEdges = array2;
        float[] array3 = new float[2];
        array3[0] = 0.0f;
        array3[1] = 0.0f;
        this.mRelativeVelocity = array3;
        float[] array4 = new float[2];
        array4[0] = 0.0f;
        array4[1] = 0.0f;
        this.mMinimumVelocity = array4;
        float[] array5 = new float[2];
        array5[0] = 3.4028234663852886e+38f;
        array5[1] = 3.4028234663852886e+38f;
        this.mMaximumVelocity = array5;
        this.mTarget = view;
        android.content.res.Resources resources = android.content.res.Resources.getSystem();
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float value = displayMetrics.density;
        float value2 = (1575.0f * value);
        float value3 = (value2 + 0.5f);
        int value4 = (int) value3;
        float value5 = (value * 315.0f);
        float value6 = (value5 + 0.5f);
        int value7 = (int) value6;
        float value8 = (float) value4;
        this.setMaximumVelocity(value8, value8);
        float value9 = (float) value7;
        this.setMinimumVelocity(value9, value9);
        this.setEdgeType(1);
        this.setMaximumEdges(3.4028234663852886e+38f, 3.4028234663852886e+38f);
        this.setRelativeEdges(0.20000000298023224f, 0.20000000298023224f);
        this.setRelativeVelocity(1.0f, 1.0f);
        int value10 = androidx.core.widget.AutoScrollHelper.DEFAULT_ACTIVATION_DELAY;
        this.setActivationDelay(value10);
        this.setRampUpDuration(500);
        this.setRampDownDuration(500);
    }

    private float computeTargetVelocity(int value, float value2, float value3, float value4) {
        float[] array = this.mRelativeEdges;
        float value5 = array[value];
        float[] array2 = this.mMaximumEdges;
        float value6 = array2[value];
        float value7 = this.getEdgeValue(value5, value3, value6, value2);
        int value8 = (value7 == 0.0f ? 0 : value7 > 0.0f ? 1 : -1);
        if (value8 != 0) {
            float[] array3 = this.mRelativeVelocity;
            float value9 = array3[value];
            float[] array4 = this.mMinimumVelocity;
            float value10 = array4[value];
            float[] array5 = this.mMaximumVelocity;
            float value11 = array5[value];
            float value12 = (value9 * value4);
            if (value8 <= 0) {
                float value13 = -value7;
                float value14 = (value13 * value12);
                float value15 = androidx.core.widget.AutoScrollHelper.constrain(value14, value10, value11);
                return -value15;
            }
            float value16 = (value7 * value12);
            return androidx.core.widget.AutoScrollHelper.constrain(value16, value10, value11);
        }
        return 0.0f;
    }

    public static float constrain(float value, float value2, float value3) {
        int value4 = (value == value3 ? 0 : value > value3 ? 1 : -1);
        if (value4 <= 0) {
            int value5 = (value == value2 ? 0 : value < value2 ? -1 : 1);
            if (value5 >= 0) {
                return value;
            }
            return value2;
        }
        return value3;
    }

    public static int constrain(int value, int value2, int value3) {
        if (value <= value3) {
            if (value >= value2) {
                return value;
            }
            return value2;
        }
        return value3;
    }

    private float constrainEdgeValue(float value, float value2) {
        int value3 = (value2 == 0.0f ? 0 : value2 > 0.0f ? 1 : -1);
        if (value3 != 0) {
            int value4 = this.mEdgeType;
            if (value4 == 0) {
                int value5 = (value == value2 ? 0 : value < value2 ? -1 : 1);
                if (value5 >= 0) {
                    return 0.0f;
                }
                int value6 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
                if (value6 < 0) {
                    boolean flag = this.mAnimating;
                    if (!flag) {
                        return 0.0f;
                    }
                    if (value4 != 1) {
                        return 0.0f;
                    }
                    return 1.0f;
                }
                float value7 = (value / value2);
                return (1.0f - value7);
            }
            if (value4 == 1) {
                int value8 = (value == value2 ? 0 : value < value2 ? -1 : 1);
                if (value8 >= 0) {
                    return 0.0f;
                }
                int value9 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
                if (value9 < 0) {
                    boolean flag2 = this.mAnimating;
                    if (!flag2) {
                        return 0.0f;
                    }
                    if (value4 != 1) {
                        return 0.0f;
                    }
                    return 1.0f;
                }
                float value10 = (value / value2);
                return (1.0f - value10);
            }
            if (value4 == 2) {
                int value11 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
                if (value11 >= 0) {
                    return 0.0f;
                }
                float value12 = -value2;
                return (value / value12);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    private float getEdgeValue(float value, float value2, float value3, float value4) {
        float value5 = (value * value2);
        float value6 = androidx.core.widget.AutoScrollHelper.constrain(value5, 0.0f, value3);
        float value7 = this.constrainEdgeValue(value4, value6);
        float value8 = (value2 - value4);
        float value9 = this.constrainEdgeValue(value8, value6);
        float value10 = (value9 - value7);
        int value11 = (value10 == 0.0f ? 0 : value10 < 0.0f ? -1 : 1);
        if (value11 >= 0) {
            int value12 = (value10 == 0.0f ? 0 : value10 > 0.0f ? 1 : -1);
            if (value12 <= 0) {
                return 0.0f;
            }
            android.view.animation.Interpolator interpolator = this.mEdgeInterpolator;
            float value13 = ((android.animation.TimeInterpolator) interpolator).getInterpolation(value10);
            return androidx.core.widget.AutoScrollHelper.constrain(value13, -1.0f, 1.0f);
        }
        android.view.animation.Interpolator interpolator2 = this.mEdgeInterpolator;
        float value14 = -value10;
        float value15 = ((android.animation.TimeInterpolator) interpolator2).getInterpolation(value14);
        float value16 = -value15;
        return androidx.core.widget.AutoScrollHelper.constrain(value16, -1.0f, 1.0f);
    }

    private void requestStop() {
        boolean flag = this.mNeedsReset;
        if (!flag) {
            androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = this.mScroller;
            clampedScroller.requestStop();
            return;
        }
        this.mAnimating = false;
    }

    private void startAnimating() {
        Runnable runnable = this.mRunnable;
        if (runnable != null) {
            this.mAnimating = true;
            this.mNeedsReset = true;
            boolean flag = this.mAlreadyDelayed;
            if (flag) {
                Runnable runnable2 = this.mRunnable;
                runnable2.run();
                this.mAlreadyDelayed = true;
                return;
            }
            int value = this.mActivationDelay;
            if (value <= 0) {
                Runnable runnable3 = this.mRunnable;
                runnable3.run();
                this.mAlreadyDelayed = true;
                return;
            }
            android.view.View view = this.mTarget;
            Runnable runnable4 = this.mRunnable;
            long value2 = (long) value;
            androidx.core.view.ViewCompat.postOnAnimationDelayed(view, runnable4, value2);
            this.mAlreadyDelayed = true;
            return;
        }
        androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable scrollAnimationRunnable = new androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable(this);
        this.mRunnable = scrollAnimationRunnable;
        this.mAnimating = true;
        this.mNeedsReset = true;
        boolean flag2 = this.mAlreadyDelayed;
        if (flag2) {
            Runnable runnable5 = this.mRunnable;
            runnable5.run();
            this.mAlreadyDelayed = true;
            return;
        }
        int value3 = this.mActivationDelay;
        if (value3 <= 0) {
            Runnable runnable6 = this.mRunnable;
            runnable6.run();
            this.mAlreadyDelayed = true;
            return;
        }
        android.view.View view2 = this.mTarget;
        Runnable runnable7 = this.mRunnable;
        long value4 = (long) value3;
        androidx.core.view.ViewCompat.postOnAnimationDelayed(view2, runnable7, value4);
        this.mAlreadyDelayed = true;
    }

    public abstract boolean canTargetScrollHorizontally(int value);

    public abstract boolean canTargetScrollVertically(int value);

    public void cancelTargetTouch() {
        long value = android.os.SystemClock.uptimeMillis();
        android.view.MotionEvent motionEvent = android.view.MotionEvent.obtain(value, value, 3, 0.0f, 0.0f, 0);
        android.view.View view = this.mTarget;
        view.onTouchEvent(motionEvent);
        motionEvent.recycle();
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public boolean isExclusive() {
        return this.mExclusive;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        boolean flag = this.mEnabled;
        if (flag) {
            int value = motionEvent.getActionMasked();
            if (value == 0) {
                this.mNeedsCancel = true;
                this.mAlreadyDelayed = false;
                float value2 = motionEvent.getX();
                int value3 = view.getWidth();
                float value4 = (float) value3;
                android.view.View view2 = this.mTarget;
                int value5 = view2.getWidth();
                float value6 = (float) value5;
                float value7 = this.computeTargetVelocity(0, value2, value4, value6);
                float value8 = motionEvent.getY();
                int value9 = view.getHeight();
                float value10 = (float) value9;
                android.view.View view3 = this.mTarget;
                int value11 = view3.getHeight();
                float value12 = (float) value11;
                float value13 = this.computeTargetVelocity(1, value8, value10, value12);
                androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = this.mScroller;
                clampedScroller.setTargetVelocity(value7, value13);
                boolean flag2 = this.mAnimating;
                if (flag2) {
                    boolean flag3 = this.mExclusive;
                    if (!flag3) {
                        return false;
                    }
                    boolean flag4 = this.mAnimating;
                    if (!flag4) {
                        return false;
                    }
                    return true;
                }
                boolean flag5 = this.shouldAnimate();
                if (!flag5) {
                    boolean flag6 = this.mExclusive;
                    if (!flag6) {
                        return false;
                    }
                    boolean flag7 = this.mAnimating;
                    if (!flag7) {
                        return false;
                    }
                    return true;
                }
                this.startAnimating();
                boolean flag8 = this.mExclusive;
                if (!flag8) {
                    return false;
                }
                boolean flag9 = this.mAnimating;
                if (!flag9) {
                    return false;
                }
                return true;
            }
            if (value == 1) {
                this.requestStop();
                boolean flag10 = this.mExclusive;
                if (!flag10) {
                    return false;
                }
                boolean flag11 = this.mAnimating;
                if (!flag11) {
                    return false;
                }
                return true;
            }
            if (value == 2) {
                float value14 = motionEvent.getX();
                int value15 = view.getWidth();
                float value16 = (float) value15;
                android.view.View view4 = this.mTarget;
                int value17 = view4.getWidth();
                float value18 = (float) value17;
                float value19 = this.computeTargetVelocity(0, value14, value16, value18);
                float value20 = motionEvent.getY();
                int value21 = view.getHeight();
                float value22 = (float) value21;
                android.view.View view5 = this.mTarget;
                int value23 = view5.getHeight();
                float value24 = (float) value23;
                float value25 = this.computeTargetVelocity(1, value20, value22, value24);
                androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller2 = this.mScroller;
                clampedScroller2.setTargetVelocity(value19, value25);
                boolean flag12 = this.mAnimating;
                if (flag12) {
                    boolean flag13 = this.mExclusive;
                    if (!flag13) {
                        return false;
                    }
                    boolean flag14 = this.mAnimating;
                    if (!flag14) {
                        return false;
                    }
                    return true;
                }
                boolean flag15 = this.shouldAnimate();
                if (!flag15) {
                    boolean flag16 = this.mExclusive;
                    if (!flag16) {
                        return false;
                    }
                    boolean flag17 = this.mAnimating;
                    if (!flag17) {
                        return false;
                    }
                    return true;
                }
                this.startAnimating();
                boolean flag18 = this.mExclusive;
                if (!flag18) {
                    return false;
                }
                boolean flag19 = this.mAnimating;
                if (!flag19) {
                    return false;
                }
                return true;
            }
            if (value == 3) {
                this.requestStop();
                boolean flag20 = this.mExclusive;
                if (!flag20) {
                    return false;
                }
                boolean flag21 = this.mAnimating;
                if (!flag21) {
                    return false;
                }
                return true;
            }
            boolean flag22 = this.mExclusive;
            if (!flag22) {
                return false;
            }
            boolean flag23 = this.mAnimating;
            if (!flag23) {
                return false;
            }
            return true;
        }
        return false;
    }

    public abstract void scrollTargetBy(int value, int value2);

    public androidx.core.widget.AutoScrollHelper setActivationDelay(int value) {
        this.mActivationDelay = value;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setEdgeType(int value) {
        this.mEdgeType = value;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setEnabled(boolean flag) {
        boolean flag2 = this.mEnabled;
        if (!flag2) {
            this.mEnabled = flag;
            return this;
        }
        if (flag) {
            this.mEnabled = flag;
            return this;
        }
        this.requestStop();
        this.mEnabled = flag;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setExclusive(boolean flag) {
        this.mExclusive = flag;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setMaximumEdges(float value, float value2) {
        float[] array = this.mMaximumEdges;
        array[0] = value;
        array[1] = value2;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setMaximumVelocity(float value, float value2) {
        float[] array = this.mMaximumVelocity;
        float value3 = (value / 1000.0f);
        array[0] = value3;
        float value4 = (value2 / 1000.0f);
        array[1] = value4;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setMinimumVelocity(float value, float value2) {
        float[] array = this.mMinimumVelocity;
        float value3 = (value / 1000.0f);
        array[0] = value3;
        float value4 = (value2 / 1000.0f);
        array[1] = value4;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setRampDownDuration(int value) {
        androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = this.mScroller;
        clampedScroller.setRampDownDuration(value);
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setRampUpDuration(int value) {
        androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = this.mScroller;
        clampedScroller.setRampUpDuration(value);
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setRelativeEdges(float value, float value2) {
        float[] array = this.mRelativeEdges;
        array[0] = value;
        array[1] = value2;
        return this;
    }

    public androidx.core.widget.AutoScrollHelper setRelativeVelocity(float value, float value2) {
        float[] array = this.mRelativeVelocity;
        float value3 = (value / 1000.0f);
        array[0] = value3;
        float value4 = (value2 / 1000.0f);
        array[1] = value4;
        return this;
    }

    public boolean shouldAnimate() {
        androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = this.mScroller;
        int value = clampedScroller.getVerticalDirection();
        int value2 = clampedScroller.getHorizontalDirection();
        if (value == 0) {
            if (value2 == 0) {
                return false;
            }
            boolean flag = this.canTargetScrollHorizontally(value2);
            if (!flag) {
                return false;
            }
            return true;
        }
        boolean flag2 = this.canTargetScrollVertically(value);
        if (flag2) {
            return true;
        }
        if (value2 == 0) {
            return false;
        }
        boolean flag3 = this.canTargetScrollHorizontally(value2);
        if (!flag3) {
            return false;
        }
        return true;
    }
}
