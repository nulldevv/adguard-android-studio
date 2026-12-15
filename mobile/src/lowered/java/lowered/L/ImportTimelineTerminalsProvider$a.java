package lowered.L;

/** ImportTimelineTerminalsProvider.kt (L.o$a) */
public final class ImportTimelineTerminalsProvider$a {

    /** a(LL/o;I)Lk0/b; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.L.ImportTimelineTerminalsProvider) arg1).b();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.k0.TimelineTerminal.class);
                    i1 = ((api.k0.TimelineTerminal) o1).getId();
                    if (i1 != arg2) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.k0.TimelineTerminal.class);
                    return o0;
            }
        }
    }
}
