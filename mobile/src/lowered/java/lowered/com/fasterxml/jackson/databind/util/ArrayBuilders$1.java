package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.ArrayBuilders$1 */
public final class ArrayBuilders$1 {
    /** Ljava/lang/Object; */
    public Object val$defaultValue;
    /** Ljava/lang/Class; */
    public Object val$defaultValueType;
    public int val$length;

    /** <init>(Ljava/lang/Class;ILjava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$defaultValueType = arg1;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$length = arg2;
        ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$defaultValue = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$defaultValueType;
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasClass(arg1, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = api.java.lang.reflect.Array.getLength(arg1);
                    i3 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$length;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = i2;
                case 7:
                    i3 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$length;
                    if (i1 >= i3) { block = 14; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders$1) self).val$defaultValue;
                    o3 = api.java.lang.reflect.Array.get(o3, i1);
                    o4 = api.java.lang.reflect.Array.get(arg1, i1);
                    if (o3 != o4) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    if (o3 == null) { block = 13; continue; }
                case 11:
                    i3 = ((api.java.lang.Object) o3).$equals(o4);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 14:
                    return i0;
            }
        }
    }
}
