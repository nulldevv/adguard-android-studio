package l5;

/** CompositionSlot.kt */
public enum a {
    Default,
    Pause;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return l5.a.$ENTRIES;
    }

    public final l5.d swapTiming(l5.a to) {
        kotlin.jvm.internal.p.g((Object) to, "to");
        if (this != to) {
            l5.a item = l5.a.Default;
            if (to == item) {
                return l5.d.Deferred;
            }
            l5.d item2 = l5.d.Now;
            return item2;
        }
        l5.d item3 = l5.d.None;
        return item3;
    }
}
