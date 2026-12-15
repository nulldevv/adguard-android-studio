package lowered.M;

/** TimelinePointIdentificationAssistantImpl.kt (M.h$d) */
public final class TimelinePointIdentificationAssistantImpl$d {
    /** LM/h; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;

    /** <init>(LM/h;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.M.TimelinePointIdentificationAssistantImpl$d) self).e = arg1;
        ((api.M.TimelinePointIdentificationAssistantImpl$d) self).i = arg2;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;Lt7/a;)Ljava/lang/Integer; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "path";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "readBytes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    o0 = api.q7.i.m(o0);
                    o1 = api.B5.FileType.Manifest;
                    o1 = ((api.B5.FileType) o1).getExtension();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.M.TimelinePointIdentificationAssistantImpl.c();
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    arg1 = api.q7.i.m(o0);
                    o0 = api.B5.FileType.Zip;
                    o0 = ((api.B5.FileType) o0).getExtension();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Wrong extension found ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ", expected \'";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) arg2).error(arg1);
                    return o1;
                case 2:
                    arg1 = ((api.t7.Functions$a) arg2).invoke();
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg1 = api.N8.o.r(arg1);
                    arg2 = ((api.M.TimelinePointIdentificationAssistantImpl$d) self).e;
                    arg2 = api.M.TimelinePointIdentificationAssistantImpl.b(arg2);
                    o0 = api.N.Manifest_V2.$allocate();
                    ((api.N.Manifest_V2) o0).$init();
                    arg2 = ((api.X3.JsonSerializer) arg2).b(arg1, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.N.Manifest_V2.class);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.M.TimelinePointIdentificationAssistantImpl.c();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to read json ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg2).error(arg1);
                    return o1;
                case 4:
                    o0 = ((api.N.Manifest_V2) arg2).getId();
                    if (o0 == null) { block = 13; continue; }
                case 5:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                    o3 = ((api.M.TimelinePointIdentificationAssistantImpl$d) self).i;
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.k0.TimelineTerminal.class);
                    i5 = ((api.k0.TimelineTerminal) o5).getId();
                    if (i5 != i2) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o4 = o1;
                case 10:
                    o4 = bridge.Runtime.cast(o4, api.k0.TimelineTerminal.class);
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    arg2 = api.M.TimelinePointIdentificationAssistantImpl.c();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Terminal not found for json ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg2).error(arg1);
                    return o1;
                case 12:
                    o1 = ((api.M.TimelinePointIdentificationAssistantImpl$d) self).e;
                    api.M.TimelinePointIdentificationAssistantImpl.d(o1, arg2, arg1, o4);
                    return o0;
                case 13:
                    arg2 = api.M.TimelinePointIdentificationAssistantImpl.c();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Id key not found for json ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg2).error(arg1);
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg2 = bridge.Runtime.cast(arg2, api.t7.Functions$a.class);
        arg1 = ((api.M.TimelinePointIdentificationAssistantImpl$d) self).a(arg1, arg2);
        return arg1;
    }
}
