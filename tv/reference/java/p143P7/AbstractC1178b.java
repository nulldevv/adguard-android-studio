package p143P7;

import java.util.List;
import p160R6.FunctionDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.b */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1178b {
    /* JADX INFO: renamed from: a */
    public final AbstractC1183g m5263a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        for (C1184h c1184h : mo5264b()) {
            if (c1184h.m5275b(functionDescriptor)) {
                return c1184h.m5274a(functionDescriptor);
            }
        }
        return AbstractC1183g.a.f4485b;
    }

    /* JADX INFO: renamed from: b */
    public abstract List<C1184h> mo5264b();
}
