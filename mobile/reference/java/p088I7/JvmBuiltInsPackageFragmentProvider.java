package p088I7;

import java.io.InputStream;
import p019B8.NewKotlinTypeChecker;
import p078H7.BuiltInFictitiousFunctionClassFactory;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p118L7.AdditionalClassPartsProvider;
import p118L7.PlatformDependentDeclarationFilter;
import p178R7.LookupTracker;
import p284b8.KotlinClassFinder;
import p334f7.Collections4;
import p368i8.FqName;
import p478s8.SamConversionResolver;
import p522w8.AbstractDeserializedPackageFragmentProvider;
import p522w8.AnnotationAndConstantLoaderImpl;
import p522w8.ContractDeserializer;
import p522w8.DeserializationConfiguration;
import p522w8.DeserializedClassDataFinder;
import p522w8.DeserializedPackageFragment;
import p522w8.EnumEntriesDeserializationSupport2;
import p522w8.ErrorReporter;
import p522w8.FlexibleTypeDeserializer;
import p522w8.LocalClassifierTypeSettings;
import p522w8.context5;
import p533x8.BuiltInSerializerProtocol;
import p533x8.BuiltInsPackageFragmentImpl;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I7.k, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsPackageFragmentProvider extends AbstractDeserializedPackageFragmentProvider {

    /* JADX INFO: renamed from: f */
    public static final a f5519f = new a(null);

    /* JADX INFO: renamed from: I7.k$a */
    /* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltInsPackageFragmentProvider(StorageManager storageManager, KotlinClassFinder finder, ModuleDescriptor moduleDescriptor, NotFoundClasses notFoundClasses, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, DeserializationConfiguration deserializationConfiguration, NewKotlinTypeChecker kotlinTypeChecker, SamConversionResolver samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(finder, "finder");
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics3.m34267g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics3.m34267g(deserializationConfiguration, "deserializationConfiguration");
        Intrinsics3.m34267g(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics3.m34267g(samConversionResolver, "samConversionResolver");
        DeserializedClassDataFinder deserializedClassDataFinder = new DeserializedClassDataFinder(this);
        BuiltInSerializerProtocol builtInSerializerProtocol = BuiltInSerializerProtocol.f41837r;
        AnnotationAndConstantLoaderImpl annotationAndConstantLoaderImpl = new AnnotationAndConstantLoaderImpl(moduleDescriptor, notFoundClasses, builtInSerializerProtocol);
        LocalClassifierTypeSettings.a aVar = LocalClassifierTypeSettings.a.f41651a;
        ErrorReporter DO_NOTHING = ErrorReporter.f41642a;
        Intrinsics3.m34266f(DO_NOTHING, "DO_NOTHING");
        m39620i(new context5(storageManager, moduleDescriptor, deserializationConfiguration, deserializedClassDataFinder, annotationAndConstantLoaderImpl, this, aVar, DO_NOTHING, LookupTracker.a.f8892a, FlexibleTypeDeserializer.a.f41643a, Collections4.m28627p(new BuiltInFictitiousFunctionClassFactory(storageManager, moduleDescriptor), new JvmBuiltInClassDescriptorFactory(storageManager, moduleDescriptor, null, 4, null)), notFoundClasses, ContractDeserializer.f41597a.m39645a(), additionalClassPartsProvider, platformDependentDeclarationFilter, builtInSerializerProtocol.m39433e(), kotlinTypeChecker, samConversionResolver, null, EnumEntriesDeserializationSupport2.f41650a, 262144, null));
    }

    @Override // p522w8.AbstractDeserializedPackageFragmentProvider
    /* JADX INFO: renamed from: d */
    public DeserializedPackageFragment mo6464d(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        InputStream inputStreamMo9313c = m39617f().mo9313c(fqName);
        if (inputStreamMo9313c != null) {
            return BuiltInsPackageFragmentImpl.f41839v.m40015a(fqName, m39619h(), m39618g(), inputStreamMo9313c, false);
        }
        return null;
    }
}
