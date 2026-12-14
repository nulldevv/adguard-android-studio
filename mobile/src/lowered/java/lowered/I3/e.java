package lowered.I3;

/** I3.e */
public final class e {
    /** Ljava/util/List; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        i6 = 31;
        i7 = 0;
        o7 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        ((api.I3.e) o0).$init(o1, o2, i3, o4, o5, i6, o7);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/String;ILI3/c;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.I3.b) self).$init(arg1, arg2, arg3, arg4);
        ((api.I3.e) self).l = arg5;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/String;ILI3/c;Ljava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA3 = null, oA6 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg7 = o0;
                    block = 3; continue;
                case 2:
                    arg7 = arg1;
                case 3:
                    iA1 = arg6 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = "";
                case 5:
                    o1 = arg2;
                    iA1 = arg6 & 4;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg3 = -1;
                case 7:
                    i2 = arg3;
                    iA1 = arg6 & 8;
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg4 = api.I3.c.Regular;
                case 9:
                    o3 = arg4;
                    iA1 = arg6 & 16;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    oA6 = o0;
                    block = 12; continue;
                case 11:
                    oA6 = arg5;
                case 12:
                    arg1 = self;
                    arg2 = arg7;
                    oA3 = o1;
                    iA4 = i2;
                    arg5 = o3;
                    ((api.I3.e) arg1).$init(arg2, oA3, iA4, arg5, oA6);
                    return;
            }
        }
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I3.e) self).l;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.b) self).b();
                    i1 = ((api.I3.b) self).a();
                    o2 = ((api.I3.b) self).c();
                    o3 = ((api.I3.e) self).l;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    i3 = ((api.java.util.List) o3).size();
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    o4 = ((api.I3.b) self).d();
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = ", ";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o4 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    block = 6; continue;
                case 5:
                    i4 = 0;
                    o4 = null;
                case 6:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "FeaturedDnsServer(name=";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = " id=";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i1);
                    o0 = " type=";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o0 = " features=";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    o0 = " upstreams=[";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o0 = "])";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    return o0;
            }
        }
    }
}
