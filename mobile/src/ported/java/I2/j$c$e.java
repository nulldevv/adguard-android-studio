package I2;

/** ApplySettingsViewModel.kt */
public final class j$c$e extends I2.j$c {
    public final java.util.List b;

    public j$c$e(java.util.Map filters, java.util.List localizedFilterNames) {
        super((Object) filters, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) filters, "filters");
        kotlin.jvm.internal.p.g((Object) localizedFilterNames, "localizedFilterNames");
        this.b = localizedFilterNames;
    }

    public final java.util.List b() {
        return this.b;
    }
}
