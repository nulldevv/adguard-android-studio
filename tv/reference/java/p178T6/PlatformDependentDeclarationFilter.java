package p178T6;

import p160R6.ClassDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T6.c, reason: use source file name */
/* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PlatformDependentDeclarationFilter {

    /* JADX INFO: renamed from: T6.c$a */
    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class a implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a */
        public static final a f5511a = new a();

        @Override // p178T6.PlatformDependentDeclarationFilter
        /* JADX INFO: renamed from: c */
        public boolean mo5586c(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: renamed from: T6.c$b */
    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class b implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a */
        public static final b f5512a = new b();

        @Override // p178T6.PlatformDependentDeclarationFilter
        /* JADX INFO: renamed from: c */
        public boolean mo5586c(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().mo1765T(PlatformDependentDeclarationFilter2.m6383a());
        }
    }

    /* JADX INFO: renamed from: c */
    boolean mo5586c(ClassDescriptor classDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor);
}
