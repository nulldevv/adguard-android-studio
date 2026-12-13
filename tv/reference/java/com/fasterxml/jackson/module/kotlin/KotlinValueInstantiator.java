package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p007A6.JvmClassMapping;
import p079I6.KFunction;
import p079I6.KParameter;
import p079I6.KType;
import p079I6.KTypeProjection;
import p088J6.KCallables;
import p097K6.KCallablesJvm;
import p097K6.ReflectJvmMapping;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: KotlinValueInstantiator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u0005*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0005*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinValueInstantiator;", "Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;", "src", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "cache", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "strictNullChecks", "<init>", "(Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V", "LI6/j;", "isPrimitive", "(LI6/j;)Z", "Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;", "hasInjectableValueId", "(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Z", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "", "props", "Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;", "buffer", "", "createFromObjectWith", "(Lcom/fasterxml/jackson/databind/DeserializationContext;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;)Ljava/lang/Object;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "Z", "jackson-module-kotlin"}, m19803k = 1, m19804mv = {1, 4, 0})
public final class KotlinValueInstantiator extends StdValueInstantiator {
    private final ReflectionCache cache;
    private final boolean nullIsSameAsDefault;
    private final boolean nullToEmptyCollection;
    private final boolean nullToEmptyMap;
    private final boolean strictNullChecks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinValueInstantiator(StdValueInstantiator src, ReflectionCache cache, boolean z9, boolean z10, boolean z11, boolean z12) {
        super(src);
        Intrinsics.m19859f(src, "src");
        Intrinsics.m19859f(cache, "cache");
        this.cache = cache;
        this.nullToEmptyCollection = z9;
        this.nullToEmptyMap = z10;
        this.nullIsSameAsDefault = z11;
        this.strictNullChecks = z12;
    }

    private final boolean hasInjectableValueId(SettableBeanProperty settableBeanProperty) {
        return settableBeanProperty.getInjectableValueId() != null;
    }

