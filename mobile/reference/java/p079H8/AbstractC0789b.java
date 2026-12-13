package p079H8;

import java.util.List;
import p098J7.FunctionDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.b */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0789b {
    /* JADX INFO: renamed from: a */
    public final AbstractC0794g m4466a(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        for (C0795h c0795h : mo4467b()) {
            if (c0795h.m4478b(functionDescriptor)) {
                return c0795h.m4477a(functionDescriptor);
            }
        }
        return AbstractC0794g.a.f3287b;
    }

    /* JADX INFO: renamed from: b */
    public abstract List<C0795h> mo4467b();
}
