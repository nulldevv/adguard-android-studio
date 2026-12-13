package p118L7;

import p098J7.ClassDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L7.c, reason: use source file name */
/* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PlatformDependentDeclarationFilter {

    /* JADX INFO: renamed from: L7.c$a */
    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class a implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a */
        public static final a f6686a = new a();

        @Override // p118L7.PlatformDependentDeclarationFilter
        /* JADX INFO: renamed from: d */
        public boolean mo6436d(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: renamed from: L7.c$b */
    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class b implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a */
        public static final b f6687a = new b();

        @Override // p118L7.PlatformDependentDeclarationFilter
        /* JADX INFO: renamed from: d */
        public boolean mo6436d(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().mo7215E0(PlatformDependentDeclarationFilter2.m7726a());
        }
    }

    /* JADX INFO: renamed from: d */
    boolean mo6436d(ClassDescriptor classDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor);
}
