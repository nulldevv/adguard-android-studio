package lowered.com.squareup.wire;

/** com.squareup.wire.m$a */
public abstract class m$a {
    /** LZ8/e; */
    public transient Object a;
    /** LZ8/b; */
    public transient Object b;
    /** Lcom/squareup/wire/u; */
    public transient Object c;

    /** b()Lcom/squareup/wire/m; */
    public abstract Object b();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.Z8.e.l;
        ((api.com.squareup.wire.m$a) self).a = o0;
        return;
    }

    /** a(ILcom/squareup/wire/d;Ljava/lang/Object;)Lcom/squareup/wire/m$a; */
    public static Object a(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.com.squareup.wire.m$a) self).e();
        arg2 = ((api.com.squareup.wire.d) arg2).rawProtoAdapter();
        o0 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o0 = ((api.com.squareup.wire.m$a) self).c;
        api.kotlin.jvm.internal.p.d(o0);
        ((api.com.squareup.wire.q) arg2).encodeWithTag(o0, arg1, arg3);
        return self;
    }

    /** c()LZ8/e; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.m$a) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = ((api.Z8.b) o0).I0();
                    ((api.com.squareup.wire.m$a) self).a = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.squareup.wire.m$a) self).b = o0;
                    ((api.com.squareup.wire.m$a) self).c = o0;
                case 2:
                    o0 = ((api.com.squareup.wire.m$a) self).a;
                    return o0;
            }
        }
    }

    /** d()Lcom/squareup/wire/m$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z8.e.l;
                    ((api.com.squareup.wire.m$a) self).a = o0;
                    o0 = ((api.com.squareup.wire.m$a) self).b;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(o0);
                    ((api.Z8.b) o0).f();
                    ((api.com.squareup.wire.m$a) self).b = o1;
                case 2:
                    ((api.com.squareup.wire.m$a) self).c = o1;
                    return self;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.m$a) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z8.b.$allocate();
                    ((api.Z8.b) o0).$init();
                    ((api.com.squareup.wire.m$a) self).b = o0;
                    o0 = api.com.squareup.wire.u.$allocate();
                    o1 = ((api.com.squareup.wire.m$a) self).b;
                    api.kotlin.jvm.internal.p.d(o1);
                    ((api.com.squareup.wire.u) o0).$init(o1);
                    ((api.com.squareup.wire.m$a) self).c = o0;
                    api.kotlin.jvm.internal.p.d(o0);
                    o1 = ((api.com.squareup.wire.m$a) self).a;
                    ((api.com.squareup.wire.u) o0).a(o1);
                    o0 = api.Z8.e.l;
                    ((api.com.squareup.wire.m$a) self).a = o0;
                case 2:
                    return;
            }
        }
    }
}
