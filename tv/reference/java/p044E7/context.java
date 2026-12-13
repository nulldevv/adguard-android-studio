package p044E7;

import java.util.List;
import p008A7.SamConversionResolver;
import p062G7.DeserializedContainerSource2;
import p071H7.StorageManager;
import p080I7.TypeAttributeTranslator;
import p080I7.TypeAttributeTranslator2;
import p089J7.NewKotlinTypeChecker;
import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider;
import p169S6.AnnotationDescriptor;
import p178T6.AdditionalClassPartsProvider;
import p178T6.ClassDescriptorFactory;
import p178T6.PlatformDependentDeclarationFilter;
import p232Z6.LookupTracker;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.ClassId;
import p437s7.ExtensionRegistryLite2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.k, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context {

    /* JADX INFO: renamed from: a */
    public final StorageManager f1058a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f1059b;

    /* JADX INFO: renamed from: c */
    public final DeserializationConfiguration f1060c;

    /* JADX INFO: renamed from: d */
    public final ClassDataFinder f1061d;

    /* JADX INFO: renamed from: e */
    public final AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC7384g<?>> f1062e;

    /* JADX INFO: renamed from: f */
    public final PackageFragmentProvider f1063f;

    /* JADX INFO: renamed from: g */
    public final LocalClassifierTypeSettings f1064g;

    /* JADX INFO: renamed from: h */
    public final ErrorReporter f1065h;

    /* JADX INFO: renamed from: i */
    public final LookupTracker f1066i;

    /* JADX INFO: renamed from: j */
    public final FlexibleTypeDeserializer f1067j;

    /* JADX INFO: renamed from: k */
    public final Iterable<ClassDescriptorFactory> f1068k;

    /* JADX INFO: renamed from: l */
    public final NotFoundClasses f1069l;

    /* JADX INFO: renamed from: m */
    public final ContractDeserializer f1070m;

    /* JADX INFO: renamed from: n */
    public final AdditionalClassPartsProvider f1071n;

    /* JADX INFO: renamed from: o */
    public final PlatformDependentDeclarationFilter f1072o;

    /* JADX INFO: renamed from: p */
    public final ExtensionRegistryLite2 f1073p;

    /* JADX INFO: renamed from: q */
    public final NewKotlinTypeChecker f1074q;

    /* JADX INFO: renamed from: r */
    public final SamConversionResolver f1075r;

    /* JADX INFO: renamed from: s */
    public final List<TypeAttributeTranslator> f1076s;

    /* JADX INFO: renamed from: t */
    public final EnumEntriesDeserializationSupport f1077t;

    /* JADX INFO: renamed from: u */
    public final ClassDeserializer f1078u;

    /* JADX WARN: Multi-variable type inference failed */
    public context(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader<? extends AnnotationDescriptor, ? extends AbstractC7384g<?>> annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable<? extends ClassDescriptorFactory> fictitiousClassDescriptorFactories, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite2 extensionRegistryLite, NewKotlinTypeChecker kotlinTypeChecker, SamConversionResolver samConversionResolver, List<? extends TypeAttributeTranslator> typeAttributeTranslators, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m19859f(configuration, "configuration");
        Intrinsics.m19859f(classDataFinder, "classDataFinder");
        Intrinsics.m19859f(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.m19859f(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.m19859f(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.m19859f(errorReporter, "errorReporter");
        Intrinsics.m19859f(lookupTracker, "lookupTracker");
        Intrinsics.m19859f(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.m19859f(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(contractDeserializer, "contractDeserializer");
        Intrinsics.m19859f(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.m19859f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.m19859f(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.m19859f(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m19859f(samConversionResolver, "samConversionResolver");
        Intrinsics.m19859f(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics.m19859f(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f1058a = storageManager;
        this.f1059b = moduleDescriptor;
        this.f1060c = configuration;
        this.f1061d = classDataFinder;
        this.f1062e = annotationAndConstantLoader;
        this.f1063f = packageFragmentProvider;
        this.f1064g = localClassifierTypeSettings;
        this.f1065h = errorReporter;
        this.f1066i = lookupTracker;
        this.f1067j = flexibleTypeDeserializer;
        this.f1068k = fictitiousClassDescriptorFactories;
        this.f1069l = notFoundClasses;
        this.f1070m = contractDeserializer;
        this.f1071n = additionalClassPartsProvider;
        this.f1072o = platformDependentDeclarationFilter;
        this.f1073p = extensionRegistryLite;
        this.f1074q = kotlinTypeChecker;
        this.f1075r = samConversionResolver;
        this.f1076s = typeAttributeTranslators;
        this.f1077t = enumEntriesDeserializationSupport;
        this.f1078u = new ClassDeserializer(this);
    }

    /* JADX INFO: renamed from: a */
    public final context2 m1282a(PackageFragmentDescriptor descriptor, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2) {
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        return new context2(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, deserializedContainerSource2, null, Collections5.m22325m());
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m1283b(ClassId classId) {
        Intrinsics.m19859f(classId, "classId");
        return ClassDeserializer.m1273e(this.f1078u, classId, null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final AdditionalClassPartsProvider m1284c() {
        return this.f1071n;
    }

    /* JADX INFO: renamed from: d */
    public final AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC7384g<?>> m1285d() {
        return this.f1062e;
    }

    /* JADX INFO: renamed from: e */
    public final ClassDataFinder m1286e() {
        return this.f1061d;
    }

    /* JADX INFO: renamed from: f */
    public final ClassDeserializer m1287f() {
        return this.f1078u;
    }

    /* JADX INFO: renamed from: g */
    public final DeserializationConfiguration m1288g() {
        return this.f1060c;
    }

    /* JADX INFO: renamed from: h */
    public final ContractDeserializer m1289h() {
        return this.f1070m;
    }

    /* JADX INFO: renamed from: i */
    public final EnumEntriesDeserializationSupport m1290i() {
        return this.f1077t;
    }

    /* JADX INFO: renamed from: j */
    public final ErrorReporter m1291j() {
        return this.f1065h;
    }

    /* JADX INFO: renamed from: k */
    public final ExtensionRegistryLite2 m1292k() {
        return this.f1073p;
    }

    /* JADX INFO: renamed from: l */
    public final Iterable<ClassDescriptorFactory> m1293l() {
        return this.f1068k;
    }

    /* JADX INFO: renamed from: m */
    public final FlexibleTypeDeserializer m1294m() {
        return this.f1067j;
    }

    /* JADX INFO: renamed from: n */
    public final NewKotlinTypeChecker m1295n() {
        return this.f1074q;
    }

    /* JADX INFO: renamed from: o */
    public final LocalClassifierTypeSettings m1296o() {
        return this.f1064g;
    }

    /* JADX INFO: renamed from: p */
    public final LookupTracker m1297p() {
        return this.f1066i;
    }

    /* JADX INFO: renamed from: q */
    public final ModuleDescriptor m1298q() {
        return this.f1059b;
    }

    /* JADX INFO: renamed from: r */
    public final NotFoundClasses m1299r() {
        return this.f1069l;
    }

    /* JADX INFO: renamed from: s */
    public final PackageFragmentProvider m1300s() {
        return this.f1063f;
    }

    /* JADX INFO: renamed from: t */
    public final PlatformDependentDeclarationFilter m1301t() {
        return this.f1072o;
    }

    /* JADX INFO: renamed from: u */
    public final StorageManager m1302u() {
        return this.f1058a;
    }

    /* JADX INFO: renamed from: v */
    public final List<TypeAttributeTranslator> m1303v() {
        return this.f1076s;
    }

    public /* synthetic */ context(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration deserializationConfiguration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable iterable, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite2 extensionRegistryLite2, NewKotlinTypeChecker newKotlinTypeChecker, SamConversionResolver samConversionResolver, List list, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, deserializationConfiguration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, iterable, notFoundClasses, contractDeserializer, (i9 & 8192) != 0 ? AdditionalClassPartsProvider.a.f5510a : additionalClassPartsProvider, (i9 & 16384) != 0 ? PlatformDependentDeclarationFilter.a.f5511a : platformDependentDeclarationFilter, extensionRegistryLite2, (65536 & i9) != 0 ? NewKotlinTypeChecker.f2478b.m3077a() : newKotlinTypeChecker, samConversionResolver, (262144 & i9) != 0 ? CollectionsJVM.m22317e(TypeAttributeTranslator2.f2324a) : list, (i9 & 524288) != 0 ? EnumEntriesDeserializationSupport.a.f1099a : enumEntriesDeserializationSupport);
    }
}
