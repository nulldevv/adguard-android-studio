package p038D7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008A7.KCallable;
import p008A7.KType;
import p008A7.KVisibility;
import p009A8.KotlinType2;
import p048E7.AnnotationConstructorCaller2;
import p068G7.PrimitiveType;
import p088I7.JavaToKotlinClassMap;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.ModuleDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations2;
import p108K7.Annotations3;
import p139N8.StringsJVM;
import p148O7.ReflectAnnotationSource;
import p148O7.ReflectJavaClassFinder2;
import p148O7.ReflectKotlinClass2;
import p148O7.RuntimeModuleData;
import p148O7.RuntimeSourceElementFactory;
import p158P7.ReflectJavaAnnotation;
import p158P7.ReflectJavaClass2;
import p158P7.ReflectJavaElement;
import p158P7.reflectClassUtil;
import p284b8.KotlinJvmBinaryClass;
import p284b8.KotlinJvmBinarySourceElement;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7975s;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._ArraysJvm;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p390k8.MessageLite2;
import p412m8.inlineClassesUtils;
import p434o8.AbstractC9874g;
import p434o8.AbstractC9878k;
import p434o8.C9868a;
import p434o8.C9869b;
import p434o8.C9877j;
import p434o8.C9884q;
import p434o8.C9886s;
import p456q8.DescriptorUtils2;
import p477s7.JvmClassMapping;
import p522w8.MemberDeserializer;
import p522w8.context5;
import p522w8.context6;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.PropertyReference;
import p568kotlin.jvm.internal.RepeatableContainer;

