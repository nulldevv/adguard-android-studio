package lowered.com.fasterxml.jackson.databind.jdk14;

/** com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor */
public final class JDK14Util$RecordAccessor {
    /** Lcom/fasterxml/jackson/databind/jdk14/JDK14Util$RecordAccessor; */
    public static Object INSTANCE;
    /** Ljava/lang/RuntimeException; */
    public static Object PROBLEM;
    /** Ljava/lang/reflect/Method; */
    public Object RECORD_COMPONENT_GET_NAME;
    /** Ljava/lang/reflect/Method; */
    public Object RECORD_COMPONENT_GET_TYPE;
    /** Ljava/lang/reflect/Method; */
    public Object RECORD_GET_RECORD_COMPONENTS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.$allocate();
                        ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) o1).$init();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o2 = o1;
                    o1 = o0;
                    o0 = o2;
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                case 4:
                    api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.INSTANCE = o0;
                    api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.PROBLEM = o1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                case 1:
                    try {
                        o0 = api.java.lang.Class.class;
                        o1 = "getRecordComponents";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_GET_RECORD_COMPONENTS = o0;
                        o0 = "java.lang.reflect.RecordComponent";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = "getName";
                        o1 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_COMPONENT_GET_NAME = o1;
                        o1 = "getType";
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_COMPONENT_GET_TYPE = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o3 = "Failed to access Methods needed to support `java.lang.Record`: (%s) %s";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((api.java.lang.RuntimeException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** instance()Lcom/fasterxml/jackson/databind/jdk14/JDK14Util$RecordAccessor; */
    public static Object instance() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.PROBLEM;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.INSTANCE;
                    return o0;
                case 2:
                    throw (Throwable) o0;
            }
        }
    }

    /** getRecordFieldNames(Ljava/lang/Class;)[Ljava/lang/String; */
    public static Object getRecordFieldNames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).recordComponents(arg1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.java.lang.String[i1];
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_COMPONENT_GET_NAME;
                        o4 = ((Object[]) o0)[i2];
                        i5 = 0;
                        o5 = null;
                        o3 = ((api.java.lang.reflect.Method) o3).invoke(o4, o5);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        ((Object[]) o1)[i2] = o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    o1 = caughtError;
                    o3 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    o0 = "Failed to access name of field #%d (of %d) of Record type %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) o3).$init(arg1, o1);
                    throw (Throwable) o3;
                case 5:
                    return o1;
            }
        }
    }

    /** getRecordFields(Ljava/lang/Class;)[Lcom/fasterxml/jackson/databind/jdk14/JDK14Util$RawTypeName; */
    public static Object getRecordFields(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).recordComponents(arg1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RawTypeName[i1];
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i3) { block = 7; continue; }
                case 2:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_COMPONENT_GET_NAME;
                        o4 = ((Object[]) o0)[i2];
                        i5 = 0;
                        o5 = null;
                        o3 = ((api.java.lang.reflect.Method) o3).invoke(o4, o5);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_COMPONENT_GET_TYPE;
                        o6 = ((Object[]) o0)[i2];
                        o4 = ((api.java.lang.reflect.Method) o4).invoke(o6, o5);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o5 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RawTypeName.$allocate();
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RawTypeName) o5).$init(o4, o3);
                    ((Object[]) o1)[i2] = o5;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o1 = caughtError;
                    o3 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    o0 = "Failed to access type of field #%d (of %d) of Record type %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) o3).$init(arg1, o1);
                    throw (Throwable) o3;
                case 6:
                    o1 = caughtError;
                    o3 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    o0 = "Failed to access name of field #%d (of %d) of Record type %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) o3).$init(arg1, o1);
                    throw (Throwable) o3;
                case 7:
                    return o1;
            }
        }
    }

    /** recordComponents(Ljava/lang/Class;)[Ljava/lang/Object; */
    public static Object recordComponents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) self).RECORD_GET_RECORD_COMPONENTS;
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to access RecordComponents of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
