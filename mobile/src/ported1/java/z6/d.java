package z6;

/** AutoDismissRunnable.kt */
public final class d implements Runnable {
    public final com.skydoves.balloon.Balloon e;

    public d(com.skydoves.balloon.Balloon balloon) {
        kotlin.jvm.internal.p.g((Object) balloon, "balloon");
        this.e = balloon;
    }

    public void run() {
        com.skydoves.balloon.Balloon balloon = this.e;
        balloon.D();
    }
}
