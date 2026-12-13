package p098K7;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p133O6.DefaultBuiltIns;
import p133O6.KotlinBuiltIns;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.ModuleCapability;
import p160R6.ModuleDescriptor;
import p160R6.PackageViewDescriptor;
import p169S6.Annotations3;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.Sets2;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K7.d, reason: use source file name */
/* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorModuleDescriptor implements ModuleDescriptor {

    /* JADX INFO: renamed from: e */
    public static final ErrorModuleDescriptor f2783e = new ErrorModuleDescriptor();

    /* JADX INFO: renamed from: i */
    public static final Name2 f2784i;

    /* JADX INFO: renamed from: j */
    public static final List<ModuleDescriptor> f2785j;

    /* JADX INFO: renamed from: k */
    public static final List<ModuleDescriptor> f2786k;

    /* JADX INFO: renamed from: l */
    public static final Set<ModuleDescriptor> f2787l;

    /* JADX INFO: renamed from: m */
    public static final Lazy5 f2788m;

    /* JADX INFO: renamed from: K7.d$a */
    /* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC0107a<DefaultBuiltIns> {

        /* JADX INFO: renamed from: e */
        public static final a f2789e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DefaultBuiltIns invoke() {
            return DefaultBuiltIns.f4022h.m4839a();
        }
    }

    static {
        Name2 name2M23596m = Name2.m23596m(ErrorEntity.ERROR_MODULE.getDebugText());
        Intrinsics.m19858e(name2M23596m, "special(...)");
        f2784i = name2M23596m;
        f2785j = Collections5.m22325m();
        f2786k = Collections5.m22325m();
        f2787l = Sets2.m22029d();
        f2788m = LazyJVM.m21605a(a.f2789e);
    }

    /* JADX INFO: renamed from: E */
    public Name2 m3420E() {
        return f2784i;
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: K */
    public boolean mo3421K(ModuleDescriptor targetModule) {
        Intrinsics.m19859f(targetModule, "targetModule");
        return false;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> visitor, D d9) {
        Intrinsics.m19859f(visitor, "visitor");
        return null;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        return null;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return Annotations3.f5341b.m6144b();
    }

    @Override // p160R6.Named2
    public Name2 getName() {
        return m3420E();
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo3424n() {
        return (KotlinBuiltIns) f2788m.getValue();
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: p0 */
    public List<ModuleDescriptor> mo3425p0() {
        return f2786k;
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: q */
    public Collection<FqName> mo3426q(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return Collections5.m22325m();
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: r0 */
    public PackageViewDescriptor mo3427r0(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p160R6.ModuleDescriptor
    /* JADX INFO: renamed from: w */
    public <T> T mo3428w(ModuleCapability<T> capability) {
        Intrinsics.m19859f(capability, "capability");
        return null;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public DeclarationDescriptor mo3423a() {
        return this;
    }
}
