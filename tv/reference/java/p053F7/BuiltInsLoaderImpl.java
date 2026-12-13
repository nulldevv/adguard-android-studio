package p053F7;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p008A7.SamConversionResolverImpl;
import p044E7.AnnotationAndConstantLoaderImpl;
import p044E7.ContractDeserializer;
import p044E7.DeserializationConfiguration;
import p044E7.DeserializedClassDataFinder;
import p044E7.ErrorReporter;
import p044E7.FlexibleTypeDeserializer;
import p044E7.LocalClassifierTypeSettings;
import p044E7.context;
import p071H7.StorageManager;
import p079I6.KDeclarationContainer;
import p133O6.BuiltInsLoader;
import p133O6.StandardNames;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.PackageFragmentProvider;
import p160R6.PackageFragmentProviderImpl;
import p178T6.AdditionalClassPartsProvider;
import p178T6.ClassDescriptorFactory;
import p178T6.PlatformDependentDeclarationFilter;
import p232Z6.LookupTracker;
import p386n6.Collections5;
import p386n6.Iterables2;
import p417q7.FqName;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F7.b, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInsLoaderImpl implements BuiltInsLoader {

    /* JADX INFO: renamed from: b */
    public final BuiltInsResourceLoader f1355b = new BuiltInsResourceLoader();

    /* JADX INFO: renamed from: F7.b$a */
    /* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<String, InputStream> {
        public a(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadResource";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(BuiltInsResourceLoader.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke(String p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((BuiltInsResourceLoader) this.receiver).m1667a(p9);
        }
    }

    @Override // p133O6.BuiltInsLoader
    /* JADX INFO: renamed from: a */
    public PackageFragmentProvider mo1663a(StorageManager storageManager, ModuleDescriptor builtInsModule, Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z9) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(builtInsModule, "builtInsModule");
        Intrinsics.m19859f(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.m19859f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m19859f(additionalClassPartsProvider, "additionalClassPartsProvider");
        return m1664b(storageManager, builtInsModule, StandardNames.f4061F, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z9, new a(this.f1355b));
    }

    /* JADX INFO: renamed from: b */
    public final PackageFragmentProvider m1664b(StorageManager storageManager, ModuleDescriptor module, Set<FqName> packageFqNames, Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z9, Function1<? super String, ? extends InputStream> loadResource) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(packageFqNames, "packageFqNames");
        Intrinsics.m19859f(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.m19859f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m19859f(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.m19859f(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(packageFqNames, 10));
        for (FqName fqName : packageFqNames) {
            String strM1661r = BuiltInSerializerProtocol.f1354r.m1661r(fqName);
            InputStream inputStreamInvoke = loadResource.invoke(strM1661r);
            if (inputStreamInvoke == null) {
                throw new IllegalStateException("Resource not found in classpath: " + strM1661r);
            }
            arrayList.add(BuiltInsPackageFragmentImpl.f1356v.m1666a(fqName, storageManager, module, inputStreamInvoke, z9));
        }
        PackageFragmentProviderImpl packageFragmentProviderImpl = new PackageFragmentProviderImpl(arrayList);
        NotFoundClasses notFoundClasses = new NotFoundClasses(storageManager, module);
        DeserializationConfiguration.a aVar = DeserializationConfiguration.a.f1079a;
        DeserializedClassDataFinder deserializedClassDataFinder = new DeserializedClassDataFinder(packageFragmentProviderImpl);
        BuiltInSerializerProtocol builtInSerializerProtocol = BuiltInSerializerProtocol.f1354r;
        AnnotationAndConstantLoaderImpl annotationAndConstantLoaderImpl = new AnnotationAndConstantLoaderImpl(module, notFoundClasses, builtInSerializerProtocol);
        LocalClassifierTypeSettings.a aVar2 = LocalClassifierTypeSettings.a.f1109a;
        ErrorReporter DO_NOTHING = ErrorReporter.f1100a;
        Intrinsics.m19858e(DO_NOTHING, "DO_NOTHING");
        context contextVar = new context(storageManager, module, aVar, deserializedClassDataFinder, annotationAndConstantLoaderImpl, packageFragmentProviderImpl, aVar2, DO_NOTHING, LookupTracker.a.f6859a, FlexibleTypeDeserializer.a.f1101a, classDescriptorFactories, notFoundClasses, ContractDeserializer.f1055a.m1281a(), additionalClassPartsProvider, platformDependentDeclarationFilter, builtInSerializerProtocol.m818e(), null, new SamConversionResolverImpl(storageManager, Collections5.m22325m()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BuiltInsPackageFragmentImpl) it.next()).mo1324I0(contextVar);
        }
        return packageFragmentProviderImpl;
    }
}
