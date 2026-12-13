package com.fasterxml.jackson.module.kotlin;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008A7.KFunction;
import p008A7.KParameter;
import p008A7.KProperty;
import p008A7.KProperty3;
import p008A7.KProperty4;
import p008A7.KProperty6;
import p008A7.KType;
import p018B7.KClasses;
import p018B7.KClassifiers;
import p028C7.ReflectJvmMapping;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: KotlinAnnotationIntrospector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\u0016H\u0002¢\u0006\u0004\b\u0010\u0010\u0017J\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\u0018H\u0002¢\u0006\u0004\b\r\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ%\u0010 \u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001e*\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\"*\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020%H\u0002¢\u0006\u0004\b\r\u0010&J\u001f\u0010)\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010*J\u001f\u0010,\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b,\u0010*J\u0013\u0010.\u001a\u00020\u0006*\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b\r\u00102J%\u00108\u001a\u0004\u0018\u0001072\n\u00104\u001a\u0006\u0012\u0002\b\u0003032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@¨\u0006A"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "cache", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "<init>", "(Lcom/fasterxml/jackson/databind/Module$SetupContext;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZ)V", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;", "hasRequiredMarker", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;)Ljava/lang/Boolean;", "Ljava/lang/reflect/AccessibleObject;", "isRequiredByAnnotation", "(Ljava/lang/reflect/AccessibleObject;)Ljava/lang/Boolean;", "byAnnotation", "byNullability", "requiredAnnotationOrNullability", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)Ljava/lang/Boolean;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Ljava/lang/Boolean;", "LA7/f;", "isGetterLike", "(LA7/f;)Z", "isSetterLike", "LA7/m;", "", "getCorrespondingGetter", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)LA7/m;", "LA7/i$a;", "getCorrespondingSetter", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)LA7/i$a;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/Boolean;", "", "index", "isConstructorParameterRequired", "(LA7/f;I)Z", "isMethodParameterRequired", "isParameterRequired", "LA7/n;", "isRequired", "(LA7/n;)Z", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "m", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean;", "Lcom/fasterxml/jackson/databind/cfg/MapperConfig;", "config", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "a", "Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;", "findCreatorAnnotation", "(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;", "", "Lcom/fasterxml/jackson/databind/jsontype/NamedType;", "findSubtypes", "(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/util/List;", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "Z", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
public final class KotlinAnnotationIntrospector extends NopAnnotationIntrospector {
    private final ReflectionCache cache;
    private final Module.SetupContext context;
    private final boolean nullIsSameAsDefault;
    private final boolean nullToEmptyCollection;
    private final boolean nullToEmptyMap;

