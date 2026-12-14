package L5;

/** TimeZone.kt */
public final class m {
    public static final L5.m a;

    static {
        L5.m item = new L5.m();
        a = item;
    }

    public m() {}

    public final kotlinx.datetime.TimeZone a() {
        kotlinx.datetime.TimeZone$Companion companion = kotlinx.datetime.TimeZone.Companion;
        return companion.currentSystemDefault();
    }
}
