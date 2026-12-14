package lowered.d1;

/** d1.a$c */
public final class a$c {
    /** Ld1/a; */
    public Object e;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(Ld1/a;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.d1.a$c) self).e = arg1;
        ((api.d1.a$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lh4/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.d1.a$b.ColumnPackageName;
                        o0 = ((api.d1.a$b) o0).getKey();
                        o2 = ((api.h4.e) arg1).d(o0);
                        o0 = api.d1.a$b.ColumnNetworkType;
                        o0 = ((api.d1.a$b) o0).getKey();
                        o0 = ((api.h4.e) arg1).b(o0);
                        if (o2 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = api.d1.a$b.ColumnBlockedAds;
                        o1 = ((api.d1.a$b) o1).getKey();
                        o1 = ((api.h4.e) arg1).a(o1);
                        l3 = 0L;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l5 = ((api.java.lang.Long) o1).longValue();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        l5 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o1 = api.d1.a$b.ColumnBlockedTrackers;
                        o1 = ((api.d1.a$b) o1).getKey();
                        o1 = ((api.h4.e) arg1).a(o1);
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        l7 = ((api.java.lang.Long) o1).longValue();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        l7 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o1 = api.d1.a$b.ColumnTotalRequests;
                        o1 = ((api.d1.a$b) o1).getKey();
                        arg1 = ((api.h4.e) arg1).a(o1);
                        if (arg1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        l3 = ((api.java.lang.Long) arg1).longValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        l9 = l3;
                        arg1 = api.c1.a.$allocate();
                        o1 = ((api.d1.a$c) self).e;
                        o1 = api.d1.a.b(o1);
                        i0 = ((api.java.lang.Integer) o0).intValue();
                        o3 = ((api.c1.l) o1).a(i0);
                        o1 = arg1;
                        l4 = l5;
                        l6 = l7;
                        l8 = l9;
                        ((api.c1.a) o1).$init(o2, o3, l4, l6, l8);
                        o0 = ((api.d1.a$c) self).i;
                        ((api.java.util.ArrayList) o0).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    return;
                case 16:
                    o0 = api.d1.a.a();
                    o1 = "An error occurred while accessing the cursor\'s row";
                    ((api.C3.n) o0).error(o1, arg1);
                case 17:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h4.e.class);
        ((api.d1.a$c) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
