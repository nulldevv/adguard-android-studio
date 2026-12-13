package p098J7;

import java.util.Collection;
import java.util.List;
import p068G7.KotlinBuiltIns;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.H, reason: use source file name */
/* JADX INFO: compiled from: ModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ModuleDescriptor extends DeclarationDescriptor {

    /* JADX INFO: renamed from: J7.H$a */
    /* JADX INFO: compiled from: ModuleDescriptor.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <R, D> R m6864a(ModuleDescriptor moduleDescriptor, DeclarationDescriptorVisitor<R, D> visitor, D d10) {
            Intrinsics3.m34267g(visitor, "visitor");
            return visitor.mo6944b(moduleDescriptor, d10);
        }

        /* JADX INFO: renamed from: b */
        public static DeclarationDescriptor m6865b(ModuleDescriptor moduleDescriptor) {
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    <T> T mo1424A(ModuleCapability<T> moduleCapability);

    /* JADX INFO: renamed from: l */
    Collection<FqName> mo1428l(FqName fqName, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: l0 */
    List<ModuleDescriptor> mo1429l0();

    /* JADX INFO: renamed from: n0 */
    PackageViewDescriptor mo1430n0(FqName fqName);

    /* JADX INFO: renamed from: o */
    KotlinBuiltIns mo1431o();

    /* JADX INFO: renamed from: z0 */
    boolean mo1433z0(ModuleDescriptor moduleDescriptor);
}
