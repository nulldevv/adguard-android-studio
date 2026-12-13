package p143P7;

import p160R6.FunctionDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.f */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1182f {

    /* JADX INFO: renamed from: P7.f$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m5272a(InterfaceC1182f interfaceC1182f, FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            if (interfaceC1182f.mo5270a(functionDescriptor)) {
                return null;
            }
            return interfaceC1182f.getDescription();
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo5270a(FunctionDescriptor functionDescriptor);

    /* JADX INFO: renamed from: b */
    String mo5271b(FunctionDescriptor functionDescriptor);

    String getDescription();
}
