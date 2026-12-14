package K7;

/** Annotations.kt */
public final class i {
    private i() {}

    public static final K7.g a(K7.g first, K7.g second) {
        kotlin.jvm.internal.p.g((Object) first, "first");
        kotlin.jvm.internal.p.g((Object) second, "second");
        boolean flag = first.isEmpty();
        if (!flag) {
            boolean flag2 = second.isEmpty();
            if (!flag2) {
                K7.g[] array = new K7.g[2];
                array[0] = first;
                array[1] = second;
                K7.k item = new K7.k(array);
                return item;
            }
            return first;
        }
        return second;
    }
}
