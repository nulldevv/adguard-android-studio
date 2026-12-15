package lowered.com.fasterxml.jackson.$module.kotlin;

/** Extensions.kt (com.fasterxml.jackson.module.kotlin.ExtensionsKt) */
public final class ExtensionsKt {

    /** addDeserializer(Lcom/fasterxml/jackson/databind/module/SimpleModule;Lkotlin/reflect/KClass;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addDeserializer(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$this$addDeserializer";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "kClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "deserializer";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.A6.JvmClassMapping.b(arg2);
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) arg1).addDeserializer(o0, arg3);
        arg2 = api.A6.JvmClassMapping.c(arg2);
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) arg1).addDeserializer(arg2, arg3);
        return arg1;
    }

    /** addSerializer(Lcom/fasterxml/jackson/databind/module/SimpleModule;Lkotlin/reflect/KClass;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addSerializer(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$this$addSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "kClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "serializer";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.A6.JvmClassMapping.b(arg2);
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) arg1).addSerializer(o0, arg3);
        arg2 = api.A6.JvmClassMapping.c(arg2);
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) arg1).addSerializer(arg2, arg3);
        return arg1;
    }

    /** convertValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object convertValue(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$convertValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "from";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$convertValue$$inlined$jacksonTypeRef$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$convertValue$$inlined$jacksonTypeRef$1) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).convertValue(arg2, o0);
        return arg1;
    }

    /** jacksonMapperBuilder()Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object jacksonMapperBuilder() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper.builder();
        i1 = 0;
        o1 = null;
        i2 = 1;
        o1 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.kotlinModule$default(o1, i2, o1);
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) o0).addModule(o1);
        o1 = "JsonMapper.builder().addModule(kotlinModule())";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.json.JsonMapper$Builder.class);
        return o0;
    }

    /** jacksonObjectMapper()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object jacksonObjectMapper() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$jacksonObjectMapper$1.INSTANCE;
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.jsonMapper(o0);
        return o0;
    }

    /** jacksonTypeRef()Lcom/fasterxml/jackson/core/type/TypeReference; */
    public static Object jacksonTypeRef() throws Throwable {
        Object o0 = null;
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$jacksonTypeRef$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$jacksonTypeRef$1) o0).$init();
        return o0;
    }

    /** jsonMapper(Lkotlin/jvm/functions/Function1;)Lcom/fasterxml/jackson/databind/json/JsonMapper; */
    public static Object jsonMapper(Object initializer) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "initializer";
        api.kotlin.jvm.internal.Intrinsics.f(initializer, o0);
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper.builder();
        o1 = "builder";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.kotlin.jvm.functions.Function1) initializer).invoke(o0);
        initializer = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) o0).build();
        o0 = "builder.build()";
        api.kotlin.jvm.internal.Intrinsics.e(initializer, o0);
        initializer = bridge.Runtime.cast(initializer, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
        return initializer;
    }

    /** jsonMapper$default(Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcom/fasterxml/jackson/databind/json/JsonMapper; */
    public static Object jsonMapper$default(Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$jsonMapper$1.INSTANCE;
                case 2:
                    arg1 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.jsonMapper(arg1);
                    return arg1;
            }
        }
    }

    /** kotlinModule(Lkotlin/jvm/functions/Function1;)Lcom/fasterxml/jackson/module/kotlin/KotlinModule; */
    public static Object kotlinModule(Object initializer) throws Throwable {
        Object o0 = null;
        o0 = "initializer";
        api.kotlin.jvm.internal.Intrinsics.f(initializer, o0);
        o0 = api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) o0).$init();
        ((api.kotlin.jvm.functions.Function1) initializer).invoke(o0);
        initializer = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) o0).build();
        return initializer;
    }

    /** kotlinModule$default(Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcom/fasterxml/jackson/module/kotlin/KotlinModule; */
    public static Object kotlinModule$default(Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$kotlinModule$1.INSTANCE;
                case 2:
                    arg1 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.kotlinModule(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object readValue(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jp";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$1) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$3(arg2, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/File;)Ljava/lang/Object; */
    public static Object readValue2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "src";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$2.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$2) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$4(arg2, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/InputStream;)Ljava/lang/Object; */
    public static Object readValue3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "src";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$6.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$6) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$5(arg2, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/Reader;)Ljava/lang/Object; */
    public static Object readValue4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "src";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$5.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$5) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$6(arg2, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object readValue5(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "content";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$4.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$4) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$7(arg2, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/net/URL;)Ljava/lang/Object; */
    public static Object readValue6(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "src";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$3.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$3) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$8(arg2, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/ObjectMapper;[B)Ljava/lang/Object; */
    public static Object readValue7(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "src";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$7.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$7) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValue$9(arg2, o0);
        return arg1;
    }

    /** readValueTyped(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object readValueTyped(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValueTyped";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jp";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValueTyped$$inlined$jacksonTypeRef$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValueTyped$$inlined$jacksonTypeRef$1) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1).readValue$2(arg2, o0);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValues";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jp";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValues$$inlined$jacksonTypeRef$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValues$$inlined$jacksonTypeRef$1) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).readValues$3(arg2, o0);
        arg2 = "readValues(jp, jacksonTypeRef<T>())";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        return arg1;
    }

    /** readValuesTyped(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/util/Iterator; */
    public static Object readValuesTyped(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this$readValuesTyped";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jp";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.k();
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValuesTyped$$inlined$jacksonTypeRef$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt$readValuesTyped$$inlined$jacksonTypeRef$1) o0).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1).readValues$2(arg2, o0);
        arg2 = "readValues(jp, jacksonTypeRef<T>())";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        return arg1;
    }

    /** registerKotlinModule(Lcom/fasterxml/jackson/databind/ObjectMapper;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object registerKotlinModule(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "$this$registerKotlinModule";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.kotlinModule$default(o0, i1, o0);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).registerModule(o0);
        o0 = "this.registerModule(kotlinModule())";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** treeToValue(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/TreeNode;)Ljava/lang/Object; */
    public static Object treeToValue(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "$this$treeToValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "n";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 4;
        o1 = "T";
        api.kotlin.jvm.internal.Intrinsics.l(i0, o1);
        o0 = api.java.lang.Object.class;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1).treeToValue(arg2, o0);
        return arg1;
    }

    /** treeToValue(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/TreeNode;)Ljava/lang/Object; */
    public static Object treeToValue2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "$this$treeToValue";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "n";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 4;
        o1 = "T";
        api.kotlin.jvm.internal.Intrinsics.l(i0, o1);
        o0 = api.java.lang.Object.class;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1).treeToValue(arg2, o0);
        return arg1;
    }

    /** wrapWithPath(Lcom/fasterxml/jackson/databind/JsonMappingException;Ljava/lang/Object;I)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapWithPath(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "$this$wrapWithPath";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, arg3);
        return arg1;
    }

    /** wrapWithPath(Lcom/fasterxml/jackson/databind/JsonMappingException;Ljava/lang/Object;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapWithPath2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$this$wrapWithPath";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "refFieldName";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, arg3);
        return arg1;
    }
}
