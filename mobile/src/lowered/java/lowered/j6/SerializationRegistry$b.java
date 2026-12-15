package lowered.j6;

/** SerializationRegistry.java (j6.r$b) */
public final class SerializationRegistry$b {
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.j6.SerializationRegistry$b) self).a = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.j6.SerializationRegistry$b) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.j6.SerializationRegistry$b) self).c = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.j6.SerializationRegistry$b) self).d = o0;
        return;
    }

    /** <init>(Lj6/r;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.j6.SerializationRegistry.a(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.j6.SerializationRegistry$b) self).a = o0;
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.j6.SerializationRegistry.b(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.j6.SerializationRegistry$b) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.j6.SerializationRegistry.c(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.j6.SerializationRegistry$b) self).c = o0;
        o0 = api.java.util.HashMap.$allocate();
        arg1 = api.j6.SerializationRegistry.d(arg1);
        ((api.java.util.HashMap) o0).$init(arg1);
        ((api.j6.SerializationRegistry$b) self).d = o0;
        return;
    }

    /** a(Lj6/r$b;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry$b) arg1).d;
        return arg1;
    }

    /** b(Lj6/r$b;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry$b) arg1).a;
        return arg1;
    }

    /** c(Lj6/r$b;)Ljava/util/Map; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry$b) arg1).b;
        return arg1;
    }

    /** d(Lj6/r$b;)Ljava/util/Map; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry$b) arg1).c;
        return arg1;
    }

    /** e()Lj6/r; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j6.SerializationRegistry.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j6.SerializationRegistry) o0).$init(self, o1);
        return o0;
    }

    /** f(Lj6/b;)Lj6/r$b; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j6.SerializationRegistry$c.$allocate();
                    o1 = ((api.j6.KeyParser) arg1).c();
                    o2 = ((api.j6.KeyParser) arg1).b();
                    i3 = 0;
                    o3 = null;
                    ((api.j6.SerializationRegistry$c) o0).$init(o1, o2, o3);
                    o1 = ((api.j6.SerializationRegistry$b) self).b;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.j6.SerializationRegistry$b) self).b;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.j6.KeyParser.class);
                    i2 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempt to register non-equal parser for already existing object of type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = ((api.j6.SerializationRegistry$b) self).b;
                    ((api.java.util.Map) o1).put(o0, arg1);
                case 6:
                    return self;
            }
        }
    }

    /** g(Lj6/c;)Lj6/r$b; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j6.SerializationRegistry$d.$allocate();
                    o1 = ((api.j6.KeySerializer) arg1).b();
                    o2 = ((api.j6.KeySerializer) arg1).c();
                    i3 = 0;
                    o3 = null;
                    ((api.j6.SerializationRegistry$d) o0).$init(o1, o2, o3);
                    o1 = ((api.j6.SerializationRegistry$b) self).a;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.j6.SerializationRegistry$b) self).a;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.j6.KeySerializer.class);
                    i2 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempt to register non-equal serializer for already existing object of type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = ((api.j6.SerializationRegistry$b) self).a;
                    ((api.java.util.Map) o1).put(o0, arg1);
                case 6:
                    return self;
            }
        }
    }

    /** h(Lj6/j;)Lj6/r$b; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j6.SerializationRegistry$c.$allocate();
                    o1 = ((api.j6.ParametersParser) arg1).c();
                    o2 = ((api.j6.ParametersParser) arg1).b();
                    i3 = 0;
                    o3 = null;
                    ((api.j6.SerializationRegistry$c) o0).$init(o1, o2, o3);
                    o1 = ((api.j6.SerializationRegistry$b) self).d;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.j6.SerializationRegistry$b) self).d;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.j6.ParametersParser.class);
                    i2 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempt to register non-equal parser for already existing object of type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = ((api.j6.SerializationRegistry$b) self).d;
                    ((api.java.util.Map) o1).put(o0, arg1);
                case 6:
                    return self;
            }
        }
    }

    /** i(Lj6/k;)Lj6/r$b; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j6.SerializationRegistry$d.$allocate();
                    o1 = ((api.j6.ParametersSerializer) arg1).b();
                    o2 = ((api.j6.ParametersSerializer) arg1).c();
                    i3 = 0;
                    o3 = null;
                    ((api.j6.SerializationRegistry$d) o0).$init(o1, o2, o3);
                    o1 = ((api.j6.SerializationRegistry$b) self).c;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.j6.SerializationRegistry$b) self).c;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.j6.ParametersSerializer.class);
                    i2 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempt to register non-equal serializer for already existing object of type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = ((api.j6.SerializationRegistry$b) self).c;
                    ((api.java.util.Map) o1).put(o0, arg1);
                case 6:
                    return self;
            }
        }
    }
}
