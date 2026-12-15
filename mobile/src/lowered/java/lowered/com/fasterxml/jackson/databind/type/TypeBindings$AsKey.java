package lowered.com.fasterxml.jackson.databind.type;

/** TypeBindings.java (com.fasterxml.jackson.databind.type.TypeBindings$AsKey) */
public final class TypeBindings$AsKey {
    public int _hash;
    /** [Lcom/fasterxml/jackson/databind/JavaType; */
    public Object[] _params;
    /** Ljava/lang/Class; */
    public Object _raw;

    /** <init>(Ljava/lang/Class;[Lcom/fasterxml/jackson/databind/JavaType;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._raw = arg1;
        ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._params = arg2;
        ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._hash = arg3;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey.class;
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey.class);
                    i2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._hash;
                    i3 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) arg1)._hash;
                    if (i2 != i3) { block = 15; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._raw;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) arg1)._raw;
                    if (o2 != o3) { block = 15; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) arg1)._params;
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._params;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 != i3) { block = 15; continue; }
                case 9:
                    i3 = i1;
                case 10:
                    if (i3 >= i2) { block = 14; continue; }
                case 11:
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._params;
                    o4 = ((Object[]) o4)[i3];
                    o5 = ((Object[]) arg1)[i3];
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) o4).$equals(o5);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i3 = i3 + 1;
                    block = 10; continue;
                case 14:
                    return i0;
                case 15:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._hash;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings$AsKey) self)._raw;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "<>";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
