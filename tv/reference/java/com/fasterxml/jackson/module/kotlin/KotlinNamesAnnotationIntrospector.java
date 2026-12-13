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
import p007A6.JvmClassMapping;
import p007A6.JvmPlatformAnnotations;
import p079I6.KFunction;
import p079I6.KParameter;
import p079I6.KProperty6;
import p088J6.KClasses;
import p097K6.ReflectJvmMapping;
import p106L6.KotlinReflectionInternalError;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\u0002\u0010\tJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020 H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, m19802d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "module", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "cache", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "ignoredClassesForImplyingJsonCreator", "", "Lkotlin/reflect/KClass;", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;Ljava/util/Set;)V", "getCache", "()Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "getIgnoredClassesForImplyingJsonCreator", "()Ljava/util/Set;", "getModule", "()Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "findImplicitPropertyName", "", "member", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "findKotlinParameterName", "param", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "findRenameByField", "Lcom/fasterxml/jackson/databind/PropertyName;", "config", "Lcom/fasterxml/jackson/databind/cfg/MapperConfig;", "field", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;", "implName", "hasCreatorAnnotation", "", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "jackson-module-kotlin"}, m19803k = 1, m19804mv = {1, 4, 0})
public final class KotlinNamesAnnotationIntrospector extends NopAnnotationIntrospector {
    private final ReflectionCache cache;
    private final Set<KClass<?>> ignoredClassesForImplyingJsonCreator;
    private final KotlinModule module;

    /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1 */
    /* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
    @Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "it", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;", "invoke"}, m19803k = 3, m19804mv = {1, 4, 0})
    public static final class C46051 extends Lambda implements Function1<AnnotatedConstructor, Boolean> {
        final /* synthetic */ Annotated $member;

