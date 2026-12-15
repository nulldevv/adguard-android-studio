package lowered.s2;

/** StoryArgs.kt (s2.r$d) */
public final class StoryArgs$d {
    public long count;

    /** <init>(J)V */
    public static void initialize(Object self, long count) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s2.StoryArgs$b.TrackersBlockedArgKey;
        i1 = 0;
        o1 = null;
        ((api.s2.StoryArgs) self).$init(o0, o1);
        ((api.s2.StoryArgs$d) self).count = count;
        return;
    }

    /** b()J */
    public static long getCount(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.s2.StoryArgs$d) self).count;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.s2.StoryArgs$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.s2.StoryArgs$d.class);
                    l3 = ((api.s2.StoryArgs$d) self).count;
                    l5 = ((api.s2.StoryArgs$d) other).count;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = ((api.s2.StoryArgs$d) self).count;
        i0 = api.java.lang.Long.$hashCode(l0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        long l0 = 0L;
        l0 = ((api.s2.StoryArgs$d) self).count;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "TrackersBlocked(count=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(l0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
