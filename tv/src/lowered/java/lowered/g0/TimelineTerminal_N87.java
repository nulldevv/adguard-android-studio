package lowered.g0;

/** TimelineTerminal_N87.kt (g0.e) */
public final class TimelineTerminal_N87 {
    /** Lg0/e$a; */
    public static Object n;
    /** LF2/n; */
    public static Object o;
    /** Landroid/content/Context; */
    public Object context;
    /** Lo3/a; */
    public Object fsAdapter;
    /** La3/c; */
    public Object jsonSerializer;
    /** Lp2/M; */
    public Object threading;
    /** La3/a; */
    public Object filtersI18DtoAdapter;
    /** La3/a; */
    public Object filtersTagI18DtoAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g0.TimelineTerminal_N87$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g0.TimelineTerminal_N87$a) o0).$init(o1);
        api.g0.TimelineTerminal_N87.n = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.g0.TimelineTerminal_N87.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.g0.TimelineTerminal_N87.o = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lo3/a;Lu3/b;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object fsAdapter, Object zipperFactory, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.f(zipperFactory, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.u1.TimelinePoints$k.$allocate();
        ((api.u1.TimelinePoints$k) o0).$init();
        zipperFactory = ((api.u3.AndroidZipperFactory) zipperFactory).a(fsAdapter);
        i1 = 87;
        ((api.g0.TimelineZipTerminal) self).$init(i1, o0, zipperFactory);
        ((api.g0.TimelineTerminal_N87) self).context = context;
        ((api.g0.TimelineTerminal_N87) self).fsAdapter = fsAdapter;
        ((api.g0.TimelineTerminal_N87) self).jsonSerializer = jsonSerializer;
        ((api.g0.TimelineTerminal_N87) self).threading = threading;
        context = api.e3.ObjectValueMapDeserializers$a.$allocate();
        fsAdapter = api.g0.TimelineTerminal_N87$b.e;
        ((api.e3.ObjectValueMapDeserializers$a) context).$init(fsAdapter);
        ((api.g0.TimelineTerminal_N87) self).filtersI18DtoAdapter = context;
        context = api.e3.ObjectValueMapDeserializers$a.$allocate();
        fsAdapter = api.g0.TimelineTerminal_N87$c.e;
        ((api.e3.ObjectValueMapDeserializers$a) context).$init(fsAdapter);
        ((api.g0.TimelineTerminal_N87) self).filtersTagI18DtoAdapter = context;
        return;
    }
}
