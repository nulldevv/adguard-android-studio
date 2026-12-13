package p242Y1;

import androidx.p562lifecycle.Observer;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Y1.f, reason: use source file name */
/* JADX INFO: compiled from: RoutingModeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final /* synthetic */ class RoutingModeFragment2 implements Observer, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1 f12363a;

    public RoutingModeFragment2(Function1 function) {
        Intrinsics3.m34267g(function, "function");
        this.f12363a = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p568kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.f12363a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.p562lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.f12363a.invoke(obj);
    }
}
