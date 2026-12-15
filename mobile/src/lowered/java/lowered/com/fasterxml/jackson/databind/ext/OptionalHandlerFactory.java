package lowered.com.fasterxml.jackson.databind.ext;

/** OptionalHandlerFactory.java (com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) */
public final class OptionalHandlerFactory {
    /** Ljava/lang/Class; */
    public static Object CLASS_DOM_DOCUMENT;
    /** Ljava/lang/Class; */
    public static Object CLASS_DOM_NODE;
    public static final String CLS_NAME_JAVA_SQL_BLOB = "java.sql.Blob";
    public static final String CLS_NAME_JAVA_SQL_DATE = "java.sql.Date";
    public static final String CLS_NAME_JAVA_SQL_SERIALBLOB = "javax.sql.rowset.serial.SerialBlob";
    public static final String CLS_NAME_JAVA_SQL_TIME = "java.sql.Time";
    public static final String CLS_NAME_JAVA_SQL_TIMESTAMP = "java.sql.Timestamp";
    public static final String DESERIALIZERS_FOR_JAVAX_XML = "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers";
    public static final String DESERIALIZER_FOR_DOM_DOCUMENT = "com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer";
    public static final String DESERIALIZER_FOR_DOM_NODE = "com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer";
    public static final String PACKAGE_PREFIX_JAVAX_XML = "javax.xml.";
    public static final String SERIALIZERS_FOR_JAVAX_XML = "com.fasterxml.jackson.databind.ext.CoreXMLSerializers";
    public static final String SERIALIZER_FOR_DOM_NODE = "com.fasterxml.jackson.databind.ext.DOMSerializer";
    /** Lcom/fasterxml/jackson/databind/ext/Java7Handlers; */
    public static Object _jdk7Helper;
    /** Lcom/fasterxml/jackson/databind/ext/OptionalHandlerFactory; */
    public static Object instance;
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Map; */
    public Object _sqlDeserializers;
    /** Ljava/util/Map; */
    public Object _sqlSerializers;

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
                        o1 = api.org.w3c.dom.Node.class;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = api.org.w3c.dom.Document.class;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = o0;
                case 5:
                    o2 = o0;
                case 6:
                    api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_NODE = o1;
                    api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_DOCUMENT = o2;
                case 7:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ext.Java7Handlers.instance();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory._jdk7Helper = o0;
                    o0 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.$allocate();
                    ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) o0).$init();
                    api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.instance = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self)._sqlDeserializers = o0;
        o1 = "com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer";
        o2 = "java.sql.Date";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = "com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer";
        o3 = "java.sql.Timestamp";
        ((api.java.util.Map) o0).put(o3, o1);
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self)._sqlSerializers = o0;
        o1 = api.com.fasterxml.jackson.databind.ser.std.DateSerializer.instance;
        ((api.java.util.Map) o0).put(o3, o1);
        o1 = "com.fasterxml.jackson.databind.ser.std.SqlDateSerializer";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = "java.sql.Time";
        o2 = "com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer";
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "java.sql.Blob";
        o2 = "com.fasterxml.jackson.databind.ext.SqlBlobSerializer";
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = "javax.sql.rowset.serial.SerialBlob";
        ((api.java.util.Map) o0).put(o1, o2);
        return;
    }

    /** hasSuperClassStartingWith(Ljava/lang/Class;Ljava/lang/String;)Z */
    public static int hasSuperClassStartingWith(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.lang.Object.class;
                    if (arg1 != o1) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    o0 = ((api.java.lang.Class) arg1).getName();
                    i0 = ((api.java.lang.String) o0).startsWith(arg2);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    return i0;
            }
        }
    }

    /** instantiate(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object instantiate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to create instance of `";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "` for handling values of type ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg2);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ", problem: (";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Object) o0).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ") ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** instantiate(Ljava/lang/String;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object instantiate$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.Class.forName(arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate(o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to find class `";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "` for handling values of type ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg2);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ", problem: (";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Object) o0).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ") ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** findDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory._jdk7Helper;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ext.Java7Handlers) o1).getDeserializerForJavaNioFilePath(o0);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_NODE;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = "com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer";
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
                case 6:
                    o1 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_DOCUMENT;
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    arg2 = "com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer";
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
                case 9:
                    o1 = ((api.java.lang.Class) o0).getName();
                    o2 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self)._sqlDeserializers;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(o2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
                case 11:
                    o2 = "javax.xml.";
                    i1 = ((api.java.lang.String) o1).startsWith(o2);
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).hasSuperClassStartingWith(o0, o2);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return o3;
                case 15:
                    o0 = "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers";
                    o0 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(o0, arg1);
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    return o3;
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o0).findBeanDeserializer(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** findSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_NODE;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = "com.fasterxml.jackson.databind.ext.DOMSerializer";
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    return arg1;
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory._jdk7Helper;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ext.Java7Handlers) o1).getSerializerForJavaNioFilePath(o0);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o1 = ((api.java.lang.Class) o0).getName();
                    o2 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self)._sqlSerializers;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    iA1 = (o2 instanceof api.com.fasterxml.jackson.databind.JsonSerializer ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    return o2;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(o2, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    return arg1;
                case 10:
                    o2 = "javax.xml.";
                    i1 = ((api.java.lang.String) o1).startsWith(o2);
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 14; continue; }
                case 11:
                    i0 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).hasSuperClassStartingWith(o0, o2);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    return o3;
                case 14:
                    o0 = "com.fasterxml.jackson.databind.ext.CoreXMLSerializers";
                    o0 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).instantiate$2(o0, arg2);
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    return o3;
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o0).findSerializer(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** hasDeserializerFor(Ljava/lang/Class;)Z */
    public static int hasDeserializerFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_NODE;
                    i1 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.CLASS_DOM_DOCUMENT;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.java.lang.Class) arg1).getName();
                    o2 = "javax.xml.";
                    i3 = ((api.java.lang.String) o0).startsWith(o2);
                    if (i3 != 0) { block = 10; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self).hasSuperClassStartingWith(arg1, o2);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) self)._sqlDeserializers;
                    iA1 = ((api.java.util.Map) arg1).containsKey(o0);
                    return iA1;
                case 10:
                    return i1;
            }
        }
    }
}
