package lowered.w;

/** DnsFilteringManagerImpl.kt (w.c$e) */
public final class c$e {
    /** Ljava/util/List; */
    public Object e;
    /** Lw/c; */
    public Object i;

    /** <init>(Ljava/util/List;Lw/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.w.c$e) self).e = arg1;
        ((api.w.c$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.w.c$e) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.w.c.T1();
                    o0 = ((api.w.DnsFilteringManagerImpl$b) o0).a();
                    o8 = ((api.w.c$e) self).e;
                    o9 = ((api.w.c$e) self).i;
                case 1:
                    try {
                        o1 = api.w.c.T1();
                        o1 = ((api.w.DnsFilteringManagerImpl$b) o1).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Updating missing DNS filters with ids ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o8);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o1).debug(o2);
                        o1 = api.w.c.W1(o9);
                        i6 = 12;
                        i7 = 0;
                        o7 = null;
                        i3 = 1;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        o2 = o8;
                        o1 = api.C.FlmUpdateDelegate.f(o1, o2, i3, i4, i5, i6, o7);
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.com.adguard.flm.protobuf.UpdateResult) o1).getUpdated_list();
                        i2 = ((api.java.util.Collection) o2).isEmpty();
                        i2 = i2 ^ 1;
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = api.w.c.T1();
                        o2 = ((api.w.DnsFilteringManagerImpl$b) o2).a();
                        o1 = ((api.com.adguard.flm.protobuf.UpdateResult) o1).getUpdated_list();
                        o3 = api.java.util.ArrayList.$allocate();
                        i4 = 10;
                        i4 = api.n6.q.x(o1, i4);
                        ((api.java.util.ArrayList) o3).$init(i4);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o4 = bridge.Runtime.cast(o4, api.com.adguard.flm.protobuf.FullFilterList.class);
                        i4 = ((api.com.adguard.flm.protobuf.FullFilterList) o4).getId();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        ((api.java.util.Collection) o3).add(o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o4 = "The following DNS filters were updated: ";
                        ((api.java.lang.StringBuilder) o1).append(o4);
                        ((api.java.lang.StringBuilder) o1).append$2(o3);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.F2.Logger) o2).debug(o1);
                        api.w.c.Y1(o9);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o1 = api.w.c.T1();
                        o1 = ((api.w.DnsFilteringManagerImpl$b) o1).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Failed to update DNS filters with ids ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o8);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o1).warn(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o2 = "Error occurred while method running safe";
                    ((api.F2.Logger) o0).error(o2, o1);
                case 11:
                    return;
            }
        }
    }
}
