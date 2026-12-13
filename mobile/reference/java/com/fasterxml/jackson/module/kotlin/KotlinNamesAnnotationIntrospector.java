package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.util.BeanUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p008A7.KFunction;
import p008A7.KParameter;
import p008A7.KProperty6;
import p018B7.KClasses;
import p028C7.ReflectJvmMapping;
import p038D7.KotlinReflectionInternalError;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p477s7.JvmClassMapping;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\u0002\u0010\tJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020 H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "module", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "cache", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "ignoredClassesForImplyingJsonCreator", "", "Lkotlin/reflect/KClass;", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;Ljava/util/Set;)V", "getCache", "()Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "getIgnoredClassesForImplyingJsonCreator", "()Ljava/util/Set;", "getModule", "()Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "findImplicitPropertyName", "", "member", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "findKotlinParameterName", "param", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "findRenameByField", "Lcom/fasterxml/jackson/databind/PropertyName;", "config", "Lcom/fasterxml/jackson/databind/cfg/MapperConfig;", "field", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;", "implName", "hasCreatorAnnotation", "", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
public final class KotlinNamesAnnotationIntrospector extends NopAnnotationIntrospector {
    private final ReflectionCache cache;
    private final Set<KClass<?>> ignoredClassesForImplyingJsonCreator;
    private final KotlinModule module;

    /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1 */
    /* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
    @Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "it", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;", "invoke"}, m34210k = 3, m34211mv = {1, 4, 0})
    public static final class C72031 extends Lambda implements Function1<AnnotatedConstructor, Boolean> {
        final /* synthetic */ Annotated $member;

