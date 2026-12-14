package androidx.constraintlayout.core.motion.utils;

/** KeyCycleOscillator.java */
public class KeyCycleOscillator$PathRotateSet extends androidx.constraintlayout.core.motion.utils.KeyCycleOscillator {
    String type;
    int typeId;

    public KeyCycleOscillator$PathRotateSet(String text) {
        super();
        this.type = text;
        int value = androidx.constraintlayout.core.motion.utils.TypedValues$Cycle.getId(text);
        this.typeId = value;
    }

    public void setPathRotate(androidx.constraintlayout.core.motion.MotionWidget motionWidget, float value, double value2, double value3) {
        float value4 = this.get(value);
        double value5 = Math.atan2(value3, value2);
        double value6 = Math.toDegrees(value5);
        float value7 = (float) value6;
        float value8 = (value4 + value7);
        motionWidget.setRotationZ(value8);
    }

    public void setProperty(androidx.constraintlayout.core.motion.MotionWidget motionWidget, float value) {
        int value2 = this.typeId;
        float value3 = this.get(value);
        motionWidget.setValue(value2, value3);
    }
}
