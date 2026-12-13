package p187U6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage3;
import p133O6.KotlinBuiltIns;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.InvalidModuleException2;
import p160R6.ModuleCapability;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentProvider;
import p160R6.PackageViewDescriptor;
import p169S6.Annotations3;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.Sets2;
import p386n6._Arrays;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.Name2;
import p427r7.TargetPlatform;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U6.x, reason: use source file name */
/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleDescriptorImpl3 extends DeclarationDescriptorImpl implements ModuleDescriptor {

    /* JADX INFO: renamed from: j */
    public final StorageManager f5840j;

    /* JADX INFO: renamed from: k */
    public final KotlinBuiltIns f5841k;

    /* JADX INFO: renamed from: l */
    public final Name2 f5842l;

    /* JADX INFO: renamed from: m */
    public final Map<ModuleCapability<?>, Object> f5843m;

    /* JADX INFO: renamed from: n */
    public final PackageViewDescriptorFactory f5844n;

    /* JADX INFO: renamed from: o */
    public ModuleDescriptorImpl f5845o;

    /* JADX INFO: renamed from: p */
    public PackageFragmentProvider f5846p;

    /* JADX INFO: renamed from: q */
    public boolean f5847q;

    /* JADX INFO: renamed from: r */
    public final storage3<FqName, PackageViewDescriptor> f5848r;

    /* JADX INFO: renamed from: s */
    public final Lazy5 f5849s;

    /* JADX INFO: renamed from: U6.x$a */
    /* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
    public static final class a extends Lambda implements InterfaceC0107a<CompositePackageFragmentProvider> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompositePackageFragmentProvider invoke() {
            ModuleDescriptorImpl moduleDescriptorImpl = ModuleDescriptorImpl3.this.f5845o;
            ModuleDescriptorImpl3 moduleDescriptorImpl3 = ModuleDescriptorImpl3.this;
            if (moduleDescriptorImpl == null) {
                throw new AssertionError("Dependencies of module " + moduleDescriptorImpl3.m6830M0() + " were not set before querying module content");
            }
            List<ModuleDescriptorImpl3> listMo6819a = moduleDescriptorImpl.mo6819a();
            ModuleDescriptorImpl3.this.m6829L0();
            listMo6819a.contains(ModuleDescriptorImpl3.this);
            Iterator<T> it = listMo6819a.iterator();
            while (it.hasNext()) {
                ((ModuleDescriptorImpl3) it.next()).m6827Q0();
            }
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo6819a, 10));
            Iterator<T> it2 = listMo6819a.iterator();
            while (it2.hasNext()) {
                PackageFragmentProvider packageFragmentProvider = ((ModuleDescriptorImpl3) it2.next()).f5846p;
                Intrinsics.m19856c(packageFragmentProvider);
                arrayList.add(packageFragmentProvider);
            }
            return new CompositePackageFragmentProvider(arrayList, "CompositeProvider@ModuleDescriptor for " + ModuleDescriptorImpl3.this.getName());
        }
    }

    /* JADX INFO: renamed from: U6.x$b */
    /* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
    public static final class b extends Lambda implements Function1<FqName, PackageViewDescriptor> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageViewDescriptor invoke(FqName fqName) {
            Intrinsics.m19859f(fqName, "fqName");
            PackageViewDescriptorFactory packageViewDescriptorFactory = ModuleDescriptorImpl3.this.f5844n;
            ModuleDescriptorImpl3 moduleDescriptorImpl3 = ModuleDescriptorImpl3.this;
            return packageViewDescriptorFactory.mo6593a(moduleDescriptorImpl3, fqName, moduleDescriptorImpl3.f5840j);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl3(Name2 moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform) {
        this(moduleName, storageManager, builtIns, targetPlatform, null, null, 48, null);
        Intrinsics.m19859f(moduleName, "moduleName");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(builtIns, "builtIns");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public final boolean m6827Q0() {
        return this.f5846p != null;
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: K */
    public boolean mo3421K(ModuleDescriptor targetModule) {
        Intrinsics.m19859f(targetModule, "targetModule");
        if (Intrinsics.m19854a(this, targetModule)) {
            return true;
        }
        ModuleDescriptorImpl moduleDescriptorImpl = this.f5845o;
        Intrinsics.m19856c(moduleDescriptorImpl);
        return _Collections.m21905b0(moduleDescriptorImpl.mo6820b(), targetModule) || mo3425p0().contains(targetModule) || targetModule.mo3425p0().contains(this);
    }

    /* JADX INFO: renamed from: L0 */
    public void m6829L0() {
        if (m6834R0()) {
            return;
        }
        InvalidModuleException2.m5748a(this);
    }

    /* JADX INFO: renamed from: M0 */
    public final String m6830M0() {
        String string = getName().toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return (R) ModuleDescriptor.a.m5752a(this, declarationDescriptorVisitor, d9);
    }

    /* JADX INFO: renamed from: N0 */
    public final PackageFragmentProvider m6831N0() {
        m6829L0();
        return m6832O0();
    }

    /* JADX INFO: renamed from: O0 */
    public final CompositePackageFragmentProvider m6832O0() {
        return (CompositePackageFragmentProvider) this.f5849s.getValue();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m6833P0(PackageFragmentProvider providerForModuleContent) {
        Intrinsics.m19859f(providerForModuleContent, "providerForModuleContent");
        m6827Q0();
        this.f5846p = providerForModuleContent;
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m6834R0() {
        return this.f5847q;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m6835S0(ModuleDescriptorImpl dependencies) {
        Intrinsics.m19859f(dependencies, "dependencies");
        this.f5845o = dependencies;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m6836T0(List<ModuleDescriptorImpl3> descriptors) {
        Intrinsics.m19859f(descriptors, "descriptors");
        m6837U0(descriptors, Sets2.m22029d());
    }

    /* JADX INFO: renamed from: U0 */
    public final void m6837U0(List<ModuleDescriptorImpl3> descriptors, Set<ModuleDescriptorImpl3> friends) {
        Intrinsics.m19859f(descriptors, "descriptors");
        Intrinsics.m19859f(friends, "friends");
        m6835S0(new ModuleDescriptorImpl2(descriptors, friends, Collections5.m22325m(), Sets2.m22029d()));
    }

    /* JADX INFO: renamed from: V0 */
    public final void m6838V0(ModuleDescriptorImpl3... descriptors) {
        Intrinsics.m19859f(descriptors, "descriptors");
        m6836T0(_Arrays.m22214u0(descriptors));
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        return ModuleDescriptor.a.m5753b(this);
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo3424n() {
        return this.f5841k;
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: p0 */
    public List<ModuleDescriptor> mo3425p0() {
        ModuleDescriptorImpl moduleDescriptorImpl = this.f5845o;
        if (moduleDescriptorImpl != null) {
            return moduleDescriptorImpl.mo6821c();
        }
        throw new AssertionError("Dependencies of module " + m6830M0() + " were not set");
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: q */
    public Collection<FqName> mo3426q(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        m6829L0();
        return m6831N0().mo1244q(fqName, nameFilter);
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: r0 */
    public PackageViewDescriptor mo3427r0(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        m6829L0();
        return this.f5848r.invoke(fqName);
    }

    @Override // p187U6.DeclarationDescriptorImpl
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (!m6834R0()) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        PackageFragmentProvider packageFragmentProvider = this.f5846p;
        sb.append(packageFragmentProvider != null ? packageFragmentProvider.getClass().getSimpleName() : null);
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: w */
    public <T> T mo3428w(ModuleCapability<T> capability) {
        Intrinsics.m19859f(capability, "capability");
        T t9 = (T) this.f5843m.get(capability);
        if (t9 == null) {
            return null;
        }
        return t9;
    }

    public /* synthetic */ ModuleDescriptorImpl3(Name2 name2, StorageManager storageManager, KotlinBuiltIns kotlinBuiltIns, TargetPlatform targetPlatform, Map map, Name2 name3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(name2, storageManager, kotlinBuiltIns, (i9 & 8) != 0 ? null : targetPlatform, (i9 & 16) != 0 ? Maps2.m21986h() : map, (i9 & 32) != 0 ? null : name3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl3(Name2 moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform, Map<ModuleCapability<?>, ? extends Object> capabilities, Name2 name2) {
        super(Annotations3.f5341b.m6144b(), moduleName);
        Intrinsics.m19859f(moduleName, "moduleName");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(builtIns, "builtIns");
        Intrinsics.m19859f(capabilities, "capabilities");
        this.f5840j = storageManager;
        this.f5841k = builtIns;
        this.f5842l = name2;
        if (moduleName.m23600k()) {
            this.f5843m = capabilities;
            PackageViewDescriptorFactory packageViewDescriptorFactory = (PackageViewDescriptorFactory) mo3428w(PackageViewDescriptorFactory.f5622a.m6594a());
            this.f5844n = packageViewDescriptorFactory == null ? PackageViewDescriptorFactory.b.f5625b : packageViewDescriptorFactory;
            this.f5847q = true;
            this.f5848r = storageManager.mo2308g(new b());
            this.f5849s = LazyJVM.m21605a(new a());
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
