package lowered.b4;

/** PrimitiveValueMapDeserializer.kt (b4.d$b$b) */
public final class PrimitiveValueMapDeserializer$b$b {
    /** Lb4/d$b$b; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.b4.PrimitiveValueMapDeserializer$b$b.$allocate();
        ((api.b4.PrimitiveValueMapDeserializer$b$b) o0).$init();
        api.b4.PrimitiveValueMapDeserializer$b$b.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b4.PrimitiveValueMapDeserializer$b$b$a.e;
        i1 = 0;
        o1 = null;
        ((api.b4.PrimitiveValueMapDeserializer$b) self).$init(o0, o1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (other instanceof api.b4.PrimitiveValueMapDeserializer$b$b ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    other = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = -2085130992;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "TypeString";
        return o0;
    }
}
