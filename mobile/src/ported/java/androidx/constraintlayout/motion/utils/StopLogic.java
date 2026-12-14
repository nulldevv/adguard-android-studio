package androidx.constraintlayout.motion.utils;

/** StopLogic.java */
public class StopLogic extends androidx.constraintlayout.motion.widget.MotionInterpolator {
    private androidx.constraintlayout.core.motion.utils.StopEngine mEngine;
    private androidx.constraintlayout.core.motion.utils.SpringStopEngine mSpringStopEngine;
    private androidx.constraintlayout.core.motion.utils.StopLogicEngine mStopLogicEngine;

    public StopLogic() {
        super();
        androidx.constraintlayout.core.motion.utils.StopLogicEngine stopLogicEngine = new androidx.constraintlayout.core.motion.utils.StopLogicEngine();
        this.mStopLogicEngine = stopLogicEngine;
        this.mEngine = stopLogicEngine;
    }

    public void config(float value, float value2, float value3, float value4, float value5, float value6) {
        androidx.constraintlayout.core.motion.utils.StopLogicEngine stopLogicEngine = this.mStopLogicEngine;
        this.mEngine = stopLogicEngine;
        stopLogicEngine.config(value, value2, value3, value4, value5, value6);
    }

    public String debug(String text, float value) {
        androidx.constraintlayout.core.motion.utils.StopEngine stopEngine = this.mEngine;
        return stopEngine.debug(text, value);
    }

    public float getInterpolation(float value) {
        androidx.constraintlayout.core.motion.utils.StopEngine stopEngine = this.mEngine;
        return stopEngine.getInterpolation(value);
    }

    public float getVelocity() {
        androidx.constraintlayout.core.motion.utils.StopEngine stopEngine = this.mEngine;
        return stopEngine.getVelocity();
    }

    public float getVelocity(float value) {
        androidx.constraintlayout.core.motion.utils.StopEngine stopEngine = this.mEngine;
        return stopEngine.getVelocity(value);
    }

    public boolean isStopped() {
        androidx.constraintlayout.core.motion.utils.StopEngine stopEngine = this.mEngine;
        return stopEngine.isStopped();
    }

    public void springConfig(float value, float value2, float value3, float value4, float value5, float value6, float value7, int value8) {
        androidx.constraintlayout.core.motion.utils.SpringStopEngine springStopEngine = this.mSpringStopEngine;
        if (springStopEngine != null) {
            androidx.constraintlayout.core.motion.utils.SpringStopEngine springStopEngine2 = this.mSpringStopEngine;
            this.mEngine = springStopEngine2;
            springStopEngine2.springConfig(value, value2, value3, value4, value5, value6, value7, value8);
            return;
        }
        androidx.constraintlayout.core.motion.utils.SpringStopEngine springStopEngine3 = new androidx.constraintlayout.core.motion.utils.SpringStopEngine();
        this.mSpringStopEngine = springStopEngine3;
        androidx.constraintlayout.core.motion.utils.SpringStopEngine springStopEngine4 = this.mSpringStopEngine;
        this.mEngine = springStopEngine4;
        springStopEngine4.springConfig(value, value2, value3, value4, value5, value6, value7, value8);
    }
}
