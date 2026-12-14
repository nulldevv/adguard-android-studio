package lowered.ch.qos.logback.core.joran.util;

/** ch.qos.logback.core.joran.util.Introspector */
public final class Introspector {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** decapitalize(Ljava/lang/String;)Ljava/lang/String; */
    public static Object decapitalize(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    o2 = api.java.util.Locale.US;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o2);
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i2 <= i1) { block = 5; continue; }
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 5:
                    return o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** getMethodDescriptors(Ljava/lang/Class;)[Lch/qos/logback/core/joran/util/MethodDescriptor; */
    public static Object getMethodDescriptors(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Class) arg1).getMethods();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = api.ch.qos.logback.core.joran.util.MethodDescriptor.$allocate();
                    o6 = ((api.java.lang.reflect.Method) o4).getName();
                    ((api.ch.qos.logback.core.joran.util.MethodDescriptor) o5).$init(o6, o4);
                    ((api.java.util.ArrayList) o0).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = new api.ch.qos.logback.core.joran.util.MethodDescriptor[i2];
                    arg1 = ((api.java.util.ArrayList) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.util.MethodDescriptor[].class);
                    return arg1;
            }
        }
    }

    /** getPropertyDescriptors(Ljava/lang/Class;)[Lch/qos/logback/core/joran/util/PropertyDescriptor; */
    public static Object getPropertyDescriptors(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg1 = ((api.java.lang.Class) arg1).getMethods();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 23; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.java.lang.reflect.Method) o4).getName();
                    o6 = "get";
                    i6 = ((api.java.lang.String) o5).startsWith(o6);
                    i7 = 1;
                    i8 = 3;
                    if (i6 == 0) { block = 5; continue; }
                case 3:
                    i6 = ((api.java.lang.String) o5).length();
                    if (i6 <= i8) { block = 5; continue; }
                case 4:
                    i6 = i7;
                    block = 6; continue;
                case 5:
                    i6 = i2;
                case 6:
                    o9 = "set";
                    i9 = ((api.java.lang.String) o5).startsWith(o9);
                    if (i9 == 0) { block = 9; continue; }
                case 7:
                    i9 = ((api.java.lang.String) o5).length();
                    if (i9 <= i8) { block = 9; continue; }
                case 8:
                    i9 = i7;
                    block = 10; continue;
                case 9:
                    i9 = i2;
                case 10:
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    if (i9 == 0) { block = 22; continue; }
                case 12:
                    o5 = ((api.java.lang.String) o5).substring(i8);
                    o5 = api.ch.qos.logback.core.joran.util.Introspector.decapitalize(o5);
                    o8 = ((api.java.util.Map) o0).get(o5);
                    o8 = bridge.Runtime.cast(o8, api.ch.qos.logback.core.joran.util.PropertyDescriptor.class);
                    if (o8 != null) { block = 14; continue; }
                case 13:
                    o8 = api.ch.qos.logback.core.joran.util.PropertyDescriptor.$allocate();
                    ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o8).$init(o5);
                    ((api.java.util.Map) o0).put(o5, o8);
                case 14:
                    o5 = ((api.java.lang.reflect.Method) o4).getParameterTypes();
                    if (i9 == 0) { block = 18; continue; }
                case 15:
                    i6 = java.lang.reflect.Array.getLength(o5);
                    if (i6 != i7) { block = 22; continue; }
                case 16:
                    ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o8).setWriteMethod(o4);
                    o4 = ((Object[]) o5)[i2];
                case 17:
                    ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o8).setPropertyType(o4);
                    block = 22; continue;
                case 18:
                    if (i6 == 0) { block = 22; continue; }
                case 19:
                    i5 = java.lang.reflect.Array.getLength(o5);
                    if (i5 != 0) { block = 22; continue; }
                case 20:
                    ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o8).setReadMethod(o4);
                    o5 = ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o8).getPropertyType();
                    if (o5 != null) { block = 22; continue; }
                case 21:
                    o4 = ((api.java.lang.reflect.Method) o4).getReturnType();
                    block = 17; continue;
                case 22:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 23:
                    arg1 = ((api.java.util.Map) o0).values();
                    o0 = new api.ch.qos.logback.core.joran.util.PropertyDescriptor[i2];
                    arg1 = ((api.java.util.Collection) arg1).toArray(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.util.PropertyDescriptor[].class);
                    return arg1;
            }
        }
    }
}
