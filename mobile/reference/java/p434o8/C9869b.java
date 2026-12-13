package p434o8;

import java.util.List;
import p009A8.KotlinType2;
import p068G7.KotlinBuiltIns;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.b */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C9869b extends AbstractC9874g<List<? extends AbstractC9874g<?>>> {

    /* JADX INFO: renamed from: b */
    public final Function1<ModuleDescriptor, KotlinType2> f38842b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9869b(List<? extends AbstractC9874g<?>> value, Function1<? super ModuleDescriptor, ? extends KotlinType2> computeType) {
        super(value);
        Intrinsics3.m34267g(value, "value");
        Intrinsics3.m34267g(computeType, "computeType");
        this.f38842b = computeType;
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        KotlinType2 kotlinType2Invoke = this.f38842b.invoke(module);
        if (!KotlinBuiltIns.m3933c0(kotlinType2Invoke) && !KotlinBuiltIns.m3949q0(kotlinType2Invoke)) {
            KotlinBuiltIns.m3924D0(kotlinType2Invoke);
        }
        return kotlinType2Invoke;
    }
}
