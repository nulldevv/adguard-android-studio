package lowered.M5;

/** reflection.kt (M5.j$a) */
public final class j$a {
    /** Ljava/lang/Class; */
    public Object e;
    /** Ljava/lang/Class; */
    public Object i;

    /** <init>(Ljava/lang/Class;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.M5.j$a) self).e = arg1;
        ((api.M5.j$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lcom/squareup/wire/m$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.j$a) self).e;
                    o1 = api.com.squareup.wire.KotlinConstructorBuilder$h.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.KotlinConstructorBuilder$h.$allocate();
                    o1 = ((api.M5.j$a) self).i;
                    ((api.com.squareup.wire.KotlinConstructorBuilder$h) o0).$init(o1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.M5.j$a) self).e;
                    o0 = ((api.java.lang.Class) o0).newInstance();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.Message$a.class);
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.j$a) self).a();
        return o0;
    }
}
