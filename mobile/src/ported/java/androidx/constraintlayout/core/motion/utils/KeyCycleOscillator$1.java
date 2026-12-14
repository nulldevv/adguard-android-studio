package androidx.constraintlayout.core.motion.utils;

/** KeyCycleOscillator.java */
class KeyCycleOscillator$1 implements java.util.Comparator {
    final androidx.constraintlayout.core.motion.utils.KeyCycleOscillator this$0;

    public KeyCycleOscillator$1(androidx.constraintlayout.core.motion.utils.KeyCycleOscillator keyCycleOscillator) {
        this.this$0 = keyCycleOscillator;
    }

    public int compare(androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint wavePoint, androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint wavePoint2) {
        int value = wavePoint.mPosition;
        int value2 = wavePoint2.mPosition;
        return Integer.compare(value, value2);
    }

    public int compare(Object object, Object object2) {
        androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint wavePoint = (androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) object;
        androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint wavePoint2 = (androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) object2;
        return this.compare(wavePoint, wavePoint2);
    }
}