/* JADX INFO: renamed from: D7.N, reason: use source file name and case insensitive filesystem */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u0004\u0018\u00010\"*\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u0004\u0018\u00010\"*\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010.*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a=\u00109\u001a\u0004\u0018\u000108*\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\f2\u001a\u00107\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000106\"\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b9\u0010:\u001a!\u0010<\u001a\u0004\u0018\u00010;*\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\fH\u0000¢\u0006\u0004\b<\u0010=\u001ai\u0010M\u001a\u00028\u0001\"\b\b\u0000\u0010?*\u00020>\"\b\b\u0001\u0010A*\u00020@2\n\u0010B\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010C\u001a\u00028\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010JH\u0000¢\u0006\u0004\bM\u0010N\u001a'\u0010R\u001a\u00028\u0000\"\u0004\b\u0000\u0010O2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000PH\u0080\bø\u0001\u0000¢\u0006\u0004\bR\u0010S\"\u001a\u0010X\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010U\u001a\u0004\bV\u0010W\"\u0018\u0010]\u001a\u00020Z*\u00020Y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u0018\u0010_\u001a\u00020Z*\u00020Y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\\\"\u001a\u0010c\u001a\u0004\u0018\u00010`*\u00020@8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006d"}, m34209d2 = {"LJ7/e;", "Ljava/lang/Class;", "s", "(LJ7/e;)Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "classLoader", "Li8/b;", "kotlinClassId", "", "arrayDimensions", "o", "(Ljava/lang/ClassLoader;Li8/b;I)Ljava/lang/Class;", "", "packageName", "className", "p", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;", "f", "(Ljava/lang/Class;)Ljava/lang/Class;", "LJ7/u;", "LA7/r;", "t", "(LJ7/u;)LA7/r;", "LK7/a;", "", "", "e", "(LK7/a;)Ljava/util/List;", "v", "(Ljava/util/List;)Ljava/util/List;", "LK7/c;", "r", "(LK7/c;)Ljava/lang/annotation/Annotation;", "Lo8/g;", "", "u", "(Lo8/g;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lo8/b;", "a", "(Lo8/b;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "LD7/o;", "c", "(Ljava/lang/Object;)LD7/o;", "LD7/A;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)LD7/A;", "LD7/j;", "b", "(Ljava/lang/Object;)LD7/j;", "Ljava/lang/reflect/Type;", "type", "g", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", Action.NAME_ATTRIBUTE, "", "parameterTypes", "Ljava/lang/reflect/Method;", "j", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Field;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;", "Lk8/q;", "M", "LJ7/a;", "D", "moduleAnchor", "proto", "Lf8/c;", "nameResolver", "Lf8/g;", "typeTable", "Lf8/a;", "metadataVersion", "Lkotlin/Function2;", "Lw8/x;", "createDescriptor", "deserializeToDescriptor", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "R", "Lkotlin/Function0;", "block", "reflectionCall", "(Lt7/a;)Ljava/lang/Object;", "Li8/c;", "Li8/c;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "JVM_STATIC", "LA7/n;", "", "n", "(LA7/n;)Z", "isInlineClassType", "m", "needsMultiFieldValueClassFlattening", "LJ7/Y;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "instanceReceiverParameter", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C11746N {

    /* JADX INFO: renamed from: a */
    public static final FqName f1189a = new FqName("kotlin.jvm.JvmStatic");

    /* JADX INFO: renamed from: D7.N$a */
    /* JADX INFO: compiled from: util.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1190a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f1190a = iArr;
        }
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r7v12, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r7v14, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v16, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v17, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v18, types: [long[]] */
    /* JADX WARN: Type inference failed for: r7v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object[]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1919a(p434o8.C9869b r6, java.lang.ClassLoader r7) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038D7.C11746N.m1919a(o8.b, java.lang.ClassLoader):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static final KCallableImpl<?> m1920b(Object obj) {
        KCallableImpl<?> kCallableImpl = obj instanceof KCallableImpl ? (KCallableImpl) obj : null;
        if (kCallableImpl != null) {
            return kCallableImpl;
        }
        KFunctionImpl kFunctionImplM1921c = m1921c(obj);
        return kFunctionImplM1921c != null ? kFunctionImplM1921c : m1922d(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final KFunctionImpl m1921c(Object obj) {
        KFunctionImpl kFunctionImpl = obj instanceof KFunctionImpl ? (KFunctionImpl) obj : null;
        if (kFunctionImpl != null) {
            return kFunctionImpl;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        KCallable kCallableCompute = functionReference != null ? functionReference.compute() : null;
        if (kCallableCompute instanceof KFunctionImpl) {
            return (KFunctionImpl) kCallableCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final KPropertyImpl<?> m1922d(Object obj) {
        KPropertyImpl<?> kPropertyImpl = obj instanceof KPropertyImpl ? (KPropertyImpl) obj : null;
        if (kPropertyImpl != null) {
            return kPropertyImpl;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        KCallable kCallableCompute = propertyReference != null ? propertyReference.compute() : null;
        if (kCallableCompute instanceof KPropertyImpl) {
            return (KPropertyImpl) kCallableCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List<Annotation> m1923e(Annotations2 annotations2) {
        Annotation annotationM1936r;
        Intrinsics3.m34267g(annotations2, "<this>");
        Annotations3 annotations = annotations2.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations) {
            SourceElement source = annotationDescriptor.getSource();
            if (source instanceof ReflectAnnotationSource) {
                annotationM1936r = ((ReflectAnnotationSource) source).m9291d();
            } else if (source instanceof RuntimeSourceElementFactory.a) {
                ReflectJavaElement reflectJavaElementMo9325b = ((RuntimeSourceElementFactory.a) source).mo9325b();
                ReflectJavaAnnotation reflectJavaAnnotation = reflectJavaElementMo9325b instanceof ReflectJavaAnnotation ? (ReflectJavaAnnotation) reflectJavaElementMo9325b : null;
                annotationM1936r = reflectJavaAnnotation != null ? reflectJavaAnnotation.m9739Q() : null;
            } else {
                annotationM1936r = m1936r(annotationDescriptor);
            }
            if (annotationM1936r != null) {
                arrayList.add(annotationM1936r);
            }
        }
        return m1940v(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static final Class<?> m1924f(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        return Array.newInstance(cls, 0).getClass();
    }

    /* JADX INFO: renamed from: g */
    public static final Object m1925g(Type type) {
        Intrinsics3.m34267g(type, "type");
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (Intrinsics3.m34262b(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics3.m34262b(type, Character.TYPE)) {
            return (char) 0;
        }
        if (Intrinsics3.m34262b(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics3.m34262b(type, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics3.m34262b(type, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics3.m34262b(type, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics3.m34262b(type, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics3.m34262b(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics3.m34262b(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    /* JADX INFO: renamed from: h */
    public static final <M extends MessageLite2, D extends CallableDescriptor> D m1926h(Class<?> moduleAnchor, M proto, NameResolver nameResolver, TypeTable typeTable, BinaryVersion metadataVersion, Function2<? super MemberDeserializer, ? super M, ? extends D> createDescriptor) {
        List<C7975s> listM27070n0;
        Intrinsics3.m34267g(moduleAnchor, "moduleAnchor");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        Intrinsics3.m34267g(createDescriptor, "createDescriptor");
        RuntimeModuleData runtimeModuleDataM1880a = moduleByClassLoader.m1880a(moduleAnchor);
        if (proto instanceof C7965i) {
            listM27070n0 = ((C7965i) proto).m26906m0();
        } else {
            if (!(proto instanceof C7970n)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listM27070n0 = ((C7970n) proto).m27070n0();
        }
        List<C7975s> list = listM27070n0;
        context5 context5VarM9320a = runtimeModuleDataM1880a.m9320a();
        ModuleDescriptor moduleDescriptorM9321b = runtimeModuleDataM1880a.m9321b();
        VersionRequirement versionRequirementM28710b = VersionRequirement.f31995b.m28710b();
        Intrinsics3.m34264d(list);
        return createDescriptor.mo40893invoke(new MemberDeserializer(new context6(context5VarM9320a, nameResolver, moduleDescriptorM9321b, typeTable, versionRequirementM28710b, metadataVersion, null, null, list)), proto);
    }

    /* JADX INFO: renamed from: i */
    public static final Field m1927i(Class<?> cls, String name) {
        Intrinsics3.m34267g(cls, "<this>");
        Intrinsics3.m34267g(name, "name");
        try {
            return cls.getDeclaredField(name);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Method m1928j(Class<?> cls, String name, Class<?>... parameterTypes) {
        Intrinsics3.m34267g(cls, "<this>");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        try {
            return cls.getDeclaredMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final ReceiverParameterDescriptor m1929k(CallableDescriptor callableDescriptor) {
        Intrinsics3.m34267g(callableDescriptor, "<this>");
        if (callableDescriptor.mo1439Z() == null) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo1427b = callableDescriptor.mo1427b();
        Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((ClassDescriptor) declarationDescriptorMo1427b).mo6914F0();
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m1930l() {
        return f1189a;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m1931m(KType kType) {
        KotlinType2 type;
        Intrinsics3.m34267g(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (type = kTypeImpl.getType()) == null || !inlineClassesUtils.m35213i(type)) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m1932n(KType kType) {
        KotlinType2 type;
        Intrinsics3.m34267g(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (type = kTypeImpl.getType()) == null || !inlineClassesUtils.m35207c(type)) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public static final Class<?> m1933o(ClassLoader classLoader, ClassId classId, int i10) {
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
        FqNameUnsafe fqNameUnsafeM29873j = classId.m29854b().m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
        ClassId classIdM6390n = javaToKotlinClassMap.m6390n(fqNameUnsafeM29873j);
        if (classIdM6390n != null) {
            classId = classIdM6390n;
        }
        String strM29865b = classId.m29858h().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        String strM29865b2 = classId.m29859i().m29865b();
        Intrinsics3.m34266f(strM29865b2, "asString(...)");
        return m1934p(classLoader, strM29865b, strM29865b2, i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: p */
    public static final Class<?> m1934p(ClassLoader classLoader, String str, String str2, int i10) {
        if (Intrinsics3.m34262b(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb.append("[");
            }
            sb.append("L");
        }
        if (str.length() > 0) {
            sb.append(str + CoreConstants.DOT);
        }
        sb.append(StringsJVM.m8981D(str2, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null));
        if (i10 > 0) {
            sb.append(";");
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return ReflectJavaClassFinder2.m9304a(classLoader, string);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Class m1935q(ClassLoader classLoader, ClassId classId, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m1933o(classLoader, classId, i10);
    }

    /* JADX INFO: renamed from: r */
    public static final Annotation m1936r(AnnotationDescriptor annotationDescriptor) {
        ClassDescriptor classDescriptorM37636i = DescriptorUtils2.m37636i(annotationDescriptor);
        Class<?> clsM1937s = classDescriptorM37636i != null ? m1937s(classDescriptorM37636i) : null;
        if (!(clsM1937s instanceof Class)) {
            clsM1937s = null;
        }
        if (clsM1937s == null) {
            return null;
        }
        Set<Map.Entry<Name2, AbstractC9874g<?>>> setEntrySet = annotationDescriptor.mo7208a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Name2 name2 = (Name2) entry.getKey();
            AbstractC9874g abstractC9874g = (AbstractC9874g) entry.getValue();
            ClassLoader classLoader = clsM1937s.getClassLoader();
            Intrinsics3.m34266f(classLoader, "getClassLoader(...)");
            Object objM1939u = m1939u(abstractC9874g, classLoader);
            Tuples tuplesM27680a = objM1939u != null ? Tuples3.m27680a(name2.m29900d(), objM1939u) : null;
            if (tuplesM27680a != null) {
                arrayList.add(tuplesM27680a);
            }
        }
        return (Annotation) AnnotationConstructorCaller2.m3005e(clsM1937s, Maps2.m28289s(arrayList), null, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public static final Class<?> m1937s(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        SourceElement source = classDescriptor.getSource();
        Intrinsics3.m34266f(source, "getSource(...)");
        if (source instanceof KotlinJvmBinarySourceElement) {
            KotlinJvmBinaryClass kotlinJvmBinaryClassM15860d = ((KotlinJvmBinarySourceElement) source).m15860d();
            Intrinsics3.m34265e(kotlinJvmBinaryClassM15860d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((ReflectKotlinClass2) kotlinJvmBinaryClassM15860d).m9308d();
        }
        if (source instanceof RuntimeSourceElementFactory.a) {
            ReflectJavaElement reflectJavaElementMo9325b = ((RuntimeSourceElementFactory.a) source).mo9325b();
            Intrinsics3.m34265e(reflectJavaElementMo9325b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((ReflectJavaClass2) reflectJavaElementMo9325b).mo9702y();
        }
        ClassId classIdM37638k = DescriptorUtils2.m37638k(classDescriptor);
        if (classIdM37638k == null) {
            return null;
        }
        return m1933o(reflectClassUtil.m9734e(classDescriptor.getClass()), classIdM37638k, 0);
    }

    /* JADX INFO: renamed from: t */
    public static final KVisibility m1938t(DescriptorVisibility2 descriptorVisibility2) {
        Intrinsics3.m34267g(descriptorVisibility2, "<this>");
        if (Intrinsics3.m34262b(descriptorVisibility2, DescriptorVisibilities.f5889e)) {
            return KVisibility.PUBLIC;
        }
        if (Intrinsics3.m34262b(descriptorVisibility2, DescriptorVisibilities.f5887c)) {
            return KVisibility.PROTECTED;
        }
        if (Intrinsics3.m34262b(descriptorVisibility2, DescriptorVisibilities.f5888d)) {
            return KVisibility.INTERNAL;
        }
        if (Intrinsics3.m34262b(descriptorVisibility2, DescriptorVisibilities.f5885a) || Intrinsics3.m34262b(descriptorVisibility2, DescriptorVisibilities.f5886b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final Object m1939u(AbstractC9874g<?> abstractC9874g, ClassLoader classLoader) {
        if (abstractC9874g instanceof C9868a) {
            return m1936r(((C9868a) abstractC9874g).mo36799b());
        }
        if (abstractC9874g instanceof C9869b) {
            return m1919a((C9869b) abstractC9874g, classLoader);
        }
        if (abstractC9874g instanceof C9877j) {
            Tuples<? extends ClassId, ? extends Name2> tuplesMo36799b = ((C9877j) abstractC9874g).mo36799b();
            ClassId classIdM27664a = tuplesMo36799b.m27664a();
            Name2 name2M27665b = tuplesMo36799b.m27665b();
            Class clsM1935q = m1935q(classLoader, classIdM27664a, 0, 4, null);
            if (clsM1935q != null) {
                return Util.m1918a(clsM1935q, name2M27665b.m29900d());
            }
        } else if (abstractC9874g instanceof C9884q) {
            C9884q.b bVarMo36799b = ((C9884q) abstractC9874g).mo36799b();
            if (bVarMo36799b instanceof C9884q.b.C11671b) {
                C9884q.b.C11671b c11671b = (C9884q.b.C11671b) bVarMo36799b;
                return m1933o(classLoader, c11671b.m36831b(), c11671b.m36830a());
            }
            if (!(bVarMo36799b instanceof C9884q.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            ClassifierDescriptor classifierDescriptorMo290r = ((C9884q.b.a) bVarMo36799b).m36829a().mo253J0().mo290r();
            ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
            if (classDescriptor != null) {
                return m1937s(classDescriptor);
            }
        } else if (!(abstractC9874g instanceof AbstractC9878k) && !(abstractC9874g instanceof C9886s)) {
            return abstractC9874g.mo36799b();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public static final List<Annotation> m1940v(List<? extends Annotation> list) throws IllegalAccessException, InvocationTargetException {
        List listM28616e;
        if ((list instanceof Collection) && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics3.m34262b(JvmClassMapping.m37983b(JvmClassMapping.m37982a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : list) {
                    Class clsM37983b = JvmClassMapping.m37983b(JvmClassMapping.m37982a(annotation));
                    if (!Intrinsics3.m34262b(clsM37983b.getSimpleName(), "Container") || clsM37983b.getAnnotation(RepeatableContainer.class) == null) {
                        listM28616e = CollectionsJVM.m28616e(annotation);
                    } else {
                        Object objInvoke = clsM37983b.getDeclaredMethod("value", null).invoke(annotation, null);
                        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listM28616e = _ArraysJvm.m28430f((Annotation[]) objInvoke);
                    }
                    MutableCollections.m28640C(arrayList, listM28616e);
                }
                return arrayList;
            }
        }
        return list;
    }
}
