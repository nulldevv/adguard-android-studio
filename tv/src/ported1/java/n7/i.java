package n7;

/** versionSpecificBehavior.kt */
public final class i {
    private i() {}

    public static final boolean a(n7.a version) {
        kotlin.jvm.internal.p.f((Object) version, "version");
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

    public static final boolean b(n7.a version) {
        kotlin.jvm.internal.p.f((Object) version, "version");
        return n7.i.a(version);
    }
}
