package p533x8;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p008A7.KDeclarationContainer;
import p068G7.BuiltInsLoader;
import p068G7.StandardNames;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.PackageFragmentProvider;
import p098J7.PackageFragmentProviderImpl;
import p118L7.AdditionalClassPartsProvider;
import p118L7.ClassDescriptorFactory;
import p118L7.PlatformDependentDeclarationFilter;
import p178R7.LookupTracker;
import p334f7.Collections4;
import p334f7.Iterables2;
import p368i8.FqName;
import p478s8.SamConversionResolverImpl;
import p522w8.AnnotationAndConstantLoaderImpl;
import p522w8.ContractDeserializer;
import p522w8.DeserializationConfiguration;
import p522w8.DeserializedClassDataFinder;
import p522w8.ErrorReporter;
import p522w8.FlexibleTypeDeserializer;
import p522w8.LocalClassifierTypeSettings;
import p522w8.context5;
import p553z8.StorageManager;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x8.b, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInsLoaderImpl implements BuiltInsLoader {

    /* JADX INFO: renamed from: b */
    public final BuiltInsResourceLoader f41838b = new BuiltInsResourceLoader();

    /* JADX INFO: renamed from: x8.b$a */
    /* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<String, InputStream> {
        public a(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((BuiltInsResourceLoader) this.receiver).m40016a(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadResource";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(BuiltInsResourceLoader.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }
    }

    @Override // p068G7.BuiltInsLoader
    /* JADX INFO: renamed from: a */
    public PackageFragmentProvider mo3890a(StorageManager storageManager, ModuleDescriptor builtInsModule, Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z9) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(builtInsModule, "builtInsModule");
        Intrinsics3.m34267g(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics3.m34267g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics3.m34267g(additionalClassPartsProvider, "additionalClassPartsProvider");
        return m40013b(storageManager, builtInsModule, StandardNames.f2727F, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z9, new a(this.f41838b));
    }

    /* JADX INFO: renamed from: b */
    public final PackageFragmentProvider m40013b(StorageManager storageManager, ModuleDescriptor module, Set<FqName> packageFqNames, Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z9, Function1<? super String, ? extends InputStream> loadResource) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(packageFqNames, "packageFqNames");
        Intrinsics3.m34267g(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics3.m34267g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics3.m34267g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics3.m34267g(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(packageFqNames, 10));
        for (FqName fqName : packageFqNames) {
            String strM40011r = BuiltInSerializerProtocol.f41837r.m40011r(fqName);
            InputStream inputStreamInvoke = loadResource.invoke(strM40011r);
            if (inputStreamInvoke == null) {
                throw new IllegalStateException("Resource not found in classpath: " + strM40011r);
            }
            arrayList.add(BuiltInsPackageFragmentImpl.f41839v.m40015a(fqName, storageManager, module, inputStreamInvoke, z9));
        }
        PackageFragmentProviderImpl packageFragmentProviderImpl = new PackageFragmentProviderImpl(arrayList);
        NotFoundClasses notFoundClasses = new NotFoundClasses(storageManager, module);
        DeserializationConfiguration.a aVar = DeserializationConfiguration.a.f41621a;
        DeserializedClassDataFinder deserializedClassDataFinder = new DeserializedClassDataFinder(packageFragmentProviderImpl);
        BuiltInSerializerProtocol builtInSerializerProtocol = BuiltInSerializerProtocol.f41837r;
        AnnotationAndConstantLoaderImpl annotationAndConstantLoaderImpl = new AnnotationAndConstantLoaderImpl(module, notFoundClasses, builtInSerializerProtocol);
        LocalClassifierTypeSettings.a aVar2 = LocalClassifierTypeSettings.a.f41651a;
        ErrorReporter DO_NOTHING = ErrorReporter.f41642a;
        Intrinsics3.m34266f(DO_NOTHING, "DO_NOTHING");
        context5 context5Var = new context5(storageManager, module, aVar, deserializedClassDataFinder, annotationAndConstantLoaderImpl, packageFragmentProviderImpl, aVar2, DO_NOTHING, LookupTracker.a.f8892a, FlexibleTypeDeserializer.a.f41643a, classDescriptorFactories, notFoundClasses, ContractDeserializer.f41597a.m39645a(), additionalClassPartsProvider, platformDependentDeclarationFilter, builtInSerializerProtocol.m39433e(), null, new SamConversionResolverImpl(storageManager, Collections4.m28624m()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BuiltInsPackageFragmentImpl) it.next()).mo39688I0(context5Var);
        }
        return packageFragmentProviderImpl;
    }
}
