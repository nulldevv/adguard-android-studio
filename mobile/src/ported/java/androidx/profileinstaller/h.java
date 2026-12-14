package androidx.profileinstaller;

/** R8$$SyntheticClass */
public final class h implements android.view.Choreographer.FrameCallback {
    public final Runnable e;

    public h(Runnable runnable) {
        this.e = runnable;
    }

    public final void doFrame(long value) {
        Runnable runnable = this.e;
        androidx.profileinstaller.ProfileInstallerInitializer$Choreographer16Impl.a(runnable, value);
    }
}
