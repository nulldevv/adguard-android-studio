package lowered.j6;

/** ProtoKeySerialization.java (j6.o) */
public final class ProtoKeySerialization {
    public String a;
    /** Lr6/a; */
    public Object b;
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public Object c;
    /** Lo6/E$c; */
    public Object d;
    /** Lo6/O; */
    public Object e;
    /** Ljava/lang/Integer; */
    public Object f;

    /** <init>(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/h;Lo6/E$c;Lo6/O;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.j6.ProtoKeySerialization) self).a = arg1;
        arg1 = api.j6.Util.e(arg1);
        ((api.j6.ProtoKeySerialization) self).b = arg1;
        ((api.j6.ProtoKeySerialization) self).c = arg2;
        ((api.j6.ProtoKeySerialization) self).d = arg3;
        ((api.j6.ProtoKeySerialization) self).e = arg4;
        ((api.j6.ProtoKeySerialization) self).f = arg5;
        return;
    }

    /** b(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/h;Lo6/E$c;Lo6/O;Ljava/lang/Integer;)Lj6/o; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o6.OutputPrefixType.RAW;
                    if (arg4 != o0) { block = 4; continue; }
                case 1:
                    if (arg5 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Keys with output prefix type raw should not have an id requirement.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    if (arg5 == null) { block = 6; continue; }
                case 5:
                    o6 = api.j6.ProtoKeySerialization.$allocate();
                    o0 = o6;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.j6.ProtoKeySerialization) o0).$init(o1, o2, o3, o4, o5);
                    return o6;
                case 6:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Keys with output prefix type different from raw should have an id requirement.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a()Lr6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.ProtoKeySerialization) self).b;
        return o0;
    }

    /** c()Ljava/lang/Integer; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.ProtoKeySerialization) self).f;
        return o0;
    }

    /** d()Lo6/E$c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.ProtoKeySerialization) self).d;
        return o0;
    }

    /** e()Lo6/O; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.ProtoKeySerialization) self).e;
        return o0;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.ProtoKeySerialization) self).a;
        return o0;
    }

    /** g()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.ProtoKeySerialization) self).c;
        return o0;
    }
}
