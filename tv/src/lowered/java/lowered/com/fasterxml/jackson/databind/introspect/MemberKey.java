package lowered.com.fasterxml.jackson.databind.introspect;

/** MemberKey.java (com.fasterxml.jackson.databind.introspect.MemberKey) */
public final class MemberKey {
    /** [Ljava/lang/Class; */
    public static Object[] NO_CLASSES;
    /** [Ljava/lang/Class; */
    public Object[] _argTypes;
    public String _name;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Class[i0];
        api.com.fasterxml.jackson.databind.introspect.MemberKey.NO_CLASSES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;[Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._name = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.introspect.MemberKey.NO_CLASSES;
                case 2:
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._argTypes = arg2;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/reflect/Constructor;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "";
        arg1 = ((api.java.lang.reflect.Constructor) arg1).getParameterTypes();
        ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self).$init(o0, arg1);
        return;
    }

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.reflect.Method) arg1).getName();
        arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
        ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self).$init(o0, arg1);
        return;
    }

    /** argCount()I */
    public static int argCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._argTypes;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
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
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.com.fasterxml.jackson.databind.introspect.MemberKey.class;
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.MemberKey.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._name;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) arg1)._name;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) arg1)._argTypes;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._argTypes;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i3 == i2) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    i3 = i1;
                case 11:
                    if (i3 >= i2) { block = 15; continue; }
                case 12:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._argTypes;
                    o5 = ((Object[]) o5)[i3];
                    if (o4 != o5) { block = 14; continue; }
                case 13:
                    i3 = i3 + 1;
                    block = 11; continue;
                case 14:
                    return i1;
                case 15:
                    return i0;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._name;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._name;
        i0 = ((api.java.lang.String) o0).$hashCode();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._argTypes;
        i1 = java.lang.reflect.Array.getLength(o1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) self)._argTypes;
        i1 = java.lang.reflect.Array.getLength(o1);
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "-args)";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
