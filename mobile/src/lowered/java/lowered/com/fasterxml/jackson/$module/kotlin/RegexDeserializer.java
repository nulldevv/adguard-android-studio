package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinDeserializers.kt (com.fasterxml.jackson.module.kotlin.RegexDeserializer) */
public final class RegexDeserializer {
    /** Lcom/fasterxml/jackson/module/kotlin/RegexDeserializer; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.$module.kotlin.RegexDeserializer.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.RegexDeserializer) o0).$init();
        api.com.fasterxml.jackson.$module.kotlin.RegexDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.N8.Regex$k.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)LN8/k; */
    public static Object deserialize(Object self, Object arg1, Object ctxt) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "p";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "ctxt";
                    api.kotlin.jvm.internal.Intrinsics.g(ctxt, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).readTree(arg1);
                    ctxt = "node";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, ctxt);
                    iA2 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).isTextual();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ctxt = api.N8.Regex$k.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).asText();
                    o0 = "node.asText()";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.N8.Regex$k) ctxt).$init(arg1);
                    return ctxt;
                case 2:
                    iA2 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).isObject();
                    if (iA2 == 0) { block = 9; continue; }
                case 3:
                    ctxt = "pattern";
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).get(ctxt);
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).asText();
                    o1 = "options";
                    i2 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).has(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).get(o1);
                    o2 = "optionsNode";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).isArray();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).elements();
                    o1 = "optionsNode.elements()";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = api.M8.k.c(arg1);
                    o1 = api.com.fasterxml.jackson.$module.kotlin.RegexDeserializer$deserialize$options$1.INSTANCE;
                    arg1 = api.M8.k.y(arg1, o1);
                    arg1 = api.M8.k.H(arg1);
                    block = 8; continue;
                case 6:
                    ctxt = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Expected an array of strings for RegexOptions, but type was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).getNodeType();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) ctxt).$init(arg1);
                    throw (Throwable) ctxt;
                case 7:
                    arg1 = api.f7.V.d();
                case 8:
                    o1 = api.N8.Regex$k.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, ctxt);
                    ((api.N8.Regex$k) o1).$init$2(o0, arg1);
                    return o1;
                case 9:
                    ctxt = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Expected a string or an object to deserialize a Regex, but type was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).getNodeType();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) ctxt).$init(arg1);
                    throw (Throwable) ctxt;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.RegexDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }
}
