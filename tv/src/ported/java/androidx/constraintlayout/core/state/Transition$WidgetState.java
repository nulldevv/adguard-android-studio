package androidx.constraintlayout.core.state;

/** Transition.java */
class Transition$WidgetState {
    androidx.constraintlayout.core.state.WidgetFrame end;
    androidx.constraintlayout.core.state.WidgetFrame interpolated;
    androidx.constraintlayout.core.motion.Motion motionControl;
    androidx.constraintlayout.core.motion.MotionWidget motionWidgetEnd;
    androidx.constraintlayout.core.motion.MotionWidget motionWidgetInterpolated;
    androidx.constraintlayout.core.motion.MotionWidget motionWidgetStart;
    androidx.constraintlayout.core.motion.utils.KeyCache myKeyCache;
    int myParentHeight;
    int myParentWidth;
    androidx.constraintlayout.core.state.WidgetFrame start;

    public Transition$WidgetState() {
        androidx.constraintlayout.core.motion.utils.KeyCache keyCache = new androidx.constraintlayout.core.motion.utils.KeyCache();
        this.myKeyCache = keyCache;
        this.myParentHeight = -1;
        this.myParentWidth = -1;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame = new androidx.constraintlayout.core.state.WidgetFrame();
        this.start = widgetFrame;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame2 = new androidx.constraintlayout.core.state.WidgetFrame();
        this.end = widgetFrame2;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame3 = new androidx.constraintlayout.core.state.WidgetFrame();
        this.interpolated = widgetFrame3;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame4 = this.start;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget = new androidx.constraintlayout.core.motion.MotionWidget(widgetFrame4);
        this.motionWidgetStart = motionWidget;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame5 = this.end;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget2 = new androidx.constraintlayout.core.motion.MotionWidget(widgetFrame5);
        this.motionWidgetEnd = motionWidget2;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame6 = this.interpolated;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget3 = new androidx.constraintlayout.core.motion.MotionWidget(widgetFrame6);
        this.motionWidgetInterpolated = motionWidget3;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget4 = this.motionWidgetStart;
        androidx.constraintlayout.core.motion.Motion motion = new androidx.constraintlayout.core.motion.Motion(motionWidget4);
        this.motionControl = motion;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget5 = this.motionWidgetStart;
        motion.setStart(motionWidget5);
        androidx.constraintlayout.core.motion.Motion motion2 = this.motionControl;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget6 = this.motionWidgetEnd;
        motion2.setEnd(motionWidget6);
    }

    public androidx.constraintlayout.core.state.WidgetFrame getFrame(int value) {
        if (value != 0) {
            if (value != 1) {
                return this.interpolated;
            }
            return this.end;
        }
        return this.start;
    }

    public void interpolate(int value, int value2, float value3, androidx.constraintlayout.core.state.Transition transition) {
        this.myParentHeight = value2;
        this.myParentWidth = value;
        androidx.constraintlayout.core.motion.Motion motion = this.motionControl;
        long value4 = System.nanoTime();
        motion.setup(value, value2, 1.0f, value4);
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame = this.interpolated;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame2 = this.start;
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame3 = this.end;
        androidx.constraintlayout.core.state.WidgetFrame.interpolate(value, value2, widgetFrame, widgetFrame2, widgetFrame3, transition, value3);
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame4 = this.interpolated;
        widgetFrame4.interpolatedPos = value3;
        androidx.constraintlayout.core.motion.Motion motion2 = this.motionControl;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget = this.motionWidgetInterpolated;
        long value5 = System.nanoTime();
        androidx.constraintlayout.core.motion.utils.KeyCache keyCache = this.myKeyCache;
        motion2.interpolate(motionWidget, value3, value5, keyCache);
    }

    public void setKeyAttribute(androidx.constraintlayout.core.motion.utils.TypedBundle typedBundle) {
        androidx.constraintlayout.core.motion.key.MotionKeyAttributes motionKeyAttributes = new androidx.constraintlayout.core.motion.key.MotionKeyAttributes();
        typedBundle.applyDelta((androidx.constraintlayout.core.motion.utils.TypedValues) motionKeyAttributes);
        androidx.constraintlayout.core.motion.Motion motion = this.motionControl;
        motion.addKey((androidx.constraintlayout.core.motion.key.MotionKey) motionKeyAttributes);
    }

    public void setKeyCycle(androidx.constraintlayout.core.motion.utils.TypedBundle typedBundle) {
        androidx.constraintlayout.core.motion.key.MotionKeyCycle motionKeyCycle = new androidx.constraintlayout.core.motion.key.MotionKeyCycle();
        typedBundle.applyDelta((androidx.constraintlayout.core.motion.utils.TypedValues) motionKeyCycle);
        androidx.constraintlayout.core.motion.Motion motion = this.motionControl;
        motion.addKey((androidx.constraintlayout.core.motion.key.MotionKey) motionKeyCycle);
    }

    public void setKeyPosition(androidx.constraintlayout.core.motion.utils.TypedBundle typedBundle) {
        androidx.constraintlayout.core.motion.key.MotionKeyPosition motionKeyPosition = new androidx.constraintlayout.core.motion.key.MotionKeyPosition();
        typedBundle.applyDelta((androidx.constraintlayout.core.motion.utils.TypedValues) motionKeyPosition);
        androidx.constraintlayout.core.motion.Motion motion = this.motionControl;
        motion.addKey((androidx.constraintlayout.core.motion.key.MotionKey) motionKeyPosition);
    }

    public void update(androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget, int value) {
        if (value != 0) {
            if (value != 1) {
                this.myParentWidth = -1;
                return;
            }
            androidx.constraintlayout.core.state.WidgetFrame widgetFrame = this.end;
            widgetFrame.update(constraintWidget);
            androidx.constraintlayout.core.motion.Motion motion = this.motionControl;
            androidx.constraintlayout.core.motion.MotionWidget motionWidget = this.motionWidgetEnd;
            motion.setEnd(motionWidget);
            this.myParentWidth = -1;
            return;
        }
        androidx.constraintlayout.core.state.WidgetFrame widgetFrame2 = this.start;
        widgetFrame2.update(constraintWidget);
        androidx.constraintlayout.core.motion.Motion motion2 = this.motionControl;
        androidx.constraintlayout.core.motion.MotionWidget motionWidget2 = this.motionWidgetStart;
        motion2.setStart(motionWidget2);
        this.myParentWidth = -1;
    }
}
