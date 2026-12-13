package p029C8;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import p068G7.DefaultBuiltIns;
import p068G7.KotlinBuiltIns;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.ModuleCapability;
import p098J7.ModuleDescriptor;
import p098J7.PackageViewDescriptor;
import p108K7.Annotations3;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.Sets2;
import p368i8.FqName;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C8.d, reason: use source file name */
/* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorModuleDescriptor implements ModuleDescriptor {

    /* JADX INFO: renamed from: e */
    public static final ErrorModuleDescriptor f870e = new ErrorModuleDescriptor();

    /* JADX INFO: renamed from: i */
    public static final Name2 f871i;

    /* JADX INFO: renamed from: j */
    public static final List<ModuleDescriptor> f872j;

    /* JADX INFO: renamed from: k */
    public static final List<ModuleDescriptor> f873k;

    /* JADX INFO: renamed from: l */
    public static final Set<ModuleDescriptor> f874l;

    /* JADX INFO: renamed from: m */
    public static final Lazy5 f875m;

    /* JADX INFO: renamed from: C8.d$a */
    /* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC10177a<DefaultBuiltIns> {

        /* JADX INFO: renamed from: e */
        public static final a f876e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DefaultBuiltIns invoke() {
            return DefaultBuiltIns.f2688h.m3898a();
        }
    }

    static {
        Name2 name2M29899m = Name2.m29899m(ErrorEntity.ERROR_MODULE.getDebugText());
        Intrinsics3.m34266f(name2M29899m, "special(...)");
        f871i = name2M29899m;
        f872j = Collections4.m28624m();
        f873k = Collections4.m28624m();
        f874l = Sets2.m28321d();
        f875m = LazyJVM.m27662b(a.f876e);
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: A */
    public <T> T mo1424A(ModuleCapability<T> capability) {
        Intrinsics3.m34267g(capability, "capability");
        return null;
    }

    /* JADX INFO: renamed from: G */
    public Name2 m1425G() {
        return f871i;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        return null;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return Annotations3.f6132a.m7218b();
    }

    @Override // p098J7.Named2
    public Name2 getName() {
        return m1425G();
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<FqName> mo1428l(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return Collections4.m28624m();
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: l0 */
    public List<ModuleDescriptor> mo1429l0() {
        return f873k;
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: n0 */
    public PackageViewDescriptor mo1430n0(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo1431o() {
        return (KotlinBuiltIns) f875m.getValue();
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> visitor, D d10) {
        Intrinsics3.m34267g(visitor, "visitor");
        return null;
    }

    @Override // p098J7.ModuleDescriptor
    /* JADX INFO: renamed from: z0 */
    public boolean mo1433z0(ModuleDescriptor targetModule) {
        Intrinsics3.m34267g(targetModule, "targetModule");
        return false;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public DeclarationDescriptor mo1426a() {
        return this;
    }
}
