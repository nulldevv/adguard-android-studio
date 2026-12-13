package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.Iterator;
import p007A6.JvmClassMapping;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u000b*\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0006\b\u0000\u0010\u0012\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0086\b¢\u0006\u0004\b\u0018\u0010\u001f\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020 H\u0086\b¢\u0006\u0004\b\u0018\u0010!\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0086\b¢\u0006\u0004\b\u0018\u0010$\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020%H\u0086\b¢\u0006\u0004\b\u0018\u0010&\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020'H\u0086\b¢\u0006\u0004\b\u0018\u0010(\u001a$\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020)H\u0086\b¢\u0006\u0004\b\u0018\u0010*\u001a&\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u0010,\u001a\u00020+H\u0086\b¢\u0006\u0004\b-\u0010.\u001a$\u00101\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u00020\u000b2\u0006\u00100\u001a\u00020/H\u0086\b¢\u0006\u0004\b1\u00102\u001a$\u00104\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u0002032\u0006\u0010\u0017\u001a\u00020\u0016H\u0086\b¢\u0006\u0004\b4\u00105\u001a*\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u0002032\u0006\u0010\u0017\u001a\u00020\u0016H\u0086\b¢\u0006\u0004\b7\u00108\u001a&\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u0001*\u0002032\u0006\u0010,\u001a\u00020+H\u0086\b¢\u0006\u0004\b-\u00109\u001a-\u0010>\u001a\n =*\u0004\u0018\u00010:0:*\u00020:2\b\u0010;\u001a\u0004\u0018\u00010/2\u0006\u0010<\u001a\u00020\"H\u0000¢\u0006\u0004\b>\u0010?\u001a-\u0010>\u001a\n =*\u0004\u0018\u00010:0:*\u00020:2\b\u0010;\u001a\u0004\u0018\u00010/2\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\b>\u0010B\u001a<\u0010H\u001a\u00020C\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020/*\u00020C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000D2\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000FH\u0086\b¢\u0006\u0004\bH\u0010I\u001a<\u0010L\u001a\u00020C\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020/*\u00020C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000D2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000JH\u0086\b¢\u0006\u0004\bL\u0010M¨\u0006N"}, m19802d2 = {"Lkotlin/Function1;", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "Lm6/E;", "initializer", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "kotlinModule", "(Lkotlin/jvm/functions/Function1;)Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;", "Lcom/fasterxml/jackson/databind/json/JsonMapper;", "jsonMapper", "(Lkotlin/jvm/functions/Function1;)Lcom/fasterxml/jackson/databind/json/JsonMapper;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "jacksonObjectMapper", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "jacksonMapperBuilder", "()Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;", "registerKotlinModule", "(Lcom/fasterxml/jackson/databind/ObjectMapper;)Lcom/fasterxml/jackson/databind/ObjectMapper;", "T", "Lcom/fasterxml/jackson/core/type/TypeReference;", "jacksonTypeRef", "()Lcom/fasterxml/jackson/core/type/TypeReference;", "Lcom/fasterxml/jackson/core/JsonParser;", "jp", "readValue", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object;", "Lcom/fasterxml/jackson/databind/MappingIterator;", "readValues", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/MappingIterator;", "Ljava/io/File;", "src", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/File;)Ljava/lang/Object;", "Ljava/net/URL;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/net/URL;)Ljava/lang/Object;", "", "content", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/String;)Ljava/lang/Object;", "Ljava/io/Reader;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/Reader;)Ljava/lang/Object;", "Ljava/io/InputStream;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/InputStream;)Ljava/lang/Object;", "", "(Lcom/fasterxml/jackson/databind/ObjectMapper;[B)Ljava/lang/Object;", "Lcom/fasterxml/jackson/core/TreeNode;", "n", "treeToValue", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/TreeNode;)Ljava/lang/Object;", "", "from", "convertValue", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/fasterxml/jackson/databind/ObjectReader;", "readValueTyped", "(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object;", "", "readValuesTyped", "(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/util/Iterator;", "(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/TreeNode;)Ljava/lang/Object;", "Lcom/fasterxml/jackson/databind/JsonMappingException;", "refFrom", "refFieldName", "kotlin.jvm.PlatformType", "wrapWithPath", "(Lcom/fasterxml/jackson/databind/JsonMappingException;Ljava/lang/Object;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException;", "", "index", "(Lcom/fasterxml/jackson/databind/JsonMappingException;Ljava/lang/Object;I)Lcom/fasterxml/jackson/databind/JsonMappingException;", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "Lkotlin/reflect/KClass;", "kClass", "Lcom/fasterxml/jackson/databind/JsonSerializer;", "serializer", "addSerializer", "(Lcom/fasterxml/jackson/databind/module/SimpleModule;Lkotlin/reflect/KClass;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "deserializer", "addDeserializer", "(Lcom/fasterxml/jackson/databind/module/SimpleModule;Lkotlin/reflect/KClass;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule;", "jackson-module-kotlin"}, m19803k = 2, m19804mv = {1, 4, 0})
public final class ExtensionsKt {

