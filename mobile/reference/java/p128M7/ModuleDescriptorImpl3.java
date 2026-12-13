package p128M7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p068G7.KotlinBuiltIns;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.InvalidModuleException2;
import p098J7.ModuleCapability;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentProvider;
import p098J7.PackageViewDescriptor;
import p108K7.Annotations3;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.Sets2;
import p334f7._Arrays;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.Name2;
import p379j8.TargetPlatform;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M7.x, reason: use source file name */
/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleDescriptorImpl3 extends DeclarationDescriptorImpl implements ModuleDescriptor {

    /* JADX INFO: renamed from: j */
    public final StorageManager f7037j;

    /* JADX INFO: renamed from: k */
    public final KotlinBuiltIns f7038k;

    /* JADX INFO: renamed from: l */
    public final Name2 f7039l;

    /* JADX INFO: renamed from: m */
    public final Map<ModuleCapability<?>, Object> f7040m;

    /* JADX INFO: renamed from: n */
    public final PackageViewDescriptorFactory f7041n;

    /* JADX INFO: renamed from: o */
    public ModuleDescriptorImpl f7042o;

    /* JADX INFO: renamed from: p */
    public PackageFragmentProvider f7043p;

    /* JADX INFO: renamed from: q */
    public boolean f7044q;

    /* JADX INFO: renamed from: r */
    public final storage3<FqName, PackageViewDescriptor> f7045r;

    /* JADX INFO: renamed from: s */
    public final Lazy5 f7046s;

    /* JADX INFO: renamed from: M7.x$a */
    /* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
    public static final class a extends Lambda implements InterfaceC10177a<CompositePackageFragmentProvider> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompositePackageFragmentProvider invoke() {
            ModuleDescriptorImpl moduleDescriptorImpl = ModuleDescriptorImpl3.this.f7042o;
            ModuleDescriptorImpl3 moduleDescriptorImpl3 = ModuleDescriptorImpl3.this;
            if (moduleDescriptorImpl == null) {
                throw new AssertionError("Dependencies of module " + moduleDescriptorImpl3.m8138M0() + " were not set before querying module content");
            }
            List<ModuleDescriptorImpl3> listMo8127a = moduleDescriptorImpl.mo8127a();
            ModuleDescriptorImpl3.this.m8137L0();
            listMo8127a.contains(ModuleDescriptorImpl3.this);
            Iterator<T> it = listMo8127a.iterator();
            while (it.hasNext()) {
                ((ModuleDescriptorImpl3) it.next()).m8136Q0();
            }
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo8127a, 10));
            Iterator<T> it2 = listMo8127a.iterator();
            while (it2.hasNext()) {
                PackageFragmentProvider packageFragmentProvider = ((ModuleDescriptorImpl3) it2.next()).f7043p;
                Intrinsics3.m34264d(packageFragmentProvider);
                arrayList.add(packageFragmentProvider);
            }
            return new CompositePackageFragmentProvider(arrayList, "CompositeProvider@ModuleDescriptor for " + ModuleDescriptorImpl3.this.getName());
        }
    }

    /* JADX INFO: renamed from: M7.x$b */
    /* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
    public static final class b extends Lambda implements Function1<FqName, PackageViewDescriptor> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageViewDescriptor invoke(FqName fqName) {
            Intrinsics3.m34267g(fqName, "fqName");
            PackageViewDescriptorFactory packageViewDescriptorFactory = ModuleDescriptorImpl3.this.f7041n;
            ModuleDescriptorImpl3 moduleDescriptorImpl3 = ModuleDescriptorImpl3.this;
            return packageViewDescriptorFactory.mo7894a(moduleDescriptorImpl3, fqName, moduleDescriptorImpl3.f7037j);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl3(Name2 moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform) {
        this(moduleName, storageManager, builtIns, targetPlatform, null, null, 48, null);
        Intrinsics3.m34267g(moduleName, "moduleName");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(builtIns, "builtIns");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public final boolean m8136Q0() {
        return this.f7043p != null;
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: A */
    public <T> T mo1424A(ModuleCapability<T> capability) {
        Intrinsics3.m34267g(capability, "capability");
        T t10 = (T) this.f7040m.get(capability);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    /* JADX INFO: renamed from: L0 */
    public void m8137L0() {
        if (m8142R0()) {
            return;
        }
        InvalidModuleException2.m6860a(this);
    }

    /* JADX INFO: renamed from: M0 */
    public final String m8138M0() {
        String string = getName().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: N0 */
    public final PackageFragmentProvider m8139N0() {
        m8137L0();
        return m8140O0();
    }

    /* JADX INFO: renamed from: O0 */
    public final CompositePackageFragmentProvider m8140O0() {
        return (CompositePackageFragmentProvider) this.f7046s.getValue();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m8141P0(PackageFragmentProvider providerForModuleContent) {
        Intrinsics3.m34267g(providerForModuleContent, "providerForModuleContent");
        m8136Q0();
        this.f7043p = providerForModuleContent;
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m8142R0() {
        return this.f7044q;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m8143S0(ModuleDescriptorImpl dependencies) {
        Intrinsics3.m34267g(dependencies, "dependencies");
        this.f7042o = dependencies;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m8144T0(List<ModuleDescriptorImpl3> descriptors) {
        Intrinsics3.m34267g(descriptors, "descriptors");
        m8145U0(descriptors, Sets2.m28321d());
    }

    /* JADX INFO: renamed from: U0 */
    public final void m8145U0(List<ModuleDescriptorImpl3> descriptors, Set<ModuleDescriptorImpl3> friends) {
        Intrinsics3.m34267g(descriptors, "descriptors");
        Intrinsics3.m34267g(friends, "friends");
        m8143S0(new ModuleDescriptorImpl2(descriptors, friends, Collections4.m28624m(), Sets2.m28321d()));
    }

    /* JADX INFO: renamed from: V0 */
    public final void m8146V0(ModuleDescriptorImpl3... descriptors) {
        Intrinsics3.m34267g(descriptors, "descriptors");
        m8144T0(_Arrays.m28519y0(descriptors));
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        return ModuleDescriptor.a.m6865b(this);
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<FqName> mo1428l(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        m8137L0();
        return m8139N0().mo6881l(fqName, nameFilter);
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: l0 */
    public List<ModuleDescriptor> mo1429l0() {
        ModuleDescriptorImpl moduleDescriptorImpl = this.f7042o;
        if (moduleDescriptorImpl != null) {
            return moduleDescriptorImpl.mo8129c();
        }
        throw new AssertionError("Dependencies of module " + m8138M0() + " were not set");
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: n0 */
    public PackageViewDescriptor mo1430n0(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        m8137L0();
        return this.f7045r.invoke(fqName);
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo1431o() {
        return this.f7038k;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return (R) ModuleDescriptor.a.m6864a(this, declarationDescriptorVisitor, d10);
    }

    @Override // p128M7.DeclarationDescriptorImpl
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (!m8142R0()) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        PackageFragmentProvider packageFragmentProvider = this.f7043p;
        sb.append(packageFragmentProvider != null ? packageFragmentProvider.getClass().getSimpleName() : null);
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: z0 */
    public boolean mo1433z0(ModuleDescriptor targetModule) {
        Intrinsics3.m34267g(targetModule, "targetModule");
        if (Intrinsics3.m34262b(this, targetModule)) {
            return true;
        }
        ModuleDescriptorImpl moduleDescriptorImpl = this.f7042o;
        Intrinsics3.m34264d(moduleDescriptorImpl);
        return _Collections.m28197b0(moduleDescriptorImpl.mo8128b(), targetModule) || mo1429l0().contains(targetModule) || targetModule.mo1429l0().contains(this);
    }

    public /* synthetic */ ModuleDescriptorImpl3(Name2 name2, StorageManager storageManager, KotlinBuiltIns kotlinBuiltIns, TargetPlatform targetPlatform, Map map, Name2 name3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(name2, storageManager, kotlinBuiltIns, (i10 & 8) != 0 ? null : targetPlatform, (i10 & 16) != 0 ? Maps2.m28278h() : map, (i10 & 32) != 0 ? null : name3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl3(Name2 moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform, Map<ModuleCapability<?>, ? extends Object> capabilities, Name2 name2) {
        super(Annotations3.f6132a.m7218b(), moduleName);
        Intrinsics3.m34267g(moduleName, "moduleName");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(builtIns, "builtIns");
        Intrinsics3.m34267g(capabilities, "capabilities");
        this.f7037j = storageManager;
        this.f7038k = builtIns;
        this.f7039l = name2;
        if (moduleName.m29903k()) {
            this.f7040m = capabilities;
            PackageViewDescriptorFactory packageViewDescriptorFactory = (PackageViewDescriptorFactory) mo1424A(PackageViewDescriptorFactory.f6819a.m7895a());
            this.f7041n = packageViewDescriptorFactory == null ? PackageViewDescriptorFactory.b.f6822b : packageViewDescriptorFactory;
            this.f7044q = true;
            this.f7045r = storageManager.mo40851h(new b());
            this.f7046s = LazyJVM.m27662b(new a());
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
