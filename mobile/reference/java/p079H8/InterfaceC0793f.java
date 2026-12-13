package p079H8;

import p098J7.FunctionDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.f */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0793f {

    /* JADX INFO: renamed from: H8.f$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m4475a(InterfaceC0793f interfaceC0793f, FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            if (interfaceC0793f.mo4474b(functionDescriptor)) {
                return null;
            }
            return interfaceC0793f.getDescription();
        }
    }

    /* JADX INFO: renamed from: a */
    String mo4473a(FunctionDescriptor functionDescriptor);

    /* JADX INFO: renamed from: b */
    boolean mo4474b(FunctionDescriptor functionDescriptor);

    String getDescription();
}
