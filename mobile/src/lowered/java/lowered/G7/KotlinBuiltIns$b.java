package lowered.G7;

/** KotlinBuiltIns.java (G7.h$b) */
public final class KotlinBuiltIns$b {
    /** LG7/h; */
    public Object e;

    /** <init>(LG7/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.G7.KotlinBuiltIns$b) self).e = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LG7/h$e; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.EnumMap.$allocate();
                    o1 = api.G7.PrimitiveType.class;
                    ((api.java.util.EnumMap) o0).$init(o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o3 = api.G7.PrimitiveType.values();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = 0;
                    o5 = null;
                case 1:
                    if (i5 >= i4) { block = 3; continue; }
                case 2:
                    o6 = ((Object[]) o3)[i5];
                    o7 = ((api.G7.KotlinBuiltIns$b) self).e;
                    o8 = ((api.G7.PrimitiveType) o6).getTypeName();
                    o8 = ((api.i8.Name) o8).d();
                    o7 = api.G7.KotlinBuiltIns.b(o7, o8);
                    o8 = ((api.G7.KotlinBuiltIns$b) self).e;
                    o9 = ((api.G7.PrimitiveType) o6).getArrayTypeName();
                    o9 = ((api.i8.Name) o9).d();
                    o8 = api.G7.KotlinBuiltIns.b(o8, o9);
                    ((api.java.util.Map) o0).put(o6, o8);
                    ((api.java.util.Map) o1).put(o7, o8);
                    ((api.java.util.Map) o2).put(o8, o7);
                    i5 = i5 + 1;
                    block = 1; continue;
                case 3:
                    o3 = api.G7.KotlinBuiltIns$e.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.G7.KotlinBuiltIns$e) o3).$init(o0, o1, o2, o4);
                    return o3;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.KotlinBuiltIns$b) self).a();
        return o0;
    }
}
