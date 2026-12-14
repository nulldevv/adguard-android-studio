package lowered.L;

/** L.a */
public final class a {
    /** Ljava/lang/Integer; */
    public Object e;
    public String i;
    /** Ljava/util/Date; */
    public Object j;
    public String k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L.a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LL/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "id";
                    o0 = ((api.f3.a) arg1).b(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.L.a) self).e = o0;
                case 2:
                    o0 = "version";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.L.a) self).i = o0;
                case 4:
                    o0 = "dateExported";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.L.a) self).c(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.L.a) self).j = o0;
                case 7:
                    o0 = "platform";
                    arg1 = ((api.f3.a) arg1).o(o0);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.L.a) self).k = arg1;
                case 9:
                    return self;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/util/Date; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        o1 = "yyyy-MM-dd\'T\'HH:mm:ssZ";
                        o2 = api.java.util.Locale.US;
                        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
                        arg1 = ((api.java.text.DateFormat) o0).parse(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** d(Ljava/util/Date;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.L.a) self).j = arg1;
        return;
    }

    /** e(Ljava/lang/Integer;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.L.a) self).e = arg1;
        return;
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.L.a) self).k = arg1;
        return;
    }

    /** g(Ljava/lang/String;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        ((api.L.a) self).i = arg1;
        return;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.L.a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.f3.b) arg1).g(o1, o0);
                case 2:
                    o0 = ((api.L.a) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "version";
                    ((api.f3.b) arg1).b(o1, o0);
                case 4:
                    o0 = ((api.L.a) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.java.text.SimpleDateFormat.$allocate();
                    o2 = "yyyy-MM-dd\'T\'HH:mm:ssZ";
                    o3 = api.java.util.Locale.US;
                    ((api.java.text.SimpleDateFormat) o1).$init(o2, o3);
                    o2 = "dateExported";
                    o0 = ((api.java.text.DateFormat) o1).format(o0);
                    ((api.f3.b) arg1).b(o2, o0);
                case 6:
                    o0 = ((api.L.a) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "platform";
                    ((api.f3.b) arg1).b(o1, o0);
                case 8:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.L.a) self).e;
        o1 = ((api.L.a) self).i;
        o2 = ((api.L.a) self).j;
        o3 = ((api.L.a) self).k;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Manifest_V2(id=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o1);
        o0 = ", dateExported=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", platform=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
