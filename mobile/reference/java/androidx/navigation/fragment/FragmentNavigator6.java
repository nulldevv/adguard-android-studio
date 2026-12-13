package androidx.navigation.fragment;

import androidx.p562lifecycle.Observer;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavigator$sam$androidx_lifecycle_Observer$0, reason: use source file name */
/* JADX INFO: compiled from: FragmentNavigator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class FragmentNavigator6 implements Observer, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    public FragmentNavigator6(Function1 function) {
        Intrinsics3.m34267g(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p568kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.p562lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
