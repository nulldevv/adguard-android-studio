package w3;

/** PrivateDnsConflict.kt */
public final class c$a {
    private c$a() {}

    public static boolean a(w3.c item, w3.c other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        boolean flag = item instanceof w3.c$c;
        if (!flag) {
            return kotlin.jvm.internal.p.b((Object) item, (Object) other);
        }
        boolean flag2 = other instanceof w3.c$c;
        if (!flag2) {
            return kotlin.jvm.internal.p.b((Object) item, (Object) other);
        }
        return true;
    }
}