    private final boolean isPrimitive(KParameter kParameter) {
        Type typeM3384h = ReflectJvmMapping.m3384h(kParameter.getType());
        if (typeM3384h instanceof Class) {
            return ((Class) typeM3384h).isPrimitive();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0271  */
    /* JADX WARN: Code duplicated, block: B:163:0x0337  */
    /* JADX WARN: Code duplicated, block: B:166:0x0340 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    /* JADX WARN: Code duplicated, block: B:93:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0189  */
    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    public Object createFromObjectWith(DeserializationContext ctxt, SettableBeanProperty[] props, PropertyValueBuffer buffer) throws IllegalAccessException, JsonMappingException {
        KFunction<Object> kFunctionKotlinFromJava;
        int i9;
        Object parameter;
        String str;
        KType kTypeM2465c;
        String str2;
        String str3;
        JavaType type;
        KType kTypeM2465c2;
        String str4;
        KTypeProjection kTypeProjection;
        KType kTypeM2465c3;
        KType kTypeM2465c4;
        KTypeProjection kTypeProjection2;
        KType kTypeM2465c5;
        JavaType type2;
        Field it;
        Object objMo3864p;
        SettableBeanProperty[] props2 = props;
        PropertyValueBuffer buffer2 = buffer;
        Intrinsics.m19859f(ctxt, "ctxt");
        Intrinsics.m19859f(props2, "props");
        Intrinsics.m19859f(buffer2, "buffer");
        AnnotatedWithParams _withArgsCreator = this._withArgsCreator;
        if (_withArgsCreator instanceof AnnotatedConstructor) {
            ReflectionCache reflectionCache = this.cache;
            Intrinsics.m19858e(_withArgsCreator, "_withArgsCreator");
            AnnotatedElement annotated = _withArgsCreator.getAnnotated();
            if (annotated == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
            }
            kFunctionKotlinFromJava = reflectionCache.kotlinFromJava((Constructor<Object>) annotated);
        } else {
            if (!(_withArgsCreator instanceof AnnotatedMethod)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Expected a constructor or method to create a Kotlin object, instead found ");
                AnnotatedWithParams _withArgsCreator2 = this._withArgsCreator;
                Intrinsics.m19858e(_withArgsCreator2, "_withArgsCreator");
                sb.append(_withArgsCreator2.getAnnotated().getClass().getName());
                throw new IllegalStateException(sb.toString());
            }
            ReflectionCache reflectionCache2 = this.cache;
            Intrinsics.m19858e(_withArgsCreator, "_withArgsCreator");
            AnnotatedElement annotated2 = _withArgsCreator.getAnnotated();
            if (annotated2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Method");
            }
            kFunctionKotlinFromJava = reflectionCache2.kotlinFromJava((Method) annotated2);
        }
        KFunction<Object> kFunction = kFunctionKotlinFromJava;
        if (kFunction == null) {
            return super.createFromObjectWith(ctxt, props, buffer);
        }
        if (KCallables.m2948a(kFunction) != null) {
            return super.createFromObjectWith(ctxt, props, buffer);
        }
        boolean z9 = true;
        int length = (KCallables.m2949b(kFunction) != null ? 1 : 0) + props2.length;
        KParameter[] kParameterArr = new KParameter[length];
        Object[] objArr = new Object[length];
        if (KCallables.m2949b(kFunction) != null) {
            KParameter kParameterM2949b = KCallables.m2949b(kFunction);
            Intrinsics.m19856c(kParameterM2949b);
            KClass kClassM222e = JvmClassMapping.m222e(Types.erasedType(kParameterM2949b.getType()));
            if (!kClassM222e.mo3865r()) {
                return super.createFromObjectWith(ctxt, props, buffer);
            }
            try {
                objMo3864p = kClassM222e.mo3864p();
            } catch (IllegalAccessException e9) {
                Class<?> enclosingClass = JvmClassMapping.m219b(kClassM222e).getEnclosingClass();
                Intrinsics.m19858e(enclosingClass, "possibleCompanion.java.enclosingClass");
                Field[] fields = enclosingClass.getFields();
                Intrinsics.m19858e(fields, "possibleCompanion.java.enclosingClass.fields");
                int length2 = fields.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        it = null;
                        break;
                    }
                    it = fields[i10];
                    Intrinsics.m19858e(it, "it");
                    if (Intrinsics.m19854a(it.getName(), "Companion")) {
                        break;
                    }
                    i10++;
                }
                if (it == null) {
                    throw e9;
                }
                boolean zIsAccessible = it.isAccessible();
                if ((!zIsAccessible && ctxt.getConfig().isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) || (zIsAccessible && ctxt.getConfig().isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS))) {
                    it.setAccessible(true);
                }
                objMo3864p = it.get(null);
                if (objMo3864p == null) {
                    throw e9;
                }
            }
            objArr[0] = objMo3864p;
            kParameterArr[0] = KCallables.m2949b(kFunction);
            i9 = 1;
        } else {
            i9 = 0;
        }
        Iterator it2 = KCallables.m2950c(kFunction).iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                Collections5.m22335w();
            }
            KParameter kParameter = (KParameter) next;
            SettableBeanProperty settableBeanProperty = props2[i11];
            boolean zHasParameter = buffer2.hasParameter(settableBeanProperty) ^ z9;
            if (zHasParameter && kParameter.mo2458s()) {
                i11 = i12;
            } else {
                if (!zHasParameter || isPrimitive(kParameter) || hasInjectableValueId(settableBeanProperty)) {
                    parameter = buffer2.getParameter(settableBeanProperty);
                    if (this.nullIsSameAsDefault && parameter == null && kParameter.mo2458s()) {
                        i11 = i12;
                    }
                } else {
                    JsonDeserializer<Object> valueDeserializer = settableBeanProperty.getValueDeserializer();
                    parameter = valueDeserializer != null ? valueDeserializer.getNullValue(ctxt) : null;
                }
                if (parameter == null) {
                    if (this.nullToEmptyCollection) {
                        JavaType type3 = settableBeanProperty.getType();
                        Intrinsics.m19858e(type3, "jsonProp.type");
                        if (type3.isCollectionLikeType()) {
                            parameter = new NullsAsEmptyProvider(settableBeanProperty.getValueDeserializer()).getNullValue(ctxt);
                        } else if (this.nullToEmptyMap) {
                            type2 = settableBeanProperty.getType();
                            Intrinsics.m19858e(type2, "jsonProp.type");
                            if (type2.isMapLikeType()) {
                                parameter = new NullsAsEmptyProvider(settableBeanProperty.getValueDeserializer()).getNullValue(ctxt);
                            }
                        }
                    } else if (this.nullToEmptyMap) {
                        type2 = settableBeanProperty.getType();
                        Intrinsics.m19858e(type2, "jsonProp.type");
                        if (type2.isMapLikeType()) {
                            parameter = new NullsAsEmptyProvider(settableBeanProperty.getValueDeserializer()).getNullValue(ctxt);
                        }
                    }
                }
                boolean z10 = ReflectJvmMapping.m3384h(kParameter.getType()) instanceof TypeVariable;
                Iterator it3 = it2;
                if ((parameter == null && zHasParameter && settableBeanProperty.isRequired()) || (!z10 && parameter == null && !kParameter.getType().mo2461k())) {
                    MissingKotlinParameterException missingKotlinParameterException = new MissingKotlinParameterException(kParameter, ctxt.getParser(), "Instantiation of " + getValueTypeDesc() + " value failed for JSON property " + settableBeanProperty.getName() + " due to missing (therefore NULL) value for creator parameter " + kParameter.getName() + " which is a non-nullable type");
                    Class<?> valueClass = getValueClass();
                    String name = settableBeanProperty.getName();
                    Intrinsics.m19858e(name, "jsonProp.name");
                    JsonMappingException jsonMappingExceptionWrapWithPath = ExtensionsKt.wrapWithPath(missingKotlinParameterException, valueClass, name);
                    Intrinsics.m19858e(jsonMappingExceptionWrapWithPath, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                    throw jsonMappingExceptionWrapWithPath;
                }
                if (this.strictNullChecks && parameter != null) {
                    JavaType type4 = settableBeanProperty.getType();
                    Intrinsics.m19858e(type4, "jsonProp.type");
                    if (type4.isCollectionLikeType() && (kTypeProjection2 = (KTypeProjection) _Collections.m21926p0(kParameter.getType().getArguments(), 0)) != null && (kTypeM2465c5 = kTypeProjection2.m2465c()) != null && !kTypeM2465c5.mo2461k()) {
                        Collection collection = (Collection) parameter;
                        if (!collection.isEmpty()) {
                            Iterator it4 = collection.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    str = null;
                                    kTypeM2465c = null;
                                    break;
                                }
                                if (it4.next() == null) {
                                    str = "collection";
                                    kTypeM2465c = kParameter.getType().getArguments().get(0).m2465c();
                                    break;
                                }
                            }
                        } else {
                            str = null;
                            kTypeM2465c = null;
                            break;
                        }
                    } else {
                        str = null;
                        kTypeM2465c = null;
                        break;
                    }
                    JavaType type5 = settableBeanProperty.getType();
                    Intrinsics.m19858e(type5, "jsonProp.type");
                    if (type5.isMapLikeType()) {
                        str2 = str;
                        KTypeProjection kTypeProjection3 = (KTypeProjection) _Collections.m21926p0(kParameter.getType().getArguments(), 1);
                        if (kTypeProjection3 != null && (kTypeM2465c4 = kTypeProjection3.m2465c()) != null && !kTypeM2465c4.mo2461k()) {
                            Map map = (Map) parameter;
                            if (!map.isEmpty()) {
                                Iterator it5 = map.entrySet().iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        if (((Map.Entry) it5.next()).getValue() == null) {
                                            str3 = "map";
                                            kTypeM2465c = kParameter.getType().getArguments().get(1).m2465c();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        type = settableBeanProperty.getType();
                        Intrinsics.m19858e(type, "jsonProp.type");
                        if (type.isArrayType() && (kTypeProjection = (KTypeProjection) _Collections.m21926p0(kParameter.getType().getArguments(), 0)) != null && (kTypeM2465c3 = kTypeProjection.m2465c()) != null && !kTypeM2465c3.mo2461k()) {
                            Object[] objArr2 = (Object[]) parameter;
                            int length3 = objArr2.length;
                            int i13 = 0;
                            while (true) {
                                if (i13 < length3) {
                                    if (objArr2[i13] == null) {
                                        kTypeM2465c2 = kParameter.getType().getArguments().get(0).m2465c();
                                        str4 = "array";
                                    } else {
                                        i13++;
                                    }
                                }
                                if (str4 != null && kTypeM2465c2 != null) {
                                    MissingKotlinParameterException missingKotlinParameterException2 = new MissingKotlinParameterException(kParameter, ctxt.getParser(), "Instantiation of " + kTypeM2465c2 + ' ' + str4 + " failed for JSON property " + settableBeanProperty.getName() + " due to null value in a " + str4 + " that does not allow null values");
                                    Class<?> valueClass2 = getValueClass();
                                    String name2 = settableBeanProperty.getName();
                                    Intrinsics.m19858e(name2, "jsonProp.name");
                                    JsonMappingException jsonMappingExceptionWrapWithPath2 = ExtensionsKt.wrapWithPath(missingKotlinParameterException2, valueClass2, name2);
                                    Intrinsics.m19858e(jsonMappingExceptionWrapWithPath2, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                                    throw jsonMappingExceptionWrapWithPath2;
                                }
                            }
                        }
                        kTypeM2465c2 = kTypeM2465c;
                        str4 = str3;
                        if (str4 != null) {
                            MissingKotlinParameterException missingKotlinParameterException3 = new MissingKotlinParameterException(kParameter, ctxt.getParser(), "Instantiation of " + kTypeM2465c2 + ' ' + str4 + " failed for JSON property " + settableBeanProperty.getName() + " due to null value in a " + str4 + " that does not allow null values");
                            Class<?> valueClass3 = getValueClass();
                            String name3 = settableBeanProperty.getName();
                            Intrinsics.m19858e(name3, "jsonProp.name");
                            JsonMappingException jsonMappingExceptionWrapWithPath3 = ExtensionsKt.wrapWithPath(missingKotlinParameterException3, valueClass3, name3);
                            Intrinsics.m19858e(jsonMappingExceptionWrapWithPath3, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                            throw jsonMappingExceptionWrapWithPath3;
                        }
                    } else {
                        str2 = str;
                    }
                    str3 = str2;
                    type = settableBeanProperty.getType();
                    Intrinsics.m19858e(type, "jsonProp.type");
                    if (type.isArrayType()) {
                        kTypeM2465c2 = kTypeM2465c;
                        str4 = str3;
                    } else {
                        kTypeM2465c2 = kTypeM2465c;
                        str4 = str3;
                    }
                    if (str4 != null) {
                        MissingKotlinParameterException missingKotlinParameterException4 = new MissingKotlinParameterException(kParameter, ctxt.getParser(), "Instantiation of " + kTypeM2465c2 + ' ' + str4 + " failed for JSON property " + settableBeanProperty.getName() + " due to null value in a " + str4 + " that does not allow null values");
                        Class<?> valueClass4 = getValueClass();
                        String name4 = settableBeanProperty.getName();
                        Intrinsics.m19858e(name4, "jsonProp.name");
                        JsonMappingException jsonMappingExceptionWrapWithPath4 = ExtensionsKt.wrapWithPath(missingKotlinParameterException4, valueClass4, name4);
                        Intrinsics.m19858e(jsonMappingExceptionWrapWithPath4, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                        throw jsonMappingExceptionWrapWithPath4;
                    }
                }
                objArr[i9] = parameter;
                kParameterArr[i9] = kParameter;
                i9++;
                props2 = props;
                buffer2 = buffer;
                it2 = it3;
                i11 = i12;
            }
            z9 = true;
        }
        int i14 = 0;
        if (i9 == length && KCallables.m2949b(kFunction) == null) {
            return super.createFromObjectWith(ctxt, objArr);
        }
        boolean zM3373a = KCallablesJvm.m3373a(kFunction);
        if ((!zM3373a && ctxt.getConfig().isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) || (zM3373a && ctxt.getConfig().isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS))) {
            KCallablesJvm.m3374b(kFunction, true);
        }
        Map<KParameter, ? extends Object> linkedHashMap = new LinkedHashMap<>();
        ArrayList arrayList = new ArrayList(length);
        int i15 = 0;
        while (i15 < length) {
            KParameter kParameter2 = kParameterArr[i15];
            int i16 = i14 + 1;
            if (kParameter2 != null) {
                linkedHashMap.put(kParameter2, objArr[i14]);
            }
            arrayList.add(Unit.f18551a);
            i15++;
            i14 = i16;
        }
        return kFunction.callBy(linkedHashMap);
    }
}
