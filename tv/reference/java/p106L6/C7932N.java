package p106L6;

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
import p007A6.JvmClassMapping;
import p044E7.MemberDeserializer;
import p044E7.context;
import p044E7.context2;
import p079I6.KCallable;
import p079I6.KType;
import p079I6.KVisibility;
import p080I7.KotlinType2;
import p115M6.AnnotationConstructorCaller2;
import p133O6.PrimitiveType;
import p151Q6.JavaToKotlinClassMap;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.ModuleDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations2;
import p169S6.Annotations3;
import p197V7.StringsJVM;
import p205W6.ReflectAnnotationSource;
import p205W6.ReflectJavaClassFinder2;
import p205W6.ReflectKotlinClass2;
import p205W6.RuntimeModuleData;
import p205W6.RuntimeSourceElementFactory;
import p214X6.ReflectJavaAnnotation;
import p214X6.ReflectJavaClass2;
import p214X6.ReflectJavaElement;
import p214X6.reflectClassUtil;
import p347j7.KotlinJvmBinaryClass;
import p347j7.KotlinJvmBinarySourceElement;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6545s;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.CollectionsJVM;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6._ArraysJvm;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p437s7.MessageLite2;
import p457u7.inlineClassesUtils;
import p477w7.AbstractC7384g;
import p477w7.AbstractC7388k;
import p477w7.C7378a;
import p477w7.C7379b;
import p477w7.C7387j;
import p477w7.C7394q;
import p477w7.C7396s;
import p497y7.DescriptorUtils2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PropertyReference;
import p522kotlin.jvm.internal.RepeatableContainer;

