package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.q$b) */
public final class ProtoAdapter$b$q$b {
    public int value;

    /** <init>(ILkotlin/reflect/KClass;)V */
    public static void initialize(Object self, int value, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown enum tag ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(value);
                    o1 = " for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    if (type == null) { block = 3; continue; }
                case 1:
                    type = api.s7.JvmClassMapping.b(type);
                    if (type == null) { block = 3; continue; }
                case 2:
                    type = ((api.java.lang.Class) type).getName();
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    type = null;
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(type);
                    type = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) self).$init(type);
                    ((api.com.squareup.wire.ProtoAdapter$b$q$b) self).value = value;
                    return;
            }
        }
    }
}
