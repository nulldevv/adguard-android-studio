package I2;

/** XiaomiBackgroundPermissionViewModel.kt */
public final class e0 extends androidx.lifecycle.ViewModel {
    public final j1.c a;

    public e0(j1.c uiSettingsManager) {
        super();
        kotlin.jvm.internal.p.g((Object) uiSettingsManager, "uiSettingsManager");
        this.a = uiSettingsManager;
    }

    public final void a(boolean flag) {
        j1.c item = this.a;
        item.K6(flag);
    }
}
