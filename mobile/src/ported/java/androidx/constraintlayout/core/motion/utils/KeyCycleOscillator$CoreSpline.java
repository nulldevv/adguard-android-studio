package androidx.constraintlayout.core.motion.utils;

/** KeyCycleOscillator.java */
class KeyCycleOscillator$CoreSpline extends androidx.constraintlayout.core.motion.utils.KeyCycleOscillator {
    String type;
    int typeId;

    public KeyCycleOscillator$CoreSpline(String text) {
        super();
        this.type = text;
        int value = androidx.constraintlayout.core.motion.utils.TypedValues$Cycle.getId(text);
        this.typeId = value;
    }

    public void setProperty(androidx.constraintlayout.core.motion.MotionWidget motionWidget, float value) {
        int value2 = this.typeId;
        float value3 = this.get(value);
        motionWidget.setValue(value2, value3);
    }
}
