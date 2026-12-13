package p151Q6;

import java.io.InputStream;
import p008A7.SamConversionResolver;
import p044E7.AbstractDeserializedPackageFragmentProvider;
import p044E7.AnnotationAndConstantLoaderImpl;
import p044E7.ContractDeserializer;
import p044E7.DeserializationConfiguration;
import p044E7.DeserializedClassDataFinder;
import p044E7.DeserializedPackageFragment;
import p044E7.EnumEntriesDeserializationSupport2;
import p044E7.ErrorReporter;
import p044E7.FlexibleTypeDeserializer;
import p044E7.LocalClassifierTypeSettings;
import p044E7.context;
import p053F7.BuiltInSerializerProtocol;
import p053F7.BuiltInsPackageFragmentImpl;
import p071H7.StorageManager;
import p089J7.NewKotlinTypeChecker;
import p142P6.BuiltInFictitiousFunctionClassFactory;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p178T6.AdditionalClassPartsProvider;
import p178T6.PlatformDependentDeclarationFilter;
import p232Z6.LookupTracker;
import p347j7.KotlinClassFinder;
import p386n6.Collections5;
import p417q7.FqName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q6.k, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsPackageFragmentProvider extends AbstractDeserializedPackageFragmentProvider {

    /* JADX INFO: renamed from: f */
    public static final a f4950f = new a(null);

    /* JADX INFO: renamed from: Q6.k$a */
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
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(finder, "finder");
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.m19859f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m19859f(deserializationConfiguration, "deserializationConfiguration");
        Intrinsics.m19859f(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m19859f(samConversionResolver, "samConversionResolver");
        DeserializedClassDataFinder deserializedClassDataFinder = new DeserializedClassDataFinder(this);
        BuiltInSerializerProtocol builtInSerializerProtocol = BuiltInSerializerProtocol.f1354r;
        AnnotationAndConstantLoaderImpl annotationAndConstantLoaderImpl = new AnnotationAndConstantLoaderImpl(moduleDescriptor, notFoundClasses, builtInSerializerProtocol);
        LocalClassifierTypeSettings.a aVar = LocalClassifierTypeSettings.a.f1109a;
        ErrorReporter DO_NOTHING = ErrorReporter.f1100a;
        Intrinsics.m19858e(DO_NOTHING, "DO_NOTHING");
        m1243i(new context(storageManager, moduleDescriptor, deserializationConfiguration, deserializedClassDataFinder, annotationAndConstantLoaderImpl, this, aVar, DO_NOTHING, LookupTracker.a.f6859a, FlexibleTypeDeserializer.a.f1101a, Collections5.m22328p(new BuiltInFictitiousFunctionClassFactory(storageManager, moduleDescriptor), new JvmBuiltInClassDescriptorFactory(storageManager, moduleDescriptor, null, 4, null)), notFoundClasses, ContractDeserializer.f1055a.m1281a(), additionalClassPartsProvider, platformDependentDeclarationFilter, builtInSerializerProtocol.m818e(), kotlinTypeChecker, samConversionResolver, null, EnumEntriesDeserializationSupport2.f1108a, 262144, null));
    }

    @Override // p044E7.AbstractDeserializedPackageFragmentProvider
    /* JADX INFO: renamed from: d */
    public DeserializedPackageFragment mo1238d(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        InputStream inputStreamMo1335c = m1240f().mo1335c(fqName);
        if (inputStreamMo1335c != null) {
            return BuiltInsPackageFragmentImpl.f1356v.m1666a(fqName, m1242h(), m1241g(), inputStreamMo1335c, false);
        }
        return null;
    }
}
