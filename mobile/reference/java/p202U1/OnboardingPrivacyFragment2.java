package p202U1;

import androidx.p562lifecycle.Observer;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U1.i, reason: use source file name */
/* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final /* synthetic */ class OnboardingPrivacyFragment2 implements Observer, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1 f10294a;

    public OnboardingPrivacyFragment2(Function1 function) {
        Intrinsics3.m34267g(function, "function");
        this.f10294a = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p568kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.f10294a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.p562lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.f10294a.invoke(obj);
    }
}
