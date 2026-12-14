package f8;

/** versionSpecificBehavior.kt */
public final class i {
    private i() {}

    public static final boolean a(f8.a version) {
        kotlin.jvm.internal.p.g((Object) version, "version");
        int value = version.a();
        if (value != 1) {
            int value2 = version.a();
            if (value2 <= 1) {
                return false;
            }
            return true;
        }
        int value3 = version.b();
        if (value3 >= 4) {
            return true;
        }
        int value4 = version.a();
        if (value4 <= 1) {
            return false;
        }
        return true;
    }

    public static final boolean b(f8.a version) {
        kotlin.jvm.internal.p.g((Object) version, "version");
        return f8.i.a(version);
    }
}
