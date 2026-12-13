package p160R6;

import java.util.Collection;
import java.util.List;
import p133O6.KotlinBuiltIns;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.H, reason: use source file name */
/* JADX INFO: compiled from: ModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ModuleDescriptor extends DeclarationDescriptor {

    /* JADX INFO: renamed from: R6.H$a */
    /* JADX INFO: compiled from: ModuleDescriptor.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <R, D> R m5752a(ModuleDescriptor moduleDescriptor, DeclarationDescriptorVisitor<R, D> visitor, D d9) {
            Intrinsics.m19859f(visitor, "visitor");
            return visitor.mo5830l(moduleDescriptor, d9);
        }

        /* JADX INFO: renamed from: b */
        public static DeclarationDescriptor m5753b(ModuleDescriptor moduleDescriptor) {
            return null;
        }
    }

    /* JADX INFO: renamed from: K */
    boolean mo3421K(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: n */
    KotlinBuiltIns mo3424n();

    /* JADX INFO: renamed from: p0 */
    List<ModuleDescriptor> mo3425p0();

    /* JADX INFO: renamed from: q */
    Collection<FqName> mo3426q(FqName fqName, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: r0 */
    PackageViewDescriptor mo3427r0(FqName fqName);

    /* JADX INFO: renamed from: w */
    <T> T mo3428w(ModuleCapability<T> moduleCapability);
}