        /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LA7/f;", "", "invoke", "(LA7/f;)Z", "isPossibleSingleString"}, m34210k = 3, m34211mv = {1, 4, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<KFunction<?>, Boolean> {
            final /* synthetic */ Set $propertyNames;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Set set) {
                super(1);
                this.$propertyNames = set;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(KFunction<?> kFunction) {
                return Boolean.valueOf(invoke2(kFunction));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(KFunction<?> isPossibleSingleString) {
                Intrinsics3.m34267g(isPossibleSingleString, "$this$isPossibleSingleString");
                if (isPossibleSingleString.getParameters().size() != 1 || _Collections.m28197b0(this.$propertyNames, isPossibleSingleString.getParameters().get(0).getName()) || !Intrinsics3.m34262b(ReflectJvmMapping.m1386h(isPossibleSingleString.getParameters().get(0).getType()), String.class)) {
                    return false;
                }
                List<Annotation> annotations = isPossibleSingleString.getParameters().get(0).getAnnotations();
                if (!(annotations instanceof Collection) || !annotations.isEmpty()) {
                    Iterator<T> it = annotations.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics3.m34262b(JvmClassMapping.m37983b(JvmClassMapping.m37982a((Annotation) it.next())), JsonProperty.class)) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "LA7/f;", "invoke", "(Ljava/util/Collection;)Ljava/util/Collection;", "filterOutSingleStringCallables"}, m34210k = 3, m34211mv = {1, 4, 0})
        public static final class AnonymousClass2 extends Lambda implements Function1<Collection<? extends KFunction<?>>, Collection<? extends KFunction<?>>> {
            final /* synthetic */ AnonymousClass1 $isPossibleSingleString$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AnonymousClass1 anonymousClass1) {
                super(1);
                this.$isPossibleSingleString$1 = anonymousClass1;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public final Collection<KFunction<?>> invoke(Collection<? extends KFunction<?>> filterOutSingleStringCallables) {
                Intrinsics3.m34267g(filterOutSingleStringCallables, "$this$filterOutSingleStringCallables");
                ArrayList arrayList = new ArrayList();
                for (Object obj : filterOutSingleStringCallables) {
                    if (!this.$isPossibleSingleString$1.invoke2((KFunction<?>) obj)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C72031(Annotated annotated) {
            super(1);
            this.$member = annotated;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(AnnotatedConstructor annotatedConstructor) {
            return Boolean.valueOf(invoke2(annotatedConstructor));
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2(AnnotatedConstructor it) {
            boolean z9;
            boolean z10;
            int i10;
            Collection<KFunction<?>> collectionM766b;
            Collection<KFunction<?>> collectionInvoke;
            Intrinsics3.m34267g(it, "it");
            ReflectionCache cache = KotlinNamesAnnotationIntrospector.this.getCache();
            Class<?> declaringClass = ((AnnotatedConstructor) this.$member).getDeclaringClass();
            if (declaringClass == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            }
            KClass<Object> kClassKotlinFromJava = cache.kotlinFromJava(declaringClass);
            ReflectionCache cache2 = KotlinNamesAnnotationIntrospector.this.getCache();
            Constructor<?> annotated = ((AnnotatedConstructor) this.$member).getAnnotated();
            if (annotated == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
            }
            KFunction<?> kFunctionKotlinFromJava = cache2.kotlinFromJava(annotated);
            if (kFunctionKotlinFromJava == null) {
                return false;
            }
            boolean z11 = Intrinsics3.m34262b(KClasses.m770f(kClassKotlinFromJava), kFunctionKotlinFromJava) || (KClasses.m770f(kClassKotlinFromJava) == null && kClassKotlinFromJava.mo2016g().size() == 1);
            Collection collectionM769e = KClasses.m769e(kClassKotlinFromJava);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionM769e, 10));
            Iterator it2 = collectionM769e.iterator();
            while (it2.hasNext()) {
                arrayList.add(((KProperty6) it2.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(_Collections.m28202d1(arrayList));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(anonymousClass1);
            Collection<KFunction<?>> collectionInvoke2 = anonymousClass2.invoke((Collection<? extends KFunction<?>>) kClassKotlinFromJava.mo2016g());
            if (!(collectionInvoke2 instanceof Collection) || !collectionInvoke2.isEmpty()) {
                Iterator<T> it3 = collectionInvoke2.iterator();
                loop5: while (true) {
                    if (!it3.hasNext()) {
                        z9 = false;
                        break;
                    }
                    List<Annotation> annotations = ((KFunction) it3.next()).getAnnotations();
                    if (!(annotations instanceof Collection) || !annotations.isEmpty()) {
                        Iterator<T> it4 = annotations.iterator();
                        while (it4.hasNext()) {
                            if (Intrinsics3.m34262b(JvmClassMapping.m37983b(JvmClassMapping.m37982a((Annotation) it4.next())), JsonCreator.class)) {
                                z9 = true;
                                break loop5;
                            }
                        }
                    }
                }
            } else {
                z9 = false;
                break;
            }
            JavaType type = ((AnnotatedConstructor) this.$member).getType();
            Intrinsics3.m34266f(type, "member.type");
            Class<?> rawClass = type.getRawClass();
            Intrinsics3.m34266f(rawClass, "member.type.rawClass");
            KClass<?> kClassM765a = KClasses.m765a(JvmClassMapping.m37986e(rawClass));
            if (kClassM765a != null && (collectionM766b = KClasses.m766b(kClassM765a)) != null && (collectionInvoke = anonymousClass2.invoke((Collection<? extends KFunction<?>>) collectionM766b)) != null && !collectionInvoke.isEmpty()) {
                Iterator<T> it5 = collectionInvoke.iterator();
                loop1: while (true) {
                    if (!it5.hasNext()) {
                        z10 = false;
                        break;
                    }
                    KFunction kFunction = (KFunction) it5.next();
                    List<Annotation> annotations2 = kFunction.getAnnotations();
                    if (!(annotations2 instanceof Collection) || !annotations2.isEmpty()) {
                        Iterator<T> it6 = annotations2.iterator();
                        while (it6.hasNext()) {
                            if (Intrinsics3.m34262b(JvmClassMapping.m37983b(JvmClassMapping.m37982a((Annotation) it6.next())), JvmPlatformAnnotations.class)) {
                                List<Annotation> annotations3 = kFunction.getAnnotations();
                                if (!(annotations3 instanceof Collection) || !annotations3.isEmpty()) {
                                    Iterator<T> it7 = annotations3.iterator();
                                    while (it7.hasNext()) {
                                        if (Intrinsics3.m34262b(JvmClassMapping.m37983b(JvmClassMapping.m37982a((Annotation) it7.next())), JsonCreator.class)) {
                                            z10 = true;
                                            break loop1;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
            } else {
                z10 = false;
                break;
            }
            int size = kFunctionKotlinFromJava.getParameters().size();
            List<KParameter> parameters = kFunctionKotlinFromJava.getParameters();
            if ((parameters instanceof Collection) && parameters.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it8 = parameters.iterator();
                i10 = 0;
                while (it8.hasNext()) {
                    if (((KParameter) it8.next()).getName() != null && (i10 = i10 + 1) < 0) {
                        Collections4.m28633v();
                    }
                }
            }
            return (!z11 || z9 || z10 || !(size == i10) || anonymousClass1.invoke2(kFunctionKotlinFromJava) || KotlinNamesAnnotationIntrospector.this.getIgnoredClassesForImplyingJsonCreator().contains(kClassKotlinFromJava)) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KotlinNamesAnnotationIntrospector(KotlinModule module, ReflectionCache cache, Set<? extends KClass<?>> ignoredClassesForImplyingJsonCreator) {
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(cache, "cache");
        Intrinsics3.m34267g(ignoredClassesForImplyingJsonCreator, "ignoredClassesForImplyingJsonCreator");
        this.module = module;
        this.cache = cache;
        this.ignoredClassesForImplyingJsonCreator = ignoredClassesForImplyingJsonCreator;
    }

    private final String findKotlinParameterName(AnnotatedParameter param) {
        List<KParameter> parameters;
        KParameter kParameter;
        List<KParameter> parameters2;
        List<KParameter> parameters3;
        KParameter kParameter2;
        KFunction kFunctionM1388j;
        List<KParameter> parameters4;
        KParameter kParameter3;
        List<KParameter> parameters5;
        Class<?> declaringClass = param.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "param.declaringClass");
        if (!KotlinModule2.isKotlinClass(declaringClass)) {
            return null;
        }
        AnnotatedWithParams owner = param.getOwner();
        Intrinsics3.m34266f(owner, "param.owner");
        Member member = owner.getMember();
        int size = 0;
        if (member instanceof Constructor) {
            Constructor constructor = (Constructor) member;
            int length = constructor.getParameterTypes().length;
            try {
                KFunction kFunctionM1388j2 = ReflectJvmMapping.m1388j(constructor);
                if (kFunctionM1388j2 != null && (parameters5 = kFunctionM1388j2.getParameters()) != null) {
                    size = parameters5.size();
                }
            } catch (KotlinReflectionInternalError | UnsupportedOperationException unused) {
            }
            if (size <= 0 || size != length || (kFunctionM1388j = ReflectJvmMapping.m1388j(constructor)) == null || (parameters4 = kFunctionM1388j.getParameters()) == null || (kParameter3 = parameters4.get(param.getIndex())) == null) {
                return null;
            }
            return kParameter3.getName();
        }
        if (!(member instanceof Method)) {
            return null;
        }
        try {
            KFunction<?> kFunctionM1389k = ReflectJvmMapping.m1389k((Method) member);
            int index = ((kFunctionM1389k == null || (parameters3 = kFunctionM1389k.getParameters()) == null || (kParameter2 = (KParameter) _Collections.m28216n0(parameters3)) == null) ? null : kParameter2.getKind()) != KParameter.a.VALUE ? param.getIndex() + 1 : param.getIndex();
            if (kFunctionM1389k != null && (parameters2 = kFunctionM1389k.getParameters()) != null) {
                size = parameters2.size();
            }
            if (size <= index || kFunctionM1389k == null || (parameters = kFunctionM1389k.getParameters()) == null || (kParameter = parameters.get(index)) == null) {
                return null;
            }
            return kParameter.getName();
        } catch (KotlinReflectionInternalError unused2) {
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findImplicitPropertyName(AnnotatedMember member) {
        Intrinsics3.m34267g(member, "member");
        if (member instanceof AnnotatedParameter) {
            return findKotlinParameterName((AnnotatedParameter) member);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public PropertyName findRenameByField(MapperConfig<?> config, AnnotatedField field, PropertyName implName) {
        String strStdManglePropertyName;
        Intrinsics3.m34267g(config, "config");
        Intrinsics3.m34267g(field, "field");
        Intrinsics3.m34267g(implName, "implName");
        String origSimple = implName.getSimpleName();
        Class<?> declaringClass = field.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "field.declaringClass");
        if (KotlinModule2.isKotlinClass(declaringClass)) {
            Intrinsics3.m34266f(origSimple, "origSimple");
            if (StringsJVM.m8988K(origSimple, "is", false, 2, null) && (strStdManglePropertyName = BeanUtil.stdManglePropertyName(origSimple, 2)) != null && !strStdManglePropertyName.equals(origSimple)) {
                return PropertyName.construct(strStdManglePropertyName);
            }
        }
        return null;
    }

    public final ReflectionCache getCache() {
        return this.cache;
    }

    public final Set<KClass<?>> getIgnoredClassesForImplyingJsonCreator() {
        return this.ignoredClassesForImplyingJsonCreator;
    }

    public final KotlinModule getModule() {
        return this.module;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public boolean hasCreatorAnnotation(Annotated member) {
        Intrinsics3.m34267g(member, "member");
        if (!(member instanceof AnnotatedConstructor)) {
            return false;
        }
        AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) member;
        Class<?> declaringClass = annotatedConstructor.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "member.declaringClass");
        if (declaringClass.isEnum() || annotatedConstructor.getParameterCount() <= 0) {
            return false;
        }
        Class<?> declaringClass2 = annotatedConstructor.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass2, "member.declaringClass");
        if (KotlinModule2.isKotlinClass(declaringClass2)) {
            return this.cache.checkConstructorIsCreatorAnnotated(annotatedConstructor, new C72031(member));
        }
        return false;
    }
}