        /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LI6/f;", "", "invoke", "(LI6/f;)Z", "isPossibleSingleString"}, m19803k = 3, m19804mv = {1, 4, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<KFunction<?>, Boolean> {
            final /* synthetic */ Set $propertyNames;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Set set) {
                super(1);
                this.$propertyNames = set;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(KFunction<?> kFunction) {
                return Boolean.valueOf(invoke2(kFunction));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(KFunction<?> isPossibleSingleString) {
                Intrinsics.m19859f(isPossibleSingleString, "$this$isPossibleSingleString");
                if (isPossibleSingleString.getParameters().size() != 1 || _Collections.m21905b0(this.$propertyNames, isPossibleSingleString.getParameters().get(0).getName()) || !Intrinsics.m19854a(ReflectJvmMapping.m3384h(isPossibleSingleString.getParameters().get(0).getType()), String.class)) {
                    return false;
                }
                List<Annotation> annotations = isPossibleSingleString.getParameters().get(0).getAnnotations();
                if (!(annotations instanceof Collection) || !annotations.isEmpty()) {
                    Iterator<T> it = annotations.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m19854a(JvmClassMapping.m219b(JvmClassMapping.m218a((Annotation) it.next())), JsonProperty.class)) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: KotlinNamesAnnotationIntrospector.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "LI6/f;", "invoke", "(Ljava/util/Collection;)Ljava/util/Collection;", "filterOutSingleStringCallables"}, m19803k = 3, m19804mv = {1, 4, 0})
        public static final class AnonymousClass2 extends Lambda implements Function1<Collection<? extends KFunction<?>>, Collection<? extends KFunction<?>>> {
            final /* synthetic */ AnonymousClass1 $isPossibleSingleString$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AnonymousClass1 anonymousClass1) {
                super(1);
                this.$isPossibleSingleString$1 = anonymousClass1;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public final Collection<KFunction<?>> invoke(Collection<? extends KFunction<?>> filterOutSingleStringCallables) {
                Intrinsics.m19859f(filterOutSingleStringCallables, "$this$filterOutSingleStringCallables");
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
        public C46051(Annotated annotated) {
            super(1);
            this.$member = annotated;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(AnnotatedConstructor annotatedConstructor) {
            return Boolean.valueOf(invoke2(annotatedConstructor));
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2(AnnotatedConstructor it) {
            boolean z9;
            boolean z10;
            int i9;
            Collection<KFunction<?>> collectionM2952b;
            Collection<KFunction<?>> collectionInvoke;
            Intrinsics.m19859f(it, "it");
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
            boolean z11 = Intrinsics.m19854a(KClasses.m2956f(kClassKotlinFromJava), kFunctionKotlinFromJava) || (KClasses.m2956f(kClassKotlinFromJava) == null && kClassKotlinFromJava.mo3861g().size() == 1);
            Collection collectionM2955e = KClasses.m2955e(kClassKotlinFromJava);
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionM2955e, 10));
            Iterator it2 = collectionM2955e.iterator();
            while (it2.hasNext()) {
                arrayList.add(((KProperty6) it2.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(_Collections.m21910d1(arrayList));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(anonymousClass1);
            Collection<KFunction<?>> collectionInvoke2 = anonymousClass2.invoke((Collection<? extends KFunction<?>>) kClassKotlinFromJava.mo3861g());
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
                            if (Intrinsics.m19854a(JvmClassMapping.m219b(JvmClassMapping.m218a((Annotation) it4.next())), JsonCreator.class)) {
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
            Intrinsics.m19858e(type, "member.type");
            Class<?> rawClass = type.getRawClass();
            Intrinsics.m19858e(rawClass, "member.type.rawClass");
            KClass<?> kClassM2951a = KClasses.m2951a(JvmClassMapping.m222e(rawClass));
            if (kClassM2951a != null && (collectionM2952b = KClasses.m2952b(kClassM2951a)) != null && (collectionInvoke = anonymousClass2.invoke((Collection<? extends KFunction<?>>) collectionM2952b)) != null && !collectionInvoke.isEmpty()) {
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
                            if (Intrinsics.m19854a(JvmClassMapping.m219b(JvmClassMapping.m218a((Annotation) it6.next())), JvmPlatformAnnotations.class)) {
                                List<Annotation> annotations3 = kFunction.getAnnotations();
                                if (!(annotations3 instanceof Collection) || !annotations3.isEmpty()) {
                                    Iterator<T> it7 = annotations3.iterator();
                                    while (it7.hasNext()) {
                                        if (Intrinsics.m19854a(JvmClassMapping.m219b(JvmClassMapping.m218a((Annotation) it7.next())), JsonCreator.class)) {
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
                i9 = 0;
            } else {
                Iterator<T> it8 = parameters.iterator();
                i9 = 0;
                while (it8.hasNext()) {
                    if (((KParameter) it8.next()).getName() != null && (i9 = i9 + 1) < 0) {
                        Collections5.m22334v();
                    }
                }
            }
            return (!z11 || z9 || z10 || !(size == i9) || anonymousClass1.invoke2(kFunctionKotlinFromJava) || KotlinNamesAnnotationIntrospector.this.getIgnoredClassesForImplyingJsonCreator().contains(kClassKotlinFromJava)) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KotlinNamesAnnotationIntrospector(KotlinModule module, ReflectionCache cache, Set<? extends KClass<?>> ignoredClassesForImplyingJsonCreator) {
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(cache, "cache");
        Intrinsics.m19859f(ignoredClassesForImplyingJsonCreator, "ignoredClassesForImplyingJsonCreator");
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
        KFunction kFunctionM3386j;
        List<KParameter> parameters4;
        KParameter kParameter3;
        List<KParameter> parameters5;
        Class<?> declaringClass = param.getDeclaringClass();
        Intrinsics.m19858e(declaringClass, "param.declaringClass");
        if (!KotlinModule2.isKotlinClass(declaringClass)) {
            return null;
        }
        AnnotatedWithParams owner = param.getOwner();
        Intrinsics.m19858e(owner, "param.owner");
        Member member = owner.getMember();
        int size = 0;
        if (member instanceof Constructor) {
            Constructor constructor = (Constructor) member;
            int length = constructor.getParameterTypes().length;
            try {
                KFunction kFunctionM3386j2 = ReflectJvmMapping.m3386j(constructor);
                if (kFunctionM3386j2 != null && (parameters5 = kFunctionM3386j2.getParameters()) != null) {
                    size = parameters5.size();
                }
            } catch (KotlinReflectionInternalError | UnsupportedOperationException unused) {
            }
            if (size <= 0 || size != length || (kFunctionM3386j = ReflectJvmMapping.m3386j(constructor)) == null || (parameters4 = kFunctionM3386j.getParameters()) == null || (kParameter3 = parameters4.get(param.getIndex())) == null) {
                return null;
            }
            return kParameter3.getName();
        }
        if (!(member instanceof Method)) {
            return null;
        }
        try {
            KFunction<?> kFunctionM3387k = ReflectJvmMapping.m3387k((Method) member);
            int index = ((kFunctionM3387k == null || (parameters3 = kFunctionM3387k.getParameters()) == null || (kParameter2 = (KParameter) _Collections.m21925o0(parameters3)) == null) ? null : kParameter2.getKind()) != KParameter.a.VALUE ? param.getIndex() + 1 : param.getIndex();
            if (kFunctionM3387k != null && (parameters2 = kFunctionM3387k.getParameters()) != null) {
                size = parameters2.size();
            }
            if (size <= index || kFunctionM3387k == null || (parameters = kFunctionM3387k.getParameters()) == null || (kParameter = parameters.get(index)) == null) {
                return null;
            }
            return kParameter.getName();
        } catch (KotlinReflectionInternalError unused2) {
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findImplicitPropertyName(AnnotatedMember member) {
        Intrinsics.m19859f(member, "member");
        if (member instanceof AnnotatedParameter) {
            return findKotlinParameterName((AnnotatedParameter) member);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public PropertyName findRenameByField(MapperConfig<?> config, AnnotatedField field, PropertyName implName) {
        String strStdManglePropertyName;
        Intrinsics.m19859f(config, "config");
        Intrinsics.m19859f(field, "field");
        Intrinsics.m19859f(implName, "implName");
        String origSimple = implName.getSimpleName();
        Class<?> declaringClass = field.getDeclaringClass();
        Intrinsics.m19858e(declaringClass, "field.declaringClass");
        if (KotlinModule2.isKotlinClass(declaringClass)) {
            Intrinsics.m19858e(origSimple, "origSimple");
            if (StringsJVM.m7134K(origSimple, "is", false, 2, null) && (strStdManglePropertyName = BeanUtil.stdManglePropertyName(origSimple, 2)) != null && !strStdManglePropertyName.equals(origSimple)) {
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
        Intrinsics.m19859f(member, "member");
        if (!(member instanceof AnnotatedConstructor)) {
            return false;
        }
        AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) member;
        Class<?> declaringClass = annotatedConstructor.getDeclaringClass();
        Intrinsics.m19858e(declaringClass, "member.declaringClass");
        if (declaringClass.isEnum() || annotatedConstructor.getParameterCount() <= 0) {
            return false;
        }
        Class<?> declaringClass2 = annotatedConstructor.getDeclaringClass();
        Intrinsics.m19858e(declaringClass2, "member.declaringClass");
        if (KotlinModule2.isKotlinClass(declaringClass2)) {
            return this.cache.checkConstructorIsCreatorAnnotated(annotatedConstructor, new C46051(member));
        }
        return false;
    }
}
