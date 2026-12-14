package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$e implements androidx.lifecycle.Observer, kotlin.jvm.internal.k {
    public final kotlin.jvm.functions.Function1 a;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$e(kotlin.jvm.functions.Function1 function) {
        kotlin.jvm.internal.p.g((Object) function, "function");
        this.a = function;
    }

    public final boolean equals(Object object) {
        boolean flag = object instanceof androidx.lifecycle.Observer;
        if (!flag) {
            return false;
        }
        boolean flag2 = object instanceof kotlin.jvm.internal.k;
        if (!flag2) {
            return false;
        }
        kotlin.Function function = this.getFunctionDelegate();
        kotlin.jvm.internal.k item = (kotlin.jvm.internal.k) object;
        kotlin.Function function2 = item.getFunctionDelegate();
        return kotlin.jvm.internal.p.b((Object) function, (Object) function2);
    }

    public final kotlin.Function getFunctionDelegate() {
        kotlin.jvm.functions.Function1 function1 = this.a;
        return function1;
    }

    public final int hashCode() {
        kotlin.Function function = this.getFunctionDelegate();
        return function.hashCode();
    }

    public final void onChanged(Object object) {
        kotlin.jvm.functions.Function1 function1 = this.a;
        function1.invoke(object);
    }
}
