package p079H8;

import java.util.Collection;
import java.util.List;
import p098J7.FunctionDescriptor;
import p098J7.ValueParameterDescriptor;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.m */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0800m implements InterfaceC0793f {

    /* JADX INFO: renamed from: a */
    public static final C0800m f3305a = new C0800m();

    /* JADX INFO: renamed from: b */
    public static final String f3306b = "should not have varargs or parameters with default values";

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: a */
    public String mo4473a(FunctionDescriptor functionDescriptor) {
        return InterfaceC0793f.a.m4475a(this, functionDescriptor);
    }

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: b */
    public boolean mo4474b(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        List<ValueParameterDescriptor> listMo1444i = functionDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        if ((listMo1444i instanceof Collection) && listMo1444i.isEmpty()) {
            return true;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : listMo1444i) {
            Intrinsics3.m34264d(valueParameterDescriptor);
            if (DescriptorUtils2.m37630c(valueParameterDescriptor) || valueParameterDescriptor.mo6935d0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p079H8.InterfaceC0793f
    public String getDescription() {
        return f3306b;
    }
}
