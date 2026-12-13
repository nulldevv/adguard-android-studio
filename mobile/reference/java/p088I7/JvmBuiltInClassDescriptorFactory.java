package p088I7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p008A7.KProperty4;
import p068G7.BuiltInsPackageFragment;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DeclarationDescriptor;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.SourceElement;
import p118L7.ClassDescriptorFactory;
import p128M7.ClassDescriptorImpl;
import p334f7.CollectionsJVM;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I7.e, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory {

    /* JADX INFO: renamed from: g */
    public static final Name2 f5474g;

    /* JADX INFO: renamed from: h */
    public static final ClassId f5475h;

    /* JADX INFO: renamed from: a */
    public final ModuleDescriptor f5476a;

    /* JADX INFO: renamed from: b */
    public final Function1<ModuleDescriptor, DeclarationDescriptor> f5477b;

    /* JADX INFO: renamed from: c */
    public final storage5 f5478c;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty4<Object>[] f5472e = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* JADX INFO: renamed from: d */
    public static final b f5471d = new b(null);

    /* JADX INFO: renamed from: f */
    public static final FqName f5473f = StandardNames.f2752y;

    /* JADX INFO: renamed from: I7.e$a */
    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, BuiltInsPackageFragment> {

        /* JADX INFO: renamed from: e */
        public static final a f5479e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BuiltInsPackageFragment invoke(ModuleDescriptor module) {
            Intrinsics3.m34267g(module, "module");
            List<PackageFragmentDescriptor> listMo6889H = module.mo1430n0(JvmBuiltInClassDescriptorFactory.f5473f).mo6889H();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo6889H) {
                if (obj instanceof BuiltInsPackageFragment) {
                    arrayList.add(obj);
                }
            }
            return (BuiltInsPackageFragment) _Collections.m28214l0(arrayList);
        }
    }

    /* JADX INFO: renamed from: I7.e$b */
    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m6411a() {
            return JvmBuiltInClassDescriptorFactory.f5475h;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I7.e$c */
    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class c extends Lambda implements InterfaceC10177a<ClassDescriptorImpl> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageManager f5481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StorageManager storageManager) {
            super(0);
            this.f5481i = storageManager;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptorImpl invoke() {
            ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl((DeclarationDescriptor) JvmBuiltInClassDescriptorFactory.this.f5477b.invoke(JvmBuiltInClassDescriptorFactory.this.f5476a), JvmBuiltInClassDescriptorFactory.f5474g, Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsJVM.m28616e(JvmBuiltInClassDescriptorFactory.this.f5476a.mo1431o().m3985i()), SourceElement.f5860a, false, this.f5481i);
            classDescriptorImpl.m8032H0(new CloneableClassScope(this.f5481i, classDescriptorImpl), Sets2.m28321d(), null);
            return classDescriptorImpl;
        }
    }

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.a.f2798d;
        Name2 name2M29883i = fqNameUnsafe.m29883i();
        Intrinsics3.m34266f(name2M29883i, "shortName(...)");
        f5474g = name2M29883i;
        ClassId classIdM29853m = ClassId.m29853m(fqNameUnsafe.m29886l());
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        f5475h = classIdM29853m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JvmBuiltInClassDescriptorFactory(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1<? super ModuleDescriptor, ? extends DeclarationDescriptor> computeContainingDeclaration) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        Intrinsics3.m34267g(computeContainingDeclaration, "computeContainingDeclaration");
        this.f5476a = moduleDescriptor;
        this.f5477b = computeContainingDeclaration;
        this.f5478c = storageManager.mo40849f(new c(storageManager));
    }

    @Override // p118L7.ClassDescriptorFactory
    /* JADX INFO: renamed from: a */
    public Collection<ClassDescriptor> mo4411a(FqName packageFqName) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        return Intrinsics3.m34262b(packageFqName, f5473f) ? SetsJVM.m28320c(m6409i()) : Sets2.m28321d();
    }

    @Override // p118L7.ClassDescriptorFactory
    /* JADX INFO: renamed from: b */
    public boolean mo4412b(FqName packageFqName, Name2 name) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        Intrinsics3.m34267g(name, "name");
        return Intrinsics3.m34262b(name, f5474g) && Intrinsics3.m34262b(packageFqName, f5473f);
    }

    @Override // p118L7.ClassDescriptorFactory
    /* JADX INFO: renamed from: c */
    public ClassDescriptor mo4413c(ClassId classId) {
        Intrinsics3.m34267g(classId, "classId");
        if (Intrinsics3.m34262b(classId, f5475h)) {
            return m6409i();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final ClassDescriptorImpl m6409i() {
        return (ClassDescriptorImpl) storage7.m40888a(this.f5478c, this, f5472e[0]);
    }

    public /* synthetic */ JvmBuiltInClassDescriptorFactory(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, (i10 & 4) != 0 ? a.f5479e : function1);
    }
}
