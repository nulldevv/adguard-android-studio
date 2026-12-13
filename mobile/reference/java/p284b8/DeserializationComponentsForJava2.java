package p284b8;

import java.util.List;
import p009A8.TypeAttributeTranslator2;
import p019B8.NewKotlinTypeChecker;
import p039D8.TypeAttributeTranslators;
import p068G7.ReflectionTypes;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.SupertypeLoopChecker;
import p178R7.LookupTracker;
import p188S7.AnnotationTypeQualifierResolver;
import p188S7.JavaClassFinder;
import p188S7.JavaClassesTracker;
import p188S7.JavaModuleAnnotationsProvider;
import p188S7.JavaTypeEnhancementState;
import p198T7.JavaPropertyInitializerEvaluator;
import p198T7.JavaResolverCache;
import p198T7.SignaturePropagator;
import p218V7.LazyJavaPackageFragmentProvider;
import p218V7.ModuleClassResolver;
import p218V7.context2;
import p218V7.context3;
import p248Y7.JavaSourceElementFactory2;
import p258Z7.InterfaceC2675a;
import p269a8.signatureEnhancement;
import p269a8.typeEnhancement3;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p478s8.SamConversionResolverImpl;
import p522w8.ContractDeserializer;
import p522w8.DeserializationConfiguration;
import p522w8.ErrorReporter;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.i, reason: use source file name */
/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializationComponentsForJava2 {

    /* JADX INFO: renamed from: b8.i$a */
    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a implements JavaModuleAnnotationsProvider {
        @Override // p188S7.JavaModuleAnnotationsProvider
        /* JADX INFO: renamed from: a */
        public List<InterfaceC2675a> mo11004a(ClassId classId) {
            Intrinsics3.m34267g(classId, "classId");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DeserializationComponentsForJava m15797a(ModuleDescriptor module, StorageManager storageManager, NotFoundClasses notFoundClasses, LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, KotlinClassFinder reflectKotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ErrorReporter errorReporter, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        Intrinsics3.m34267g(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics3.m34267g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics3.m34267g(errorReporter, "errorReporter");
        Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
        return new DeserializationComponentsForJava(storageManager, module, DeserializationConfiguration.a.f41621a, new JavaClassDataFinder(reflectKotlinClassFinder, deserializedDescriptorResolver), BinaryClassAnnotationAndConstantLoaderImpl2.m15787a(module, notFoundClasses, storageManager, reflectKotlinClassFinder, jvmMetadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, LookupTracker.a.f8892a, ContractDeserializer.f41597a.m39645a(), NewKotlinTypeChecker.f580b.m891a(), new TypeAttributeTranslators(CollectionsJVM.m28616e(TypeAttributeTranslator2.f407a)));
    }

    /* JADX INFO: renamed from: b */
    public static final LazyJavaPackageFragmentProvider m15798b(JavaClassFinder javaClassFinder, ModuleDescriptor module, StorageManager storageManager, NotFoundClasses notFoundClasses, KotlinClassFinder reflectKotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ErrorReporter errorReporter, JavaSourceElementFactory2 javaSourceElementFactory, ModuleClassResolver singleModuleClassResolver, PackagePartProvider packagePartProvider) {
        Intrinsics3.m34267g(javaClassFinder, "javaClassFinder");
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics3.m34267g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics3.m34267g(errorReporter, "errorReporter");
        Intrinsics3.m34267g(javaSourceElementFactory, "javaSourceElementFactory");
        Intrinsics3.m34267g(singleModuleClassResolver, "singleModuleClassResolver");
        Intrinsics3.m34267g(packagePartProvider, "packagePartProvider");
        SignaturePropagator DO_NOTHING = SignaturePropagator.f10150a;
        Intrinsics3.m34266f(DO_NOTHING, "DO_NOTHING");
        JavaResolverCache EMPTY = JavaResolverCache.f10143a;
        Intrinsics3.m34266f(EMPTY, "EMPTY");
        JavaPropertyInitializerEvaluator.a aVar = JavaPropertyInitializerEvaluator.a.f10142a;
        SamConversionResolverImpl samConversionResolverImpl = new SamConversionResolverImpl(storageManager, Collections4.m28624m());
        SupertypeLoopChecker.a aVar2 = SupertypeLoopChecker.a.f5865a;
        LookupTracker.a aVar3 = LookupTracker.a.f8892a;
        ReflectionTypes reflectionTypes = new ReflectionTypes(module, notFoundClasses);
        JavaTypeEnhancementState.b bVar = JavaTypeEnhancementState.f9533d;
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver = new AnnotationTypeQualifierResolver(bVar.m11023a());
        context3.a aVar4 = context3.a.f11277a;
        return new LazyJavaPackageFragmentProvider(new context2(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar, samConversionResolverImpl, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar2, aVar3, module, reflectionTypes, annotationTypeQualifierResolver, new signatureEnhancement(new typeEnhancement3(aVar4)), JavaClassesTracker.a.f9511a, aVar4, NewKotlinTypeChecker.f580b.m891a(), bVar.m11023a(), new a(), null, 8388608, null));
    }
}
