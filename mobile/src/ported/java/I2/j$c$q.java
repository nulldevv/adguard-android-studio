package I2;

/** ApplySettingsViewModel.kt */
public final class j$c$q extends I2.j$c {
    public com.adguard.android.management.filtering.StealthModeLevel b;

    public j$c$q(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel) {
        this(stealthModeLevel, stealthModeLevel);
    }

    public j$c$q(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel2) {
        super((Object) stealthModeLevel, (kotlin.jvm.internal.h) null);
        this.b = stealthModeLevel2;
    }

    public final com.adguard.android.management.filtering.StealthModeLevel b() {
        return this.b;
    }

    public final void c(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel) {
        this.b = stealthModeLevel;
    }
}
