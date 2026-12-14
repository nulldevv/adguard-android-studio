package lowered.M1;

/** M1.a$a */
public final class a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.M1.a$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.M1.a$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LM1/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.M1.a.$allocate();
                    o1 = "id";
                    o1 = ((api.c4.a) arg1).b(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i3 = i1;
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    o1 = "title";
                    o4 = ((api.c4.a) arg1).p(o1);
                    o1 = "description";
                    o5 = ((api.c4.a) arg1).p(o1);
                    o1 = "downloadUrl";
                    o1 = ((api.c4.a) arg1).p(o1);
                    o6 = "";
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o7 = o6;
                    block = 6; continue;
                case 5:
                    o7 = o1;
                case 6:
                    o1 = "isEnabled";
                    o1 = ((api.c4.a) arg1).g(o1);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i8 = i1;
                    block = 9; continue;
                case 8:
                    i8 = i2;
                case 9:
                    o1 = "isTrusted";
                    o1 = ((api.c4.a) arg1).g(o1);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i9 = i1;
                    block = 12; continue;
                case 11:
                    i9 = i2;
                case 12:
                    o1 = "lastDownloadTime";
                    o10 = ((api.c4.a) arg1).a(o1);
                    o1 = "filterBody";
                    arg1 = ((api.c4.a) arg1).p(o1);
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    arg1 = o6;
                case 14:
                    o1 = o0;
                    i2 = i3;
                    o3 = o4;
                    o4 = o5;
                    o5 = o7;
                    i6 = i8;
                    i7 = i9;
                    o8 = o10;
                    o9 = arg1;
                    ((api.M1.a) o1).$init(i2, o3, o4, o5, i6, i7, o8, o9);
                    return o0;
            }
        }
    }
}
