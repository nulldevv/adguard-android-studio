package p347j7;

import p008A7.SamConversionResolverImpl;
import p044E7.ContractDeserializer;
import p044E7.DeserializationConfiguration;
import p044E7.EnumEntriesDeserializationSupport2;
import p044E7.ErrorReporter;
import p044E7.LocalClassifierTypeSettings;
import p044E7.context;
import p071H7.LockBasedStorageManager;
import p071H7.StorageManager;
import p089J7.NewKotlinTypeChecker;
import p107L7.TypeAttributeTranslators;
import p133O6.KotlinBuiltIns;
import p151Q6.JvmBuiltIns;
import p151Q6.JvmBuiltInsPackageFragmentProvider;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p178T6.AdditionalClassPartsProvider;
import p178T6.PlatformDependentDeclarationFilter;
import p187U6.CompositePackageFragmentProvider;
import p187U6.ModuleDescriptorImpl3;
import p232Z6.LookupTracker;
import p242a7.JavaClassFinder;
import p256b7.JavaResolverCache;
import p287d7.LazyJavaPackageFragmentProvider;
import p287d7.ModuleClassResolver2;
import p317g7.JavaSourceElementFactory2;
import p386n6.Collections5;
import p407p7.JvmMetadataVersion;
import p407p7.JvmProtoBufUtil;
import p417q7.Name2;
import p507z7.JavaDescriptorResolver;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.h, reason: use source file name */
/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializationComponentsForJava {

    /* JADX INFO: renamed from: b */
    public static final a f16356b = new a(null);

    /* JADX INFO: renamed from: a */
    public final context f16357a;

    /* JADX INFO: renamed from: j7.h$a */
    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a {

        /* JADX INFO: renamed from: j7.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
        public static final class C7812a {

            /* JADX INFO: renamed from: a */
            public final DeserializationComponentsForJava f16358a;

            /* JADX INFO: renamed from: b */
            public final DeserializedDescriptorResolver f16359b;

            public C7812a(DeserializationComponentsForJava deserializationComponentsForJava, DeserializedDescriptorResolver deserializedDescriptorResolver) {
                Intrinsics.m19859f(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics.m19859f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f16358a = deserializationComponentsForJava;
                this.f16359b = deserializedDescriptorResolver;
            }

            /* JADX INFO: renamed from: a */
            public final DeserializationComponentsForJava m18955a() {
                return this.f16358a;
            }

            /* JADX INFO: renamed from: b */
            public final DeserializedDescriptorResolver m18956b() {
                return this.f16359b;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final C7812a m18954a(KotlinClassFinder kotlinClassFinder, KotlinClassFinder jvmBuiltInsKotlinClassFinder, JavaClassFinder javaClassFinder, String moduleName, ErrorReporter errorReporter, JavaSourceElementFactory2 javaSourceElementFactory) {
            Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.m19859f(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            Intrinsics.m19859f(javaClassFinder, "javaClassFinder");
            Intrinsics.m19859f(moduleName, "moduleName");
            Intrinsics.m19859f(errorReporter, "errorReporter");
            Intrinsics.m19859f(javaSourceElementFactory, "javaSourceElementFactory");
            LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
            JvmBuiltIns jvmBuiltIns = new JvmBuiltIns(lockBasedStorageManager, JvmBuiltIns.a.FROM_DEPENDENCIES);
            Name2 name2M23596m = Name2.m23596m('<' + moduleName + '>');
            Intrinsics.m19858e(name2M23596m, "special(...)");
            ModuleDescriptorImpl3 moduleDescriptorImpl3 = new ModuleDescriptorImpl3(name2M23596m, lockBasedStorageManager, jvmBuiltIns, null, null, null, 56, null);
            jvmBuiltIns.m4904E0(moduleDescriptorImpl3);
            jvmBuiltIns.m5568J0(moduleDescriptorImpl3, true);
            DeserializedDescriptorResolver deserializedDescriptorResolver = new DeserializedDescriptorResolver();
            ModuleClassResolver2 moduleClassResolver2 = new ModuleClassResolver2();
            NotFoundClasses notFoundClasses = new NotFoundClasses(lockBasedStorageManager, moduleDescriptorImpl3);
            LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProviderM18958b = DeserializationComponentsForJava2.m18958b(javaClassFinder, moduleDescriptorImpl3, lockBasedStorageManager, notFoundClasses, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, javaSourceElementFactory, moduleClassResolver2, (512 & 512) != 0 ? PackagePartProvider.a.f16402a : null);
            DeserializationComponentsForJava deserializationComponentsForJavaM18957a = DeserializationComponentsForJava2.m18957a(moduleDescriptorImpl3, lockBasedStorageManager, notFoundClasses, lazyJavaPackageFragmentProviderM18958b, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, JvmMetadataVersion.f19513i);
            deserializedDescriptorResolver.m18973n(deserializationComponentsForJavaM18957a);
            JavaResolverCache EMPTY = JavaResolverCache.f8332a;
            Intrinsics.m19858e(EMPTY, "EMPTY");
            JavaDescriptorResolver javaDescriptorResolver = new JavaDescriptorResolver(lazyJavaPackageFragmentProviderM18958b, EMPTY);
            moduleClassResolver2.m14427c(javaDescriptorResolver);
            JvmBuiltInsPackageFragmentProvider jvmBuiltInsPackageFragmentProvider = new JvmBuiltInsPackageFragmentProvider(lockBasedStorageManager, jvmBuiltInsKotlinClassFinder, moduleDescriptorImpl3, notFoundClasses, jvmBuiltIns.m5567I0(), jvmBuiltIns.m5567I0(), DeserializationConfiguration.a.f1079a, NewKotlinTypeChecker.f2478b.m3077a(), new SamConversionResolverImpl(lockBasedStorageManager, Collections5.m22325m()));
            moduleDescriptorImpl3.m6838V0(moduleDescriptorImpl3);
            moduleDescriptorImpl3.m6833P0(new CompositePackageFragmentProvider(Collections5.m22328p(javaDescriptorResolver.m26398a(), jvmBuiltInsPackageFragmentProvider), "CompositeProvider@RuntimeModuleData for " + moduleDescriptorImpl3));
            return new C7812a(deserializationComponentsForJavaM18957a, deserializedDescriptorResolver);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeserializationComponentsForJava(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, JavaClassDataFinder classDataFinder, BinaryClassAnnotationAndConstantLoaderImpl annotationAndConstantLoader, LazyJavaPackageFragmentProvider packageFragmentProvider, NotFoundClasses notFoundClasses, ErrorReporter errorReporter, LookupTracker lookupTracker, ContractDeserializer contractDeserializer, NewKotlinTypeChecker kotlinTypeChecker, TypeAttributeTranslators typeAttributeTranslators) {
        PlatformDependentDeclarationFilter platformDependentDeclarationFilterM5567I0;
        AdditionalClassPartsProvider additionalClassPartsProviderM5567I0;
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m19859f(configuration, "configuration");
        Intrinsics.m19859f(classDataFinder, "classDataFinder");
        Intrinsics.m19859f(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.m19859f(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(errorReporter, "errorReporter");
        Intrinsics.m19859f(lookupTracker, "lookupTracker");
        Intrinsics.m19859f(contractDeserializer, "contractDeserializer");
        Intrinsics.m19859f(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m19859f(typeAttributeTranslators, "typeAttributeTranslators");
        KotlinBuiltIns kotlinBuiltInsMo3424n = moduleDescriptor.mo3424n();
        JvmBuiltIns jvmBuiltIns = kotlinBuiltInsMo3424n instanceof JvmBuiltIns ? (JvmBuiltIns) kotlinBuiltInsMo3424n : null;
        this.f16357a = new context(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, LocalClassifierTypeSettings.a.f1109a, errorReporter, lookupTracker, JavaFlexibleTypeDeserializer.f16370a, Collections5.m22325m(), notFoundClasses, contractDeserializer, (jvmBuiltIns == null || (additionalClassPartsProviderM5567I0 = jvmBuiltIns.m5567I0()) == null) ? AdditionalClassPartsProvider.a.f5510a : additionalClassPartsProviderM5567I0, (jvmBuiltIns == null || (platformDependentDeclarationFilterM5567I0 = jvmBuiltIns.m5567I0()) == null) ? PlatformDependentDeclarationFilter.b.f5512a : platformDependentDeclarationFilterM5567I0, JvmProtoBufUtil.f19526a.m23228a(), kotlinTypeChecker, new SamConversionResolverImpl(storageManager, Collections5.m22325m()), typeAttributeTranslators.m3980a(), EnumEntriesDeserializationSupport2.f1108a);
    }

    /* JADX INFO: renamed from: a */
    public final context m18953a() {
        return this.f16357a;
    }
}
