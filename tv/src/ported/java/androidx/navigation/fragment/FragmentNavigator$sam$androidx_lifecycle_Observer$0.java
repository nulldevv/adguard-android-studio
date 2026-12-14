package androidx.navigation.fragment;

/** FragmentNavigator.kt */
final class FragmentNavigator$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.Observer, kotlin.jvm.internal.k {
    private final kotlin.jvm.functions.Function1 function;

    public FragmentNavigator$sam$androidx_lifecycle_Observer$0(kotlin.jvm.functions.Function1 function) {
        kotlin.jvm.internal.p.f((Object) function, "function");
        this.function = function;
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
        return kotlin.jvm.internal.p.a((Object) function, (Object) function2);
    }

    public final kotlin.Function getFunctionDelegate() {
        kotlin.jvm.functions.Function1 function1 = this.function;
        return function1;
    }

    public final int hashCode() {
        kotlin.Function function = this.getFunctionDelegate();
        return function.hashCode();
    }

    public final void onChanged(Object object) {
        kotlin.jvm.functions.Function1 function1 = this.function;
        function1.invoke(object);
    }
}
