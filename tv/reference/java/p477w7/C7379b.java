package p477w7;

import java.util.List;
import p080I7.KotlinType2;
import p133O6.KotlinBuiltIns;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.b */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C7379b extends AbstractC7384g<List<? extends AbstractC7384g<?>>> {

    /* JADX INFO: renamed from: b */
    public final Function1<ModuleDescriptor, KotlinType2> f21290b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7379b(List<? extends AbstractC7384g<?>> value, Function1<? super ModuleDescriptor, ? extends KotlinType2> computeType) {
        super(value);
        Intrinsics.m19859f(value, "value");
        Intrinsics.m19859f(computeType, "computeType");
        this.f21290b = computeType;
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType2 kotlinType2Invoke = this.f21290b.invoke(module);
        if (!KotlinBuiltIns.m4874c0(kotlinType2Invoke) && !KotlinBuiltIns.m4890q0(kotlinType2Invoke)) {
            KotlinBuiltIns.m4865D0(kotlinType2Invoke);
        }
        return kotlinType2Invoke;
    }
}
