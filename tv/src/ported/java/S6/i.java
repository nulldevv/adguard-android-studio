package S6;

/** Annotations.kt */
public final class i {
    private i() {}

    public static final S6.g a(S6.g first, S6.g second) {
        kotlin.jvm.internal.p.f((Object) first, "first");
        kotlin.jvm.internal.p.f((Object) second, "second");
        boolean flag = first.isEmpty();
        if (!flag) {
            boolean flag2 = second.isEmpty();
            if (!flag2) {
                S6.g[] array = new S6.g[2];
                array[0] = first;
                array[1] = second;
                S6.k item = new S6.k(array);
                return item;
            }
            return first;
        }
        return second;
    }
}
