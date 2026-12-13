package p143P7;

import java.util.Collection;
import java.util.List;
import p160R6.FunctionDescriptor;
import p160R6.ValueParameterDescriptor;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.m */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1189m implements InterfaceC1182f {

    /* JADX INFO: renamed from: a */
    public static final C1189m f4503a = new C1189m();

    /* JADX INFO: renamed from: b */
    public static final String f4504b = "should not have varargs or parameters with default values";

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: a */
    public boolean mo5270a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        List<ValueParameterDescriptor> listMo3437i = functionDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        if ((listMo3437i instanceof Collection) && listMo3437i.isEmpty()) {
            return true;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : listMo3437i) {
            Intrinsics.m19856c(valueParameterDescriptor);
            if (DescriptorUtils2.m26255c(valueParameterDescriptor) || valueParameterDescriptor.mo5815g0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: b */
    public String mo5271b(FunctionDescriptor functionDescriptor) {
        return InterfaceC1182f.a.m5272a(this, functionDescriptor);
    }

    @Override // p143P7.InterfaceC1182f
    public String getDescription() {
        return f4504b;
    }
}
