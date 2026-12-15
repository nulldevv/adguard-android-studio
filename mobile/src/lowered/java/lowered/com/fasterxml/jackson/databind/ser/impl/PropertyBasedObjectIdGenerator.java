package lowered.com.fasterxml.jackson.databind.ser.impl;

/** PropertyBasedObjectIdGenerator.java (com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) */
public final class PropertyBasedObjectIdGenerator {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public Object _property;

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo;Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) arg1).getScope();
        ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self).$init$2(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._property = arg2;
        return;
    }

    /** canUseFor(Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;)Z */
    public static int canUseFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator.class);
                    o0 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator) arg1).getScope();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._scope;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) arg1)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._property;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    i2 = 1;
                case 4:
                    return i2;
            }
        }
    }

    /** forScope(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/ObjectIdGenerator; */
    public static Object forScope(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._scope;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._property;
                    ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) o0).$init$2(arg1, o1);
                case 3:
                    return o0;
            }
        }
    }

    /** generateId(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object generateId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._property;
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).get(arg1);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Problem accessing property \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._property;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\': ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** key(Ljava/lang/Object;)Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey; */
    public static Object key(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey.$allocate();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) self)._scope;
                    ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey) o0).$init(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** newForSerialization(Ljava/lang/Object;)Lcom/fasterxml/jackson/annotation/ObjectIdGenerator; */
    public static Object newForSerialization(Object self, Object arg1) throws Throwable {
        return self;
    }
}
