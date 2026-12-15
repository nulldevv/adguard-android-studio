package lowered.com.fasterxml.jackson.databind.ext;

/** CoreXMLDeserializers.java (com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) */
public final class CoreXMLDeserializers$Std {
    public static final long serialVersionUID = 1L;
    public int _kind;

    /** <init>(Ljava/lang/Class;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) self)._kind = arg2;
        return;
    }

    /** _deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) self)._kind;
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    iA2 = 3;
                    if (i0 != iA2) { block = 4; continue; }
                case 3:
                    arg1 = api.javax.xml.namespace.QName.valueOf(arg1);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDate(arg1, arg2);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) self)._gregorianFromDate(arg2, arg1);
                    return arg1;
                case 7:
                    arg2 = api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers._dataTypeFactory;
                    arg1 = ((api.javax.xml.datatype.DatatypeFactory) arg2).newXMLGregorianCalendar(arg1);
                    return arg1;
                case 8:
                    arg2 = api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers._dataTypeFactory;
                    arg1 = ((api.javax.xml.datatype.DatatypeFactory) arg2).newDuration(arg1);
                    return arg1;
            }
        }
    }

    /** _gregorianFromDate(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Date;)Ljavax/xml/datatype/XMLGregorianCalendar; */
    public static Object _gregorianFromDate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.GregorianCalendar.$allocate();
                    ((api.java.util.GregorianCalendar) o0).$init();
                    ((api.java.util.Calendar) o0).setTime(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTimeZone();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.GregorianCalendar) o0).setTimeZone(arg1);
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers._dataTypeFactory;
                    arg1 = ((api.javax.xml.datatype.DatatypeFactory) arg1).newXMLGregorianCalendar$2(o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) self)._kind;
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDate$2(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) self)._gregorianFromDate(arg2, arg1);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).$parent$deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }
}
