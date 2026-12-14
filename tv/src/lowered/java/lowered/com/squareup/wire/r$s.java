package lowered.com.squareup.wire;

/** com.squareup.wire.r$s */
public final class r$s {
    /** Lcom/squareup/wire/q; */
    public Object a;

    /** <init>(Ljava/lang/String;Lcom/squareup/wire/q;Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        ((api.com.squareup.wire.r$s) self).a = arg2;
        o0 = self;
        o1 = arg3;
        o2 = arg4;
        o3 = arg1;
        o4 = arg5;
        o5 = arg6;
        ((api.com.squareup.wire.q) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i4 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    o0 = ((api.com.squareup.wire.q) o0).getIdentity();
                    o1 = ((api.com.squareup.wire.r$s) self).a;
                    l2 = ((api.com.squareup.wire.t) arg1).e();
                case 1:
                    i4 = ((api.com.squareup.wire.t) arg1).j();
                    i5 = -1;
                    if (i4 == i5) { block = 5; continue; }
                case 2:
                    i5 = 1;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.squareup.wire.q) o1).decode(arg1);
                    block = 1; continue;
                case 4:
                    ((api.com.squareup.wire.t) arg1).p(i4);
                    block = 1; continue;
                case 5:
                    ((api.com.squareup.wire.t) arg1).f(l2);
                    return o0;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    o0 = ((api.com.squareup.wire.q) o0).getIdentity();
                    i0 = api.kotlin.jvm.internal.p.a(arg2, o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    i1 = 1;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    o0 = ((api.com.squareup.wire.q) o0).getIdentity();
                    i0 = api.kotlin.jvm.internal.p.a(arg2, o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    i1 = 1;
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    o0 = ((api.com.squareup.wire.q) o0).getIdentity();
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    i1 = 1;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.com.squareup.wire.r$s) self).a;
                    arg1 = ((api.com.squareup.wire.q) o0).redact(arg1);
                    return arg1;
            }
        }
    }
}