    public KotlinAnnotationIntrospector(Module.SetupContext context, ReflectionCache cache, boolean z9, boolean z10, boolean z11) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(cache, "cache");
        this.context = context;
        this.cache = cache;
        this.nullToEmptyCollection = z9;
        this.nullToEmptyMap = z10;
        this.nullIsSameAsDefault = z11;
    }

    private final KProperty6<? extends Object, Object> getCorrespondingGetter(AnnotatedMethod annotatedMethod) {
        Object next;
        Method member = annotatedMethod.getMember();
        Intrinsics3.m34266f(member, "member");
        Class<?> declaringClass = member.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "member.declaringClass");
        Iterator it = KClasses.m767c(JvmClassMapping.m37986e(declaringClass)).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(ReflectJvmMapping.m1384f(((KProperty6) next).getGetter()), annotatedMethod.getMember())) {
                return (KProperty6) next;
            }
        }
        next = null;
        return (KProperty6) next;
    }

    private final KProperty3.a<? extends Object, Object> getCorrespondingSetter(AnnotatedMethod annotatedMethod) {
        Object next;
        Method member = annotatedMethod.getMember();
        Intrinsics3.m34266f(member, "member");
        Class<?> declaringClass = member.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "member.declaringClass");
        Iterator it = KClasses.m767c(JvmClassMapping.m37986e(declaringClass)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            KProperty6 kProperty6 = (KProperty6) next;
            if ((kProperty6 instanceof KProperty3) && Intrinsics3.m34262b(ReflectJvmMapping.m1385g((KProperty) kProperty6), annotatedMethod.getMember())) {
                break;
            }
        }
        KProperty6 kProperty7 = (KProperty6) next;
        if (!(kProperty7 instanceof KProperty3)) {
            kProperty7 = null;
        }
        KProperty3 kProperty3 = (KProperty3) kProperty7;
        if (kProperty3 != null) {
            return kProperty3.getSetter();
        }
        return null;
    }

    private final boolean isConstructorParameterRequired(KFunction<?> kFunction, int i10) {
        return isParameterRequired(kFunction, i10);
    }

    private final boolean isGetterLike(KFunction<?> kFunction) {
        return kFunction.getParameters().size() == 1;
    }

    private final boolean isMethodParameterRequired(KFunction<?> kFunction, int i10) {
        return isParameterRequired(kFunction, i10 + 1);
    }

    private final boolean isParameterRequired(KFunction<?> kFunction, int i10) {
        KParameter kParameter = kFunction.getParameters().get(i10);
        KType type = kParameter.getType();
        Type typeM1386h = ReflectJvmMapping.m1386h(type);
        boolean zIsPrimitive = typeM1386h instanceof Class ? ((Class) typeM1386h).isPrimitive() : false;
        if (type.mo229l() || kParameter.mo226t()) {
            return false;
        }
        return !zIsPrimitive || this.context.isEnabled(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);
    }

    private final boolean isRequired(KType kType) {
        return !kType.mo229l();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    private final Boolean isRequiredByAnnotation(AccessibleObject accessibleObject) {
        Annotation[] annotations = accessibleObject.getAnnotations();
        if (annotations == null) {
            return null;
        }
        for (Annotation annotation : annotations) {
            if (Intrinsics3.m34262b(JvmClassMapping.m37982a(annotation), Reflection.m34216b(JsonProperty.class))) {
                if (annotation != null) {
                    return Boolean.valueOf(((JsonProperty) annotation).required());
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return Boolean.valueOf(((JsonProperty) annotation).required());
        }
        return null;
    }

    private final boolean isSetterLike(KFunction<?> kFunction) {
        return kFunction.getParameters().size() == 2 && Intrinsics3.m34262b(kFunction.getReturnType(), KClassifiers.m775c(Reflection.m34216b(Unit.class), null, false, null, 7, null));
    }

    private final Boolean requiredAnnotationOrNullability(Boolean byAnnotation, Boolean byNullability) {
        if (byAnnotation == null || byNullability == null) {
            return byNullability != null ? byNullability : byAnnotation;
        }
        return Boolean.valueOf(byAnnotation.booleanValue() || byNullability.booleanValue());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonCreator.Mode findCreatorAnnotation(MapperConfig<?> config, Annotated a10) {
        Intrinsics3.m34267g(config, "config");
        Intrinsics3.m34267g(a10, "a");
        return super.findCreatorAnnotation(config, a10);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public List<NamedType> findSubtypes(Annotated a10) {
        Intrinsics3.m34267g(a10, "a");
        Class<?> rawType = a10.getRawType();
        Intrinsics3.m34266f(rawType, "rawType");
        if (!KotlinModule2.isKotlinClass(rawType)) {
            return null;
        }
        KClass kClassM37986e = JvmClassMapping.m37986e(rawType);
        if (!kClassM37986e.mo2014c()) {
            return null;
        }
        List listMo2018m = kClassM37986e.mo2018m();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo2018m, 10));
        Iterator it = listMo2018m.iterator();
        while (it.hasNext()) {
            arrayList.add(new NamedType(JvmClassMapping.m37983b((KClass) it.next())));
        }
        return _Collections.m28198b1(arrayList);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean hasRequiredMarker(AnnotatedMember m10) {
        Intrinsics3.m34267g(m10, "m");
        return this.cache.javaMemberIsRequired(m10, new KotlinAnnotationIntrospector2(this, m10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean hasRequiredMarker(AnnotatedField annotatedField) {
        KType returnType;
        Member member = annotatedField.getMember();
        if (member == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Field");
        }
        Boolean boolIsRequiredByAnnotation = isRequiredByAnnotation((Field) member);
        Member member2 = annotatedField.getMember();
        if (member2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Field");
        }
        KProperty4<?> kProperty4M1390l = ReflectJvmMapping.m1390l((Field) member2);
        return requiredAnnotationOrNullability(boolIsRequiredByAnnotation, (kProperty4M1390l == null || (returnType = kProperty4M1390l.getReturnType()) == null) ? null : Boolean.valueOf(isRequired(returnType)));
    }

    private final Boolean isRequiredByAnnotation(Method method) {
        Annotation annotation;
        Annotation[] annotations = method.getAnnotations();
        Intrinsics3.m34266f(annotations, "this.annotations");
        int length = annotations.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                annotation = null;
                break;
            }
            annotation = annotations[i10];
            if (Intrinsics3.m34262b(JvmClassMapping.m37983b(JvmClassMapping.m37982a(annotation)), JsonProperty.class)) {
                break;
            }
            i10++;
        }
        if (!(annotation instanceof JsonProperty)) {
            annotation = null;
        }
        JsonProperty jsonProperty = (JsonProperty) annotation;
        if (jsonProperty != null) {
            return Boolean.valueOf(jsonProperty.required());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean hasRequiredMarker(AnnotatedMethod annotatedMethod) {
        KProperty6<? extends Object, Object> correspondingGetter = getCorrespondingGetter(annotatedMethod);
        if (correspondingGetter != null) {
            Method methodM1383e = ReflectJvmMapping.m1383e(correspondingGetter);
            return requiredAnnotationOrNullability(methodM1383e != null ? isRequiredByAnnotation(methodM1383e) : null, Boolean.valueOf(isRequired(correspondingGetter.getReturnType())));
        }
        KProperty3.a<? extends Object, Object> correspondingSetter = getCorrespondingSetter(annotatedMethod);
        if (correspondingSetter != null) {
            Method methodM1384f = ReflectJvmMapping.m1384f(correspondingSetter);
            return requiredAnnotationOrNullability(methodM1384f != null ? isRequiredByAnnotation(methodM1384f) : null, Boolean.valueOf(isMethodParameterRequired(correspondingSetter, 0)));
        }
        Method member = annotatedMethod.getMember();
        Intrinsics3.m34266f(member, "this.member");
        KFunction<?> kFunctionM1389k = ReflectJvmMapping.m1389k(member);
        if (kFunctionM1389k != null) {
            Method methodM1384f2 = ReflectJvmMapping.m1384f(kFunctionM1389k);
            Boolean boolIsRequiredByAnnotation = methodM1384f2 != null ? isRequiredByAnnotation(methodM1384f2) : null;
            if (isGetterLike(kFunctionM1389k)) {
                return requiredAnnotationOrNullability(boolIsRequiredByAnnotation, Boolean.valueOf(isRequired(kFunctionM1389k.getReturnType())));
            }
            if (isSetterLike(kFunctionM1389k)) {
                return requiredAnnotationOrNullability(boolIsRequiredByAnnotation, Boolean.valueOf(isMethodParameterRequired(kFunctionM1389k, 0)));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean hasRequiredMarker(AnnotatedParameter annotatedParameter) {
        KFunction<?> kFunctionM1389k;
        Member member = annotatedParameter.getMember();
        JsonProperty jsonProperty = (JsonProperty) annotatedParameter.getAnnotation(JsonProperty.class);
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = jsonProperty != null ? Boolean.valueOf(jsonProperty.required()) : null;
        if (member instanceof Constructor) {
            KFunction<?> kFunctionM1388j = ReflectJvmMapping.m1388j((Constructor) member);
            if (kFunctionM1388j != null) {
                boolValueOf = Boolean.valueOf(isConstructorParameterRequired(kFunctionM1388j, annotatedParameter.getIndex()));
            }
        } else if ((member instanceof Method) && (kFunctionM1389k = ReflectJvmMapping.m1389k((Method) member)) != null) {
            boolValueOf = Boolean.valueOf(isMethodParameterRequired(kFunctionM1389k, annotatedParameter.getIndex()));
        }
        return requiredAnnotationOrNullability(boolValueOf2, boolValueOf);
    }
}
