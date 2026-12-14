package b8;

/** JavaFlexibleTypeDeserializer.kt */
public final class l implements w8.s {
    public static final b8.l a;

    static {
        b8.l item = new b8.l();
        a = item;
    }

    public l() {}

    public A8.G a(d8.q proto, String flexibleId, A8.O lowerBound, A8.O upperBound) {
        kotlin.jvm.internal.p.g((Object) proto, "proto");
        kotlin.jvm.internal.p.g((Object) flexibleId, "flexibleId");
        kotlin.jvm.internal.p.g((Object) lowerBound, "lowerBound");
        kotlin.jvm.internal.p.g((Object) upperBound, "upperBound");
        boolean flag = kotlin.jvm.internal.p.b((Object) flexibleId, (Object) "kotlin.jvm.PlatformType");
        if (flag) {
            k8.i$f item = g8.a.g;
            boolean flag2 = ((k8.i$d) proto).x(item);
            if (!flag2) {
                A8.w0 item2 = A8.H.d(lowerBound, upperBound);
                return item2;
            }
            X7.h item3 = new X7.h(lowerBound, upperBound);
            return item3;
        }
        C8.j item4 = C8.j.ERROR_FLEXIBLE_TYPE;
        String text = lowerBound.toString();
        String text2 = upperBound.toString();
        String[] array = new String[] {flexibleId, text, text2};
        C8.h item5 = C8.k.d(item4, array);
        return item5;
    }
}
