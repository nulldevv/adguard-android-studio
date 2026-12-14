package j7;

/** JavaFlexibleTypeDeserializer.kt */
public final class l implements E7.s {
    public static final j7.l a;

    static {
        j7.l item = new j7.l();
        a = item;
    }

    public l() {}

    public I7.G a(l7.q proto, String flexibleId, I7.O lowerBound, I7.O upperBound) {
        kotlin.jvm.internal.p.f((Object) proto, "proto");
        kotlin.jvm.internal.p.f((Object) flexibleId, "flexibleId");
        kotlin.jvm.internal.p.f((Object) lowerBound, "lowerBound");
        kotlin.jvm.internal.p.f((Object) upperBound, "upperBound");
        boolean flag = kotlin.jvm.internal.p.a((Object) flexibleId, (Object) "kotlin.jvm.PlatformType");
        if (flag) {
            s7.i$f item = o7.a.g;
            boolean flag2 = ((s7.i$d) proto).x(item);
            if (!flag2) {
                I7.w0 item2 = I7.H.d(lowerBound, upperBound);
                return item2;
            }
            f7.h item3 = new f7.h(lowerBound, upperBound);
            return item3;
        }
        K7.j item4 = K7.j.ERROR_FLEXIBLE_TYPE;
        String text = lowerBound.toString();
        String text2 = upperBound.toString();
        String[] array = new String[] {flexibleId, text, text2};
        K7.h item5 = K7.k.d(item4, array);
        return item5;
    }
}
