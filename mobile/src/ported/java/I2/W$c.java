package I2;

/** QuickActionsViewModel.kt */
public enum W$c {
    HasNoAccessToWiFiDueToGlobalRule(false),
    HasNoAccessToCellularDueToGlobalRule(false),
    HasAccessToWiFiDueToGlobalRule(true),
    HasAccessToCellularDueToGlobalRule(true),
    HasNoAccessToWiFiDueToCustomRule(false),
    HasNoAccessToCellularDueToCustomRule(false),
    HasAccessToWiFiDueToCustomRule(true),
    HasAccessToCellularDueToCustomRule(true),
    HasAccessToCellularDueToTemporarilyUnblock(true),
    HasAccessToWiFiDueToTemporarilyUnblock(true);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final boolean hasAccess;

    W$c(boolean hasAccess) {
        this.hasAccess = hasAccess;
    }

    public static m7.a getEntries() {
        return I2.W$c.$ENTRIES;
    }

    public final boolean getHasAccess() {
        return this.hasAccess;
    }
}
