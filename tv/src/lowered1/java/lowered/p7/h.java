package lowered.p7;

/** p7.h */
public final class h {

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).ensureCapacity(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.o7.a$e$c.class);
                    i2 = ((api.o7.a$e$c) o1).F();
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 1; continue; }
                case 4:
                    ((api.java.util.ArrayList) o0).add(o1);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    ((api.java.util.ArrayList) o0).trimToSize();
                    return o0;
            }
        }
    }
}
