package lowered.T;

/** T.b$a */
public final class b$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.T.b$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.T.b$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LT/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "id";
                    o0 = ((api.c4.a) arg1).b(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i3 = i0;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    o0 = "displayOrder";
                    o0 = ((api.c4.a) arg1).b(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Integer) o0).intValue();
                case 5:
                    i4 = i1;
                    o0 = "name";
                    o5 = ((api.c4.a) arg1).p(o0);
                    o0 = "description";
                    o6 = ((api.c4.a) arg1).p(o0);
                    o0 = "version";
                    o0 = ((api.c4.a) arg1).p(o0);
                    o1 = "";
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o7 = o1;
                    block = 8; continue;
                case 7:
                    o7 = o0;
                case 8:
                    o0 = "group";
                    o8 = ((api.c4.a) arg1).p(o0);
                    o0 = "subscriptionUrl";
                    o9 = ((api.c4.a) arg1).p(o0);
                    o0 = "homepage";
                    o0 = ((api.c4.a) arg1).p(o0);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o10 = o1;
                    block = 11; continue;
                case 10:
                    o10 = o0;
                case 11:
                    o0 = "lastTimeDownloaded";
                    o0 = ((api.c4.a) arg1).a(o0);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    o2 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o2).$init(l0);
                    o12 = o2;
                    block = 14; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                    o12 = o0;
                case 14:
                    o0 = "enabled";
                    o13 = ((api.c4.a) arg1).g(o0);
                    o0 = "tags";
                    o1 = api.T.b$a$a.e;
                    arg1 = ((api.c4.a) arg1).m(o0, o1);
                    if (arg1 == null) { block = 17; continue; }
                case 15:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    o11 = arg1;
                    block = 18; continue;
                case 17:
                    arg1 = api.f7.q.m();
                    block = 16; continue;
                case 18:
                    arg1 = api.T.b.$allocate();
                    o2 = arg1;
                    ((api.T.b) o2).$init(i3, i4, o5, o6, o7, o8, o9, o10, o11, o12, o13);
                    return arg1;
            }
        }
    }
}