/* JADX INFO: renamed from: L6.N, reason: use source file name and case insensitive filesystem */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u0004\u0018\u00010\"*\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u0004\u0018\u00010\"*\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010.*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a=\u00109\u001a\u0004\u0018\u000108*\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\f2\u001a\u00107\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000106\"\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b9\u0010:\u001a!\u0010<\u001a\u0004\u0018\u00010;*\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\fH\u0000¢\u0006\u0004\b<\u0010=\u001ai\u0010M\u001a\u00028\u0001\"\b\b\u0000\u0010?*\u00020>\"\b\b\u0001\u0010A*\u00020@2\n\u0010B\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010C\u001a\u00028\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010JH\u0000¢\u0006\u0004\bM\u0010N\u001a'\u0010R\u001a\u00028\u0000\"\u0004\b\u0000\u0010O2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000PH\u0080\bø\u0001\u0000¢\u0006\u0004\bR\u0010S\"\u001a\u0010X\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010U\u001a\u0004\bV\u0010W\"\u0018\u0010]\u001a\u00020Z*\u00020Y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u0018\u0010_\u001a\u00020Z*\u00020Y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\\\"\u001a\u0010c\u001a\u0004\u0018\u00010`*\u00020@8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006d"}, m19802d2 = {"LR6/e;", "Ljava/lang/Class;", "s", "(LR6/e;)Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "classLoader", "Lq7/b;", "kotlinClassId", "", "arrayDimensions", "p", "(Ljava/lang/ClassLoader;Lq7/b;I)Ljava/lang/Class;", "", "packageName", "className", "o", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;", "f", "(Ljava/lang/Class;)Ljava/lang/Class;", "LR6/u;", "LI6/r;", "t", "(LR6/u;)LI6/r;", "LS6/a;", "", "", "e", "(LS6/a;)Ljava/util/List;", "v", "(Ljava/util/List;)Ljava/util/List;", "LS6/c;", "r", "(LS6/c;)Ljava/lang/annotation/Annotation;", "Lw7/g;", "", "u", "(Lw7/g;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lw7/b;", "a", "(Lw7/b;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "LL6/o;", "c", "(Ljava/lang/Object;)LL6/o;", "LL6/A;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)LL6/A;", "LL6/j;", "b", "(Ljava/lang/Object;)LL6/j;", "Ljava/lang/reflect/Type;", "type", "g", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", Action.NAME_ATTRIBUTE, "", "parameterTypes", "Ljava/lang/reflect/Method;", "j", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Field;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;", "Ls7/q;", "M", "LR6/a;", "D", "moduleAnchor", "proto", "Ln7/c;", "nameResolver", "Ln7/g;", "typeTable", "Ln7/a;", "metadataVersion", "Lkotlin/Function2;", "LE7/x;", "createDescriptor", "deserializeToDescriptor", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "R", "Lkotlin/Function0;", "block", "reflectionCall", "(LB6/a;)Ljava/lang/Object;", "Lq7/c;", "Lq7/c;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "JVM_STATIC", "LI6/n;", "", "n", "(LI6/n;)Z", "isInlineClassType", "m", "needsMultiFieldValueClassFlattening", "LR6/Y;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "instanceReceiverParameter", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C7932N {

    /* JADX INFO: renamed from: a */
    public static final FqName f3077a = new FqName("kotlin.jvm.JvmStatic");

    /* JADX INFO: renamed from: L6.N$a */
    /* JADX INFO: compiled from: util.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3078a;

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
            f3078a = iArr;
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
    public static final java.lang.Object m3763a(p477w7.C7379b r6, java.lang.ClassLoader r7) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p106L6.C7932N.m3763a(w7.b, java.lang.ClassLoader):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static final KCallableImpl<?> m3764b(Object obj) {
        KCallableImpl<?> kCallableImpl = obj instanceof KCallableImpl ? (KCallableImpl) obj : null;
        if (kCallableImpl != null) {
            return kCallableImpl;
        }
        KFunctionImpl kFunctionImplM3765c = m3765c(obj);
        return kFunctionImplM3765c != null ? kFunctionImplM3765c : m3766d(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final KFunctionImpl m3765c(Object obj) {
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
    public static final KPropertyImpl<?> m3766d(Object obj) {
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
    public static final List<Annotation> m3767e(Annotations2 annotations2) {
        Annotation annotationM3780r;
        Intrinsics.m19859f(annotations2, "<this>");
        Annotations3 annotations = annotations2.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations) {
            SourceElement source = annotationDescriptor.getSource();
            if (source instanceof ReflectAnnotationSource) {
                annotationM3780r = ((ReflectAnnotationSource) source).m7360d();
            } else if (source instanceof RuntimeSourceElementFactory.a) {
                ReflectJavaElement reflectJavaElementMo7391b = ((RuntimeSourceElementFactory.a) source).mo7391b();
                ReflectJavaAnnotation reflectJavaAnnotation = reflectJavaElementMo7391b instanceof ReflectJavaAnnotation ? (ReflectJavaAnnotation) reflectJavaElementMo7391b : null;
                annotationM3780r = reflectJavaAnnotation != null ? reflectJavaAnnotation.m7728Q() : null;
            } else {
                annotationM3780r = m3780r(annotationDescriptor);
            }
            if (annotationM3780r != null) {
                arrayList.add(annotationM3780r);
            }
        }
        return m3784v(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static final Class<?> m3768f(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        return Array.newInstance(cls, 0).getClass();
    }

    /* JADX INFO: renamed from: g */
    public static final Object m3769g(Type type) {
        Intrinsics.m19859f(type, "type");
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (Intrinsics.m19854a(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.m19854a(type, Character.TYPE)) {
            return (char) 0;
        }
        if (Intrinsics.m19854a(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics.m19854a(type, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.m19854a(type, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.m19854a(type, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.m19854a(type, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.m19854a(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.m19854a(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    /* JADX INFO: renamed from: h */
    public static final <M extends MessageLite2, D extends CallableDescriptor> D m3770h(Class<?> moduleAnchor, M proto, NameResolver nameResolver, TypeTable typeTable, BinaryVersion metadataVersion, Function2<? super MemberDeserializer, ? super M, ? extends D> createDescriptor) {
        List<C6545s> listM20683n0;
        Intrinsics.m19859f(moduleAnchor, "moduleAnchor");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        Intrinsics.m19859f(createDescriptor, "createDescriptor");
        RuntimeModuleData runtimeModuleDataM3724a = moduleByClassLoader.m3724a(moduleAnchor);
        if (proto instanceof C6535i) {
            listM20683n0 = ((C6535i) proto).m20519m0();
        } else {
            if (!(proto instanceof C6540n)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listM20683n0 = ((C6540n) proto).m20683n0();
        }
        List<C6545s> list = listM20683n0;
        context contextVarM7386a = runtimeModuleDataM3724a.m7386a();
        ModuleDescriptor moduleDescriptorM7387b = runtimeModuleDataM3724a.m7387b();
        VersionRequirement versionRequirementM22411b = VersionRequirement.f18885b.m22411b();
        Intrinsics.m19856c(list);
        return createDescriptor.mo26418invoke(new MemberDeserializer(new context2(contextVarM7386a, nameResolver, moduleDescriptorM7387b, typeTable, versionRequirementM22411b, metadataVersion, null, null, list)), proto);
    }

    /* JADX INFO: renamed from: i */
    public static final Field m3771i(Class<?> cls, String name) {
        Intrinsics.m19859f(cls, "<this>");
        Intrinsics.m19859f(name, "name");
        try {
            return cls.getDeclaredField(name);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Method m3772j(Class<?> cls, String name, Class<?>... parameterTypes) {
        Intrinsics.m19859f(cls, "<this>");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        try {
            return cls.getDeclaredMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final ReceiverParameterDescriptor m3773k(CallableDescriptor callableDescriptor) {
        Intrinsics.m19859f(callableDescriptor, "<this>");
        if (callableDescriptor.mo3433b0() == null) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo1806b = callableDescriptor.mo1806b();
        Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((ClassDescriptor) declarationDescriptorMo1806b).mo5798F0();
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m3774l() {
        return f3077a;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m3775m(KType kType) {
        KotlinType2 type;
        Intrinsics.m19859f(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (type = kTypeImpl.getType()) == null || !inlineClassesUtils.m25340i(type)) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m3776n(KType kType) {
        KotlinType2 type;
        Intrinsics.m19859f(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (type = kTypeImpl.getType()) == null || !inlineClassesUtils.m25334c(type)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: o */
    public static final Class<?> m3777o(ClassLoader classLoader, String str, String str2, int i9) {
        if (Intrinsics.m19854a(str, "kotlin")) {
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
        if (i9 > 0) {
            for (int i10 = 0; i10 < i9; i10++) {
                sb.append("[");
            }
            sb.append("L");
        }
        if (str.length() > 0) {
            sb.append(str + CoreConstants.DOT);
        }
        sb.append(StringsJVM.m7127D(str2, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null));
        if (i9 > 0) {
            sb.append(";");
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return ReflectJavaClassFinder2.m7373a(classLoader, string);
    }

    /* JADX INFO: renamed from: p */
    public static final Class<?> m3778p(ClassLoader classLoader, ClassId classId, int i9) {
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
        FqNameUnsafe fqNameUnsafeM23570j = classId.m23551b().m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
        ClassId classIdM5541n = javaToKotlinClassMap.m5541n(fqNameUnsafeM23570j);
        if (classIdM5541n != null) {
            classId = classIdM5541n;
        }
        String strM23562b = classId.m23555h().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        String strM23562b2 = classId.m23556i().m23562b();
        Intrinsics.m19858e(strM23562b2, "asString(...)");
        return m3777o(classLoader, strM23562b, strM23562b2, i9);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Class m3779q(ClassLoader classLoader, ClassId classId, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m3778p(classLoader, classId, i9);
    }

    /* JADX INFO: renamed from: r */
    public static final Annotation m3780r(AnnotationDescriptor annotationDescriptor) {
        ClassDescriptor classDescriptorM26261i = DescriptorUtils2.m26261i(annotationDescriptor);
        Class<?> clsM3781s = classDescriptorM26261i != null ? m3781s(classDescriptorM26261i) : null;
        if (!(clsM3781s instanceof Class)) {
            clsM3781s = null;
        }
        if (clsM3781s == null) {
            return null;
        }
        Set<Map.Entry<Name2, AbstractC7384g<?>>> setEntrySet = annotationDescriptor.mo6136a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Name2 name2 = (Name2) entry.getKey();
            AbstractC7384g abstractC7384g = (AbstractC7384g) entry.getValue();
            ClassLoader classLoader = clsM3781s.getClassLoader();
            Intrinsics.m19858e(classLoader, "getClassLoader(...)");
            Object objM3783u = m3783u(abstractC7384g, classLoader);
            Tuples tuplesM21624a = objM3783u != null ? Tuples3.m21624a(name2.m23597e(), objM3783u) : null;
            if (tuplesM21624a != null) {
                arrayList.add(tuplesM21624a);
            }
        }
        return (Annotation) AnnotationConstructorCaller2.m4206e(clsM3781s, Maps2.m21997s(arrayList), null, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public static final Class<?> m3781s(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        SourceElement source = classDescriptor.getSource();
        Intrinsics.m19858e(source, "getSource(...)");
        if (source instanceof KotlinJvmBinarySourceElement) {
            KotlinJvmBinaryClass kotlinJvmBinaryClassM19017d = ((KotlinJvmBinarySourceElement) source).m19017d();
            Intrinsics.m19857d(kotlinJvmBinaryClassM19017d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((ReflectKotlinClass2) kotlinJvmBinaryClassM19017d).m7377d();
        }
        if (source instanceof RuntimeSourceElementFactory.a) {
            ReflectJavaElement reflectJavaElementMo7391b = ((RuntimeSourceElementFactory.a) source).mo7391b();
            Intrinsics.m19857d(reflectJavaElementMo7391b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((ReflectJavaClass2) reflectJavaElementMo7391b).mo7691y();
        }
        ClassId classIdM26263k = DescriptorUtils2.m26263k(classDescriptor);
        if (classIdM26263k == null) {
            return null;
        }
        return m3778p(reflectClassUtil.m7723e(classDescriptor.getClass()), classIdM26263k, 0);
    }

    /* JADX INFO: renamed from: t */
    public static final KVisibility m3782t(DescriptorVisibility2 descriptorVisibility2) {
        Intrinsics.m19859f(descriptorVisibility2, "<this>");
        if (Intrinsics.m19854a(descriptorVisibility2, DescriptorVisibilities.f5126e)) {
            return KVisibility.PUBLIC;
        }
        if (Intrinsics.m19854a(descriptorVisibility2, DescriptorVisibilities.f5124c)) {
            return KVisibility.PROTECTED;
        }
        if (Intrinsics.m19854a(descriptorVisibility2, DescriptorVisibilities.f5125d)) {
            return KVisibility.INTERNAL;
        }
        if (Intrinsics.m19854a(descriptorVisibility2, DescriptorVisibilities.f5122a) || Intrinsics.m19854a(descriptorVisibility2, DescriptorVisibilities.f5123b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final Object m3783u(AbstractC7384g<?> abstractC7384g, ClassLoader classLoader) {
        if (abstractC7384g instanceof C7378a) {
            return m3780r(((C7378a) abstractC7384g).mo25656b());
        }
        if (abstractC7384g instanceof C7379b) {
            return m3763a((C7379b) abstractC7384g, classLoader);
        }
        if (abstractC7384g instanceof C7387j) {
            Tuples<? extends ClassId, ? extends Name2> tuplesMo25656b = ((C7387j) abstractC7384g).mo25656b();
            ClassId classIdM21608a = tuplesMo25656b.m21608a();
            Name2 name2M21609b = tuplesMo25656b.m21609b();
            Class clsM3779q = m3779q(classLoader, classIdM21608a, 0, 4, null);
            if (clsM3779q != null) {
                return Util.m3762a(clsM3779q, name2M21609b.m23597e());
            }
        } else if (abstractC7384g instanceof C7394q) {
            C7394q.b bVarMo25656b = ((C7394q) abstractC7384g).mo25656b();
            if (bVarMo25656b instanceof C7394q.b.C7906b) {
                C7394q.b.C7906b c7906b = (C7394q.b.C7906b) bVarMo25656b;
                return m3778p(classLoader, c7906b.m25688b(), c7906b.m25687a());
            }
            if (!(bVarMo25656b instanceof C7394q.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            ClassifierDescriptor classifierDescriptorMo1837q = ((C7394q.b.a) bVarMo25656b).m25686a().mo2485J0().mo1839w();
            ClassDescriptor classDescriptor = classifierDescriptorMo1837q instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1837q : null;
            if (classDescriptor != null) {
                return m3781s(classDescriptor);
            }
        } else if (!(abstractC7384g instanceof AbstractC7388k) && !(abstractC7384g instanceof C7396s)) {
            return abstractC7384g.mo25656b();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public static final List<Annotation> m3784v(List<? extends Annotation> list) throws IllegalAccessException, InvocationTargetException {
        List listM22317e;
        if ((list instanceof Collection) && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m19854a(JvmClassMapping.m219b(JvmClassMapping.m218a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : list) {
                    Class clsM219b = JvmClassMapping.m219b(JvmClassMapping.m218a(annotation));
                    if (!Intrinsics.m19854a(clsM219b.getSimpleName(), "Container") || clsM219b.getAnnotation(RepeatableContainer.class) == null) {
                        listM22317e = CollectionsJVM.m22317e(annotation);
                    } else {
                        Object objInvoke = clsM219b.getDeclaredMethod("value", null).invoke(annotation, null);
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listM22317e = _ArraysJvm.m22136f((Annotation[]) objInvoke);
                    }
                    MutableCollections.m22341C(arrayList, listM22317e);
                }
                return arrayList;
            }
        }
        return list;
    }
}
