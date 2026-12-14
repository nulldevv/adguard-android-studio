package lowered.com.fasterxml.jackson.databind.ser.impl;

/** com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter */
public final class ObjectIdWriter {
    public boolean alwaysAsId;
    /** Lcom/fasterxml/jackson/annotation/ObjectIdGenerator; */
    public Object generator;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object idType;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object propertyName;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object serializer;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/SerializableString;Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;Lcom/fasterxml/jackson/databind/JsonSerializer;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).idType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).propertyName = arg2;
        ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).generator = arg3;
        ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).serializer = arg4;
        ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).alwaysAsId = arg5;
        return;
    }

    /** construct(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;Z)Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public static Object construct(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.PropertyName) arg2).getSimpleName();
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    o3 = o0;
                    block = 6; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg2);
                    block = 4; continue;
                case 6:
                    arg2 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.$allocate();
                    i5 = 0;
                    o5 = null;
                    o1 = arg2;
                    o2 = arg1;
                    o4 = arg3;
                    i6 = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o1).$init(o2, o3, o4, o5, i6);
                    return arg2;
            }
        }
    }

    /** withAlwaysAsId(Z)Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public static Object withAlwaysAsId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).alwaysAsId;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).idType;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).propertyName;
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).generator;
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).serializer;
                    o1 = o0;
                    i6 = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o1).$init(o2, o3, o4, o5, i6);
                    return o0;
            }
        }
    }

    /** withSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public static Object withSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0;
        o6 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).idType;
        o2 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).propertyName;
        o3 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).generator;
        i5 = ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) self).alwaysAsId;
        o0 = o6;
        o4 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter) o0).$init(o1, o2, o3, o4, i5);
        return o6;
    }
}
