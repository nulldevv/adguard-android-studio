package p151Q6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p133O6.BuiltInsPackageFragment;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DeclarationDescriptor;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.SourceElement;
import p178T6.ClassDescriptorFactory;
import p187U6.ClassDescriptorImpl;
import p386n6.CollectionsJVM;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q6.e, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory {

    /* JADX INFO: renamed from: g */
    public static final Name2 f4905g;

    /* JADX INFO: renamed from: h */
    public static final ClassId f4906h;

    /* JADX INFO: renamed from: a */
    public final ModuleDescriptor f4907a;

    /* JADX INFO: renamed from: b */
    public final Function1<ModuleDescriptor, DeclarationDescriptor> f4908b;

    /* JADX INFO: renamed from: c */
    public final storage5 f4909c;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty4<Object>[] f4903e = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* JADX INFO: renamed from: d */
    public static final b f4902d = new b(null);

    /* JADX INFO: renamed from: f */
    public static final FqName f4904f = StandardNames.f4086y;

    /* JADX INFO: renamed from: Q6.e$a */
    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, BuiltInsPackageFragment> {

        /* JADX INFO: renamed from: e */
        public static final a f4910e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BuiltInsPackageFragment invoke(ModuleDescriptor module) {
            Intrinsics.m19859f(module, "module");
            List<PackageFragmentDescriptor> listMo5773F = module.mo3427r0(JvmBuiltInClassDescriptorFactory.f4904f).mo5773F();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo5773F) {
                if (obj instanceof BuiltInsPackageFragment) {
                    arrayList.add(obj);
                }
            }
            return (BuiltInsPackageFragment) _Collections.m21923m0(arrayList);
        }
    }

    /* JADX INFO: renamed from: Q6.e$b */
    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m5562a() {
            return JvmBuiltInClassDescriptorFactory.f4906h;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: Q6.e$c */
    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class c extends Lambda implements InterfaceC0107a<ClassDescriptorImpl> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageManager f4912i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StorageManager storageManager) {
            super(0);
            this.f4912i = storageManager;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptorImpl invoke() {
            ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl((DeclarationDescriptor) JvmBuiltInClassDescriptorFactory.this.f4908b.invoke(JvmBuiltInClassDescriptorFactory.this.f4907a), JvmBuiltInClassDescriptorFactory.f4905g, Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsJVM.m22317e(JvmBuiltInClassDescriptorFactory.this.f4907a.mo3424n().m4926i()), SourceElement.f5097a, false, this.f4912i);
            classDescriptorImpl.m6726H0(new CloneableClassScope(this.f4912i, classDescriptorImpl), Sets2.m22029d(), null);
            return classDescriptorImpl;
        }
    }

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.a.f4132d;
        Name2 name2M23580i = fqNameUnsafe.m23580i();
        Intrinsics.m19858e(name2M23580i, "shortName(...)");
        f4905g = name2M23580i;
        ClassId classIdM23550m = ClassId.m23550m(fqNameUnsafe.m23583l());
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        f4906h = classIdM23550m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JvmBuiltInClassDescriptorFactory(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1<? super ModuleDescriptor, ? extends DeclarationDescriptor> computeContainingDeclaration) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m19859f(computeContainingDeclaration, "computeContainingDeclaration");
        this.f4907a = moduleDescriptor;
        this.f4908b = computeContainingDeclaration;
        this.f4909c = storageManager.mo2302a(new c(storageManager));
    }

    @Override // p178T6.ClassDescriptorFactory
    /* JADX INFO: renamed from: a */
    public boolean mo5224a(FqName packageFqName, Name2 name) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        Intrinsics.m19859f(name, "name");
        return Intrinsics.m19854a(name, f4905g) && Intrinsics.m19854a(packageFqName, f4904f);
    }

    @Override // p178T6.ClassDescriptorFactory
    /* JADX INFO: renamed from: b */
    public Collection<ClassDescriptor> mo5225b(FqName packageFqName) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        return Intrinsics.m19854a(packageFqName, f4904f) ? SetsJVM.m22028c(m5560i()) : Sets2.m22029d();
    }

    @Override // p178T6.ClassDescriptorFactory
    /* JADX INFO: renamed from: c */
    public ClassDescriptor mo5226c(ClassId classId) {
        Intrinsics.m19859f(classId, "classId");
        if (Intrinsics.m19854a(classId, f4906h)) {
            return m5560i();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final ClassDescriptorImpl m5560i() {
        return (ClassDescriptorImpl) storage7.m2346a(this.f4909c, this, f4903e[0]);
    }

    public /* synthetic */ JvmBuiltInClassDescriptorFactory(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1 function1, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, (i9 & 4) != 0 ? a.f4910e : function1);
    }
}
