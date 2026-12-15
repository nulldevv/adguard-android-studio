package lowered.com.fasterxml.jackson.databind.ext;

/** CoreXMLSerializers.java (com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) */
public final class CoreXMLSerializers$XMLGregorianCalendarSerializer {
    /** Lcom/fasterxml/jackson/databind/ext/CoreXMLSerializers$XMLGregorianCalendarSerializer; */
    public static Object instance;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _delegate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.CalendarSerializer.instance;
        ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.javax.xml.datatype.XMLGregorianCalendar.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate = arg1;
        return;
    }

    /** _convert(Ljavax/xml/datatype/XMLGregorianCalendar;)Ljava/util/Calendar; */
    public static Object _convert(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.javax.xml.datatype.XMLGregorianCalendar) arg1).toGregorianCalendar();
                case 3:
                    return arg1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg2).acceptJsonFormatVisitor(arg1, o0);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handlePrimaryContextualization(o0, arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
                    if (arg1 == arg2) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) arg2).$init(arg1);
                    return arg2;
                case 2:
                    return self;
            }
        }
    }

    /** getDelegatee()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getDelegatee(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
        return o0;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.javax.xml.datatype.XMLGregorianCalendar.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljavax/xml/datatype/XMLGregorianCalendar;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
        arg2 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._convert(arg2);
        iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).isEmpty(arg1, arg2);
        return iA1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.javax.xml.datatype.XMLGregorianCalendar.class);
        ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljavax/xml/datatype/XMLGregorianCalendar;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._convert(arg1);
        ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(arg1, arg2, arg3);
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.javax.xml.datatype.XMLGregorianCalendar.class);
        ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljavax/xml/datatype/XMLGregorianCalendar;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer) self)._convert(arg1);
        ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }
}
