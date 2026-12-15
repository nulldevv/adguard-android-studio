package lowered.com.fasterxml.jackson.databind.util;

/** ClassUtil.java (com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) */
public final class ClassUtil$EnumTypeLocator {
    /** Lcom/fasterxml/jackson/databind/util/ClassUtil$EnumTypeLocator; */
    public static Object instance;
    /** Ljava/lang/reflect/Field; */
    public Object enumMapTypeField;
    /** Ljava/lang/reflect/Field; */
    public Object enumSetTypeField;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator.$allocate();
        ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) o0).$init();
        api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.EnumSet.class;
        o1 = "elementType";
        o2 = api.java.lang.Class.class;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator.locateField(o0, o1, o2);
        ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) self).enumSetTypeField = o0;
        o0 = api.java.util.EnumMap.class;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator.locateField(o0, o1, o2);
        ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) self).enumMapTypeField = o0;
        return;
    }

    /** get(Ljava/lang/Object;Ljava/lang/reflect/Field;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) arg2).get(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** locateField(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field; */
    public static Object locateField(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    o5 = ((api.java.lang.reflect.Field) o4).getName();
                    i5 = ((api.java.lang.String) arg2).$equals(o5);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    o5 = ((api.java.lang.reflect.Field) o4).getType();
                    if (o5 != arg3) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    o4 = o3;
                case 7:
                    if (o4 != null) { block = 15; continue; }
                case 8:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                case 9:
                    if (i1 >= iA1) { block = 15; continue; }
                case 10:
                    o0 = ((Object[]) arg1)[i1];
                    o2 = ((api.java.lang.reflect.Field) o0).getType();
                    if (o2 != arg3) { block = 14; continue; }
                case 11:
                    if (o4 == null) { block = 13; continue; }
                case 12:
                    return o3;
                case 13:
                    o4 = o0;
                case 14:
                    i1 = i1 + 1;
                    block = 9; continue;
                case 15:
                    if (o4 == null) { block = 18; continue; }
                case 16:
                    iA0 = 1;
                case 17:
                    try {
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(iA0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    return o4;
            }
        }
    }

    /** enumTypeFor(Ljava/util/EnumMap;)Ljava/lang/Class; */
    public static Object enumTypeFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) self).enumMapTypeField;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) self).get(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Cannot figure out type for EnumMap (odd JDK platform?)";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** enumTypeFor(Ljava/util/EnumSet;)Ljava/lang/Class; */
    public static Object enumTypeFor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) self).enumSetTypeField;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) self).get(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Cannot figure out type for EnumSet (odd JDK platform?)";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