    /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.ExtensionsKt$jacksonObjectMapper$1 */
    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;", "Lm6/E;", "invoke", "(Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 4, 0})
    public static final class C46001 extends Lambda implements Function1<JsonMapper.Builder, Unit> {
        public static final C46001 INSTANCE = new C46001();

        public C46001() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonMapper.Builder builder) {
            invoke2(builder);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(JsonMapper.Builder receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            receiver.addModule(ExtensionsKt.kotlinModule$default(null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.ExtensionsKt$jsonMapper$1 */
    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;", "Lm6/E;", "invoke", "(Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 4, 0})
    public static final class C46021 extends Lambda implements Function1<JsonMapper.Builder, Unit> {
        public static final C46021 INSTANCE = new C46021();

        public C46021() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonMapper.Builder builder) {
            invoke2(builder);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(JsonMapper.Builder receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.ExtensionsKt$kotlinModule$1 */
    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "Lm6/E;", "invoke", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 4, 0})
    public static final class C46031 extends Lambda implements Function1<KotlinModule.Builder, Unit> {
        public static final C46031 INSTANCE = new C46031();

        public C46031() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(KotlinModule.Builder builder) {
            invoke2(builder);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(KotlinModule.Builder receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
        }
    }

    public static final /* synthetic */ <T> SimpleModule addDeserializer(SimpleModule addDeserializer, KClass<T> kClass, JsonDeserializer<T> deserializer) {
        Intrinsics.m19859f(addDeserializer, "$this$addDeserializer");
        Intrinsics.m19859f(kClass, "kClass");
        Intrinsics.m19859f(deserializer, "deserializer");
        addDeserializer.addDeserializer(JvmClassMapping.m219b(kClass), deserializer);
        addDeserializer.addDeserializer(JvmClassMapping.m220c(kClass), deserializer);
        return addDeserializer;
    }

    public static final /* synthetic */ <T> SimpleModule addSerializer(SimpleModule addSerializer, KClass<T> kClass, JsonSerializer<T> serializer) {
        Intrinsics.m19859f(addSerializer, "$this$addSerializer");
        Intrinsics.m19859f(kClass, "kClass");
        Intrinsics.m19859f(serializer, "serializer");
        addSerializer.addSerializer(JvmClassMapping.m219b(kClass), serializer);
        addSerializer.addSerializer(JvmClassMapping.m220c(kClass), serializer);
        return addSerializer;
    }

    public static final /* synthetic */ <T> T convertValue(ObjectMapper convertValue, Object from) {
        Intrinsics.m19859f(convertValue, "$this$convertValue");
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19864k();
        return (T) convertValue.convertValue(from, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$convertValue$$inlined$jacksonTypeRef$1
        });
    }

    public static final JsonMapper.Builder jacksonMapperBuilder() {
        JsonMapper.Builder builderAddModule = JsonMapper.builder().addModule(kotlinModule$default(null, 1, null));
        Intrinsics.m19858e(builderAddModule, "JsonMapper.builder().addModule(kotlinModule())");
        return builderAddModule;
    }

    public static final ObjectMapper jacksonObjectMapper() {
        return jsonMapper(C46001.INSTANCE);
    }

    public static final /* synthetic */ <T> TypeReference<T> jacksonTypeRef() {
        Intrinsics.m19864k();
        return new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt.jacksonTypeRef.1
        };
    }

    public static final JsonMapper jsonMapper(Function1<? super JsonMapper.Builder, Unit> initializer) {
        Intrinsics.m19859f(initializer, "initializer");
        JsonMapper.Builder builder = JsonMapper.builder();
        Intrinsics.m19858e(builder, "builder");
        initializer.invoke(builder);
        JsonMapper jsonMapperBuild = builder.build();
        Intrinsics.m19858e(jsonMapperBuild, "builder.build()");
        return jsonMapperBuild;
    }

    public static /* synthetic */ JsonMapper jsonMapper$default(Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            function1 = C46021.INSTANCE;
        }
        return jsonMapper(function1);
    }

    public static final KotlinModule kotlinModule(Function1<? super KotlinModule.Builder, Unit> initializer) {
        Intrinsics.m19859f(initializer, "initializer");
        KotlinModule.Builder builder = new KotlinModule.Builder();
        initializer.invoke(builder);
        return builder.build();
    }

    public static /* synthetic */ KotlinModule kotlinModule$default(Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            function1 = C46031.INSTANCE;
        }
        return kotlinModule(function1);
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, JsonParser jp) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(jp, "jp");
        Intrinsics.m19864k();
        return (T) readValue.readValue(jp, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$1
        });
    }

    public static final /* synthetic */ <T> T readValueTyped(ObjectReader readValueTyped, JsonParser jp) {
        Intrinsics.m19859f(readValueTyped, "$this$readValueTyped");
        Intrinsics.m19859f(jp, "jp");
        Intrinsics.m19864k();
        return (T) readValueTyped.readValue(jp, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValueTyped$$inlined$jacksonTypeRef$1
        });
    }

    public static final /* synthetic */ <T> MappingIterator<T> readValues(ObjectMapper readValues, JsonParser jp) {
        Intrinsics.m19859f(readValues, "$this$readValues");
        Intrinsics.m19859f(jp, "jp");
        Intrinsics.m19864k();
        MappingIterator<T> values = readValues.readValues(jp, (TypeReference) new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValues$$inlined$jacksonTypeRef$1
        });
        Intrinsics.m19858e(values, "readValues(jp, jacksonTypeRef<T>())");
        return values;
    }

    public static final /* synthetic */ <T> Iterator<T> readValuesTyped(ObjectReader readValuesTyped, JsonParser jp) {
        Intrinsics.m19859f(readValuesTyped, "$this$readValuesTyped");
        Intrinsics.m19859f(jp, "jp");
        Intrinsics.m19864k();
        Iterator<T> values = readValuesTyped.readValues(jp, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValuesTyped$$inlined$jacksonTypeRef$1
        });
        Intrinsics.m19858e(values, "readValues(jp, jacksonTypeRef<T>())");
        return values;
    }

    public static final ObjectMapper registerKotlinModule(ObjectMapper registerKotlinModule) {
        Intrinsics.m19859f(registerKotlinModule, "$this$registerKotlinModule");
        ObjectMapper objectMapperRegisterModule = registerKotlinModule.registerModule(kotlinModule$default(null, 1, null));
        Intrinsics.m19858e(objectMapperRegisterModule, "this.registerModule(kotlinModule())");
        return objectMapperRegisterModule;
    }

    public static final /* synthetic */ <T> T treeToValue(ObjectMapper treeToValue, TreeNode n9) {
        Intrinsics.m19859f(treeToValue, "$this$treeToValue");
        Intrinsics.m19859f(n9, "n");
        Intrinsics.m19865l(4, "T");
        return (T) treeToValue.treeToValue(n9, Object.class);
    }

    public static final JsonMappingException wrapWithPath(JsonMappingException wrapWithPath, Object obj, String refFieldName) {
        Intrinsics.m19859f(wrapWithPath, "$this$wrapWithPath");
        Intrinsics.m19859f(refFieldName, "refFieldName");
        return JsonMappingException.wrapWithPath(wrapWithPath, obj, refFieldName);
    }

    public static final /* synthetic */ <T> T treeToValue(ObjectReader treeToValue, TreeNode n9) {
        Intrinsics.m19859f(treeToValue, "$this$treeToValue");
        Intrinsics.m19859f(n9, "n");
        Intrinsics.m19865l(4, "T");
        return (T) treeToValue.treeToValue(n9, Object.class);
    }

    public static final JsonMappingException wrapWithPath(JsonMappingException wrapWithPath, Object obj, int i9) {
        Intrinsics.m19859f(wrapWithPath, "$this$wrapWithPath");
        return JsonMappingException.wrapWithPath(wrapWithPath, obj, i9);
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, File src) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(src, "src");
        Intrinsics.m19864k();
        return (T) readValue.readValue(src, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$2
        });
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, URL src) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(src, "src");
        Intrinsics.m19864k();
        return (T) readValue.readValue(src, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$3
        });
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, String content) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(content, "content");
        Intrinsics.m19864k();
        return (T) readValue.readValue(content, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$4
        });
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, Reader src) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(src, "src");
        Intrinsics.m19864k();
        return (T) readValue.readValue(src, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$5
        });
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, InputStream src) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(src, "src");
        Intrinsics.m19864k();
        return (T) readValue.readValue(src, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$6
        });
    }

    public static final /* synthetic */ <T> T readValue(ObjectMapper readValue, byte[] src) {
        Intrinsics.m19859f(readValue, "$this$readValue");
        Intrinsics.m19859f(src, "src");
        Intrinsics.m19864k();
        return (T) readValue.readValue(src, new TypeReference<T>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$readValue$$inlined$jacksonTypeRef$7
        });
    }
}
