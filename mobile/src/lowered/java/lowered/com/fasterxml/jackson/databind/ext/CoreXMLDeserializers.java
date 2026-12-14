package lowered.com.fasterxml.jackson.databind.ext;

/** com.fasterxml.jackson.databind.ext.CoreXMLDeserializers */
public final class CoreXMLDeserializers {
    public static final int TYPE_DURATION = 1;
    public static final int TYPE_G_CALENDAR = 2;
    public static final int TYPE_QNAME = 3;
    /** Ljavax/xml/datatype/DatatypeFactory; */
    public static Object _dataTypeFactory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.javax.xml.datatype.DatatypeFactory.newInstance();
                        api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers._dataTypeFactory = o0;
                    } catch (caught.api.javax.xml.datatype.DatatypeConfigurationException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.Deserializers$Base) self).$init();
        return;
    }

    /** findBeanDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findBeanDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg2 = api.javax.xml.namespace.QName.class;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std.$allocate();
                    iA3 = 3;
                    ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) arg2).$init(arg1, iA3);
                    return arg2;
                case 2:
                    arg2 = api.javax.xml.datatype.XMLGregorianCalendar.class;
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std.$allocate();
                    iA3 = 2;
                    ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) arg2).$init(arg1, iA3);
                    return arg2;
                case 4:
                    arg2 = api.javax.xml.datatype.Duration.class;
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    arg2 = api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std.$allocate();
                    iA3 = 1;
                    ((api.com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std) arg2).$init(arg1, iA3);
                    return arg2;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hasDeserializerFor(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Z */
    public static int hasDeserializerFor(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.javax.xml.namespace.QName.class;
                    if (arg2 == arg1) { block = 5; continue; }
                case 1:
                    arg1 = api.javax.xml.datatype.XMLGregorianCalendar.class;
                    if (arg2 == arg1) { block = 5; continue; }
                case 2:
                    arg1 = api.javax.xml.datatype.Duration.class;
                    if (arg2 != arg1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }
}
