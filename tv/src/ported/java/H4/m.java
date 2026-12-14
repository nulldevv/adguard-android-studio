package H4;

/** TimeZone.kt */
public final class m {
    public static final H4.m a;

    static {
        H4.m item = new H4.m();
        a = item;
    }

    public m() {}

    public final kotlinx.datetime.TimeZone a() {
        kotlinx.datetime.TimeZone$Companion companion = kotlinx.datetime.TimeZone.Companion;
        return companion.currentSystemDefault();
    }
}
