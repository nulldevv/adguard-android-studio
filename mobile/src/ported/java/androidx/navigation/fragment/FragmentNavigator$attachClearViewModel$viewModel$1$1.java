package androidx.navigation.fragment;

/** FragmentNavigator.kt */
final class FragmentNavigator$attachClearViewModel$viewModel$1$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1 INSTANCE;

    static {
        androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1 item = new androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1();
        INSTANCE = item;
    }

    public FragmentNavigator$attachClearViewModel$viewModel$1$1() {
        super(1);
    }

    public final androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel invoke(androidx.lifecycle.viewmodel.CreationExtras creationExtras) {
        kotlin.jvm.internal.p.g((Object) creationExtras, "$this$initializer");
        return new androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel();
    }

    public Object invoke(Object object) {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = (androidx.lifecycle.viewmodel.CreationExtras) object;
        androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel clearEntryStateViewModel = this.invoke(creationExtras);
        return clearEntryStateViewModel;
    }
}
