package androidx.appcompat.graphics.drawable;

/** AnimatedStateListDrawableCompat.java */
abstract class AnimatedStateListDrawableCompat$Transition {
    private AnimatedStateListDrawableCompat$Transition() {}

    public AnimatedStateListDrawableCompat$Transition(androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$1 item) {
        this();
    }

    public boolean canReverse() {
        return false;
    }

    public void reverse() {

    }

    public abstract void start();

    public abstract void stop();
}
