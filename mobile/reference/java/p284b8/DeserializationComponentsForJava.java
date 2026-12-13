package p284b8;

import p019B8.NewKotlinTypeChecker;
import p039D8.TypeAttributeTranslators;
import p068G7.KotlinBuiltIns;
import p088I7.JvmBuiltIns;
import p088I7.JvmBuiltInsPackageFragmentProvider;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p118L7.AdditionalClassPartsProvider;
import p118L7.PlatformDependentDeclarationFilter;
import p128M7.CompositePackageFragmentProvider;
import p128M7.ModuleDescriptorImpl3;
import p178R7.LookupTracker;
import p188S7.JavaClassFinder;
import p198T7.JavaResolverCache;
import p218V7.LazyJavaPackageFragmentProvider;
import p218V7.ModuleClassResolver2;
import p248Y7.JavaSourceElementFactory2;
import p334f7.Collections4;
import p357h8.JvmMetadataVersion;
import p357h8.JvmProtoBufUtil;
import p368i8.Name2;
import p467r8.JavaDescriptorResolver;
import p478s8.SamConversionResolverImpl;
import p522w8.ContractDeserializer;
import p522w8.DeserializationConfiguration;
import p522w8.EnumEntriesDeserializationSupport2;
import p522w8.ErrorReporter;
import p522w8.LocalClassifierTypeSettings;
import p522w8.context5;
import p553z8.LockBasedStorageManager;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.h, reason: use source file name */
/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializationComponentsForJava {

    /* JADX INFO: renamed from: b */
    public static final a f14391b = new a(null);

    /* JADX INFO: renamed from: a */
    public final context5 f14392a;

    /* JADX INFO: renamed from: b8.h$a */
    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a {

        /* JADX INFO: renamed from: b8.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
        public static final class C11091a {

            /* JADX INFO: renamed from: a */
            public final DeserializationComponentsForJava f14393a;

            /* JADX INFO: renamed from: b */
            public final DeserializedDescriptorResolver f14394b;

            public C11091a(DeserializationComponentsForJava deserializationComponentsForJava, DeserializedDescriptorResolver deserializedDescriptorResolver) {
                Intrinsics3.m34267g(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics3.m34267g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f14393a = deserializationComponentsForJava;
                this.f14394b = deserializedDescriptorResolver;
            }

            /* JADX INFO: renamed from: a */
            public final DeserializationComponentsForJava m15795a() {
                return this.f14393a;
            }

            /* JADX INFO: renamed from: b */
            public final DeserializedDescriptorResolver m15796b() {
                return this.f14394b;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final C11091a m15794a(KotlinClassFinder kotlinClassFinder, KotlinClassFinder jvmBuiltInsKotlinClassFinder, JavaClassFinder javaClassFinder, String moduleName, ErrorReporter errorReporter, JavaSourceElementFactory2 javaSourceElementFactory) {
            Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics3.m34267g(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            Intrinsics3.m34267g(javaClassFinder, "javaClassFinder");
            Intrinsics3.m34267g(moduleName, "moduleName");
            Intrinsics3.m34267g(errorReporter, "errorReporter");
            Intrinsics3.m34267g(javaSourceElementFactory, "javaSourceElementFactory");
            LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
            JvmBuiltIns jvmBuiltIns = new JvmBuiltIns(lockBasedStorageManager, JvmBuiltIns.a.FROM_DEPENDENCIES);
            Name2 name2M29899m = Name2.m29899m('<' + moduleName + '>');
            Intrinsics3.m34266f(name2M29899m, "special(...)");
            ModuleDescriptorImpl3 moduleDescriptorImpl3 = new ModuleDescriptorImpl3(name2M29899m, lockBasedStorageManager, jvmBuiltIns, null, null, null, 56, null);
            jvmBuiltIns.m3963E0(moduleDescriptorImpl3);
            jvmBuiltIns.m6417J0(moduleDescriptorImpl3, true);
            DeserializedDescriptorResolver deserializedDescriptorResolver = new DeserializedDescriptorResolver();
            ModuleClassResolver2 moduleClassResolver2 = new ModuleClassResolver2();
            NotFoundClasses notFoundClasses = new NotFoundClasses(lockBasedStorageManager, moduleDescriptorImpl3);
            LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProviderM15798b = DeserializationComponentsForJava2.m15798b(javaClassFinder, moduleDescriptorImpl3, lockBasedStorageManager, notFoundClasses, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, javaSourceElementFactory, moduleClassResolver2, (512 & 512) != 0 ? PackagePartProvider.a.f14437a : null);
            DeserializationComponentsForJava deserializationComponentsForJavaM15797a = DeserializationComponentsForJava2.m15797a(moduleDescriptorImpl3, lockBasedStorageManager, notFoundClasses, lazyJavaPackageFragmentProviderM15798b, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, JvmMetadataVersion.f32842i);
            deserializedDescriptorResolver.m15812m(deserializationComponentsForJavaM15797a);
            JavaResolverCache EMPTY = JavaResolverCache.f10143a;
            Intrinsics3.m34266f(EMPTY, "EMPTY");
            JavaDescriptorResolver javaDescriptorResolver = new JavaDescriptorResolver(lazyJavaPackageFragmentProviderM15798b, EMPTY);
            moduleClassResolver2.m12767c(javaDescriptorResolver);
            JvmBuiltInsPackageFragmentProvider jvmBuiltInsPackageFragmentProvider = new JvmBuiltInsPackageFragmentProvider(lockBasedStorageManager, jvmBuiltInsKotlinClassFinder, moduleDescriptorImpl3, notFoundClasses, jvmBuiltIns.m6416I0(), jvmBuiltIns.m6416I0(), DeserializationConfiguration.a.f41621a, NewKotlinTypeChecker.f580b.m891a(), new SamConversionResolverImpl(lockBasedStorageManager, Collections4.m28624m()));
            moduleDescriptorImpl3.m8146V0(moduleDescriptorImpl3);
            moduleDescriptorImpl3.m8141P0(new CompositePackageFragmentProvider(Collections4.m28627p(javaDescriptorResolver.m37793a(), jvmBuiltInsPackageFragmentProvider), "CompositeProvider@RuntimeModuleData for " + moduleDescriptorImpl3));
            return new C11091a(deserializationComponentsForJavaM15797a, deserializedDescriptorResolver);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeserializationComponentsForJava(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, JavaClassDataFinder classDataFinder, BinaryClassAnnotationAndConstantLoaderImpl annotationAndConstantLoader, LazyJavaPackageFragmentProvider packageFragmentProvider, NotFoundClasses notFoundClasses, ErrorReporter errorReporter, LookupTracker lookupTracker, ContractDeserializer contractDeserializer, NewKotlinTypeChecker kotlinTypeChecker, TypeAttributeTranslators typeAttributeTranslators) {
        PlatformDependentDeclarationFilter platformDependentDeclarationFilterM6416I0;
        AdditionalClassPartsProvider additionalClassPartsProviderM6416I0;
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        Intrinsics3.m34267g(configuration, "configuration");
        Intrinsics3.m34267g(classDataFinder, "classDataFinder");
        Intrinsics3.m34267g(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics3.m34267g(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(errorReporter, "errorReporter");
        Intrinsics3.m34267g(lookupTracker, "lookupTracker");
        Intrinsics3.m34267g(contractDeserializer, "contractDeserializer");
        Intrinsics3.m34267g(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics3.m34267g(typeAttributeTranslators, "typeAttributeTranslators");
        KotlinBuiltIns kotlinBuiltInsMo1431o = moduleDescriptor.mo1431o();
        JvmBuiltIns jvmBuiltIns = kotlinBuiltInsMo1431o instanceof JvmBuiltIns ? (JvmBuiltIns) kotlinBuiltInsMo1431o : null;
        this.f14392a = new context5(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, LocalClassifierTypeSettings.a.f41651a, errorReporter, lookupTracker, JavaFlexibleTypeDeserializer.f14405a, Collections4.m28624m(), notFoundClasses, contractDeserializer, (jvmBuiltIns == null || (additionalClassPartsProviderM6416I0 = jvmBuiltIns.m6416I0()) == null) ? AdditionalClassPartsProvider.a.f6685a : additionalClassPartsProviderM6416I0, (jvmBuiltIns == null || (platformDependentDeclarationFilterM6416I0 = jvmBuiltIns.m6416I0()) == null) ? PlatformDependentDeclarationFilter.b.f6687a : platformDependentDeclarationFilterM6416I0, JvmProtoBufUtil.f32855a.m29628a(), kotlinTypeChecker, new SamConversionResolverImpl(storageManager, Collections4.m28624m()), typeAttributeTranslators.m2137a(), EnumEntriesDeserializationSupport2.f41650a);
    }

    /* JADX INFO: renamed from: a */
    public final context5 m15793a() {
        return this.f14392a;
    }
}
