package I2;

/** HomeViewModel.kt */
public final class G$m {
    public final T0.i a;
    public final I2.G$f b;
    public final I2.G$o c;
    public final boolean d;

    public G$m(T0.i stateInfo, I2.G$f applyingChangesReason, I2.G$o trialStatus, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stateInfo, "stateInfo");
        kotlin.jvm.internal.p.g((Object) applyingChangesReason, "applyingChangesReason");
        kotlin.jvm.internal.p.g((Object) trialStatus, "trialStatus");
        this.a = stateInfo;
        this.b = applyingChangesReason;
        this.c = trialStatus;
        this.d = flag;
    }

    public G$m(T0.i item, I2.G$f item2, I2.G$o item3, boolean flag, int value, kotlin.jvm.internal.h item4) {
        this(item, item2, item3, ((value & 8) != 0 ? false : flag));
    }

    public final I2.G$f a() {
        return this.b;
    }

    public final boolean b() {
        return this.d;
    }

    public final T0.i c() {
        return this.a;
    }

    public final I2.G$o d() {
        return this.c;
    }
}
