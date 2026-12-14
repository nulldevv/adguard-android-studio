package lowered.com.fasterxml.jackson.databind.ext;

/** com.fasterxml.jackson.databind.ext.DOMDeserializer */
public abstract class DOMDeserializer {
    /** Ljavax/xml/parsers/DocumentBuilderFactory; */
    public static Object DEFAULT_PARSER_FACTORY;
    public static final long serialVersionUID = 1L;

    /** _deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object _deserialize(String arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.javax.xml.parsers.DocumentBuilderFactory.newInstance();
                    i1 = 1;
                    ((api.javax.xml.parsers.DocumentBuilderFactory) o0).setNamespaceAware(i1);
                    i2 = 0;
                    o2 = null;
                    ((api.javax.xml.parsers.DocumentBuilderFactory) o0).setExpandEntityReferences(i2);
                case 1:
                    try {
                        o3 = "http://javax.xml.XMLConstants/feature/secure-processing";
                        ((api.javax.xml.parsers.DocumentBuilderFactory) o0).setFeature(o3, i1);
                    } catch (caught.api.javax.xml.parsers.ParserConfigurationException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.Error error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o3 = "http://apache.org/xml/features/disallow-doctype-decl";
                        ((api.javax.xml.parsers.DocumentBuilderFactory) o0).setFeature(o3, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = "http://apache.org/xml/features/nonvalidating/load-external-dtd";
                        ((api.javax.xml.parsers.DocumentBuilderFactory) o0).setFeature(o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    api.com.fasterxml.jackson.databind.ext.DOMDeserializer.DEFAULT_PARSER_FACTORY = o0;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).$init(arg1);
        return;
    }

    /** documentBuilder()Ljavax/xml/parsers/DocumentBuilder; */
    public static Object documentBuilder(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ext.DOMDeserializer.DEFAULT_PARSER_FACTORY;
        o0 = ((api.javax.xml.parsers.DocumentBuilderFactory) o0).newDocumentBuilder();
        return o0;
    }

    /** parse(Ljava/lang/String;)Lorg/w3c/dom/Document; */
    public static Object parse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ext.DOMDeserializer) self).documentBuilder();
                        o1 = api.org.xml.sax.InputSource.$allocate();
                        o2 = api.java.io.StringReader.$allocate();
                        ((api.java.io.StringReader) o2).$init(arg1);
                        ((api.org.xml.sax.InputSource) o1).$init$2(o2);
                        arg1 = ((api.javax.xml.parsers.DocumentBuilder) o0).parse(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to parse JSON String as XML: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
