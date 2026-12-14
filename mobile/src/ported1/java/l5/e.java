package l5;

/** SwitchAnimationStrategy.kt */
public abstract class e {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public e(float value, float value2, float value3, float value4) {
        this.a = value;
        this.b = value2;
        this.c = value3;
        this.d = value4;
    }

    public e(float value, float value2, float value3, float value4, kotlin.jvm.internal.h item) {
        this(value, value2, value3, value4);
    }

    public final float a() {
        return this.d;
    }

    public final float b() {
        return this.c;
    }

    public final float c() {
        return this.b;
    }

    public final float d() {
        return this.a;
    }
}
