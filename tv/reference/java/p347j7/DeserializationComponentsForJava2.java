package p347j7;

import java.util.List;
import p008A7.SamConversionResolverImpl;
import p044E7.ContractDeserializer;
import p044E7.DeserializationConfiguration;
import p044E7.ErrorReporter;
import p071H7.StorageManager;
import p080I7.TypeAttributeTranslator2;
import p089J7.NewKotlinTypeChecker;
import p107L7.TypeAttributeTranslators;
import p133O6.ReflectionTypes;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.SupertypeLoopChecker;
import p232Z6.LookupTracker;
import p242a7.AnnotationTypeQualifierResolver;
import p242a7.JavaClassFinder;
import p242a7.JavaClassesTracker;
import p242a7.JavaModuleAnnotationsProvider;
import p242a7.JavaTypeEnhancementState;
import p256b7.JavaPropertyInitializerEvaluator;
import p256b7.JavaResolverCache;
import p256b7.SignaturePropagator;
import p287d7.LazyJavaPackageFragmentProvider;
import p287d7.ModuleClassResolver;
import p287d7.context4;
import p287d7.context5;
import p317g7.JavaSourceElementFactory2;
import p327h7.InterfaceC5524a;
import p337i7.signatureEnhancement;
import p337i7.typeEnhancement3;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.i, reason: use source file name */
/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializationComponentsForJava2 {

    /* JADX INFO: renamed from: j7.i$a */
    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a implements JavaModuleAnnotationsProvider {
        @Override // p242a7.JavaModuleAnnotationsProvider
        /* JADX INFO: renamed from: a */
        public List<InterfaceC5524a> mo8875a(ClassId classId) {
            Intrinsics.m19859f(classId, "classId");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DeserializationComponentsForJava m18957a(ModuleDescriptor module, StorageManager storageManager, NotFoundClasses notFoundClasses, LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, KotlinClassFinder reflectKotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ErrorReporter errorReporter, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        Intrinsics.m19859f(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.m19859f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.m19859f(errorReporter, "errorReporter");
        Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
        return new DeserializationComponentsForJava(storageManager, module, DeserializationConfiguration.a.f1079a, new JavaClassDataFinder(reflectKotlinClassFinder, deserializedDescriptorResolver), BinaryClassAnnotationAndConstantLoaderImpl2.m18947a(module, notFoundClasses, storageManager, reflectKotlinClassFinder, jvmMetadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, LookupTracker.a.f6859a, ContractDeserializer.f1055a.m1281a(), NewKotlinTypeChecker.f2478b.m3077a(), new TypeAttributeTranslators(CollectionsJVM.m22317e(TypeAttributeTranslator2.f2324a)));
    }

    /* JADX INFO: renamed from: b */
    public static final LazyJavaPackageFragmentProvider m18958b(JavaClassFinder javaClassFinder, ModuleDescriptor module, StorageManager storageManager, NotFoundClasses notFoundClasses, KotlinClassFinder reflectKotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ErrorReporter errorReporter, JavaSourceElementFactory2 javaSourceElementFactory, ModuleClassResolver singleModuleClassResolver, PackagePartProvider packagePartProvider) {
        Intrinsics.m19859f(javaClassFinder, "javaClassFinder");
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.m19859f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.m19859f(errorReporter, "errorReporter");
        Intrinsics.m19859f(javaSourceElementFactory, "javaSourceElementFactory");
        Intrinsics.m19859f(singleModuleClassResolver, "singleModuleClassResolver");
        Intrinsics.m19859f(packagePartProvider, "packagePartProvider");
        SignaturePropagator DO_NOTHING = SignaturePropagator.f8339a;
        Intrinsics.m19858e(DO_NOTHING, "DO_NOTHING");
        JavaResolverCache EMPTY = JavaResolverCache.f8332a;
        Intrinsics.m19858e(EMPTY, "EMPTY");
        JavaPropertyInitializerEvaluator.a aVar = JavaPropertyInitializerEvaluator.a.f8331a;
        SamConversionResolverImpl samConversionResolverImpl = new SamConversionResolverImpl(storageManager, Collections5.m22325m());
        SupertypeLoopChecker.a aVar2 = SupertypeLoopChecker.a.f5102a;
        LookupTracker.a aVar3 = LookupTracker.a.f6859a;
        ReflectionTypes reflectionTypes = new ReflectionTypes(module, notFoundClasses);
        JavaTypeEnhancementState.b bVar = JavaTypeEnhancementState.f7097d;
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver = new AnnotationTypeQualifierResolver(bVar.m8894a());
        context5.a aVar4 = context5.a.f12167a;
        return new LazyJavaPackageFragmentProvider(new context4(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar, samConversionResolverImpl, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar2, aVar3, module, reflectionTypes, annotationTypeQualifierResolver, new signatureEnhancement(new typeEnhancement3(aVar4)), JavaClassesTracker.a.f7075a, aVar4, NewKotlinTypeChecker.f2478b.m3077a(), bVar.m8894a(), new a(), null, 8388608, null));
    }
}
