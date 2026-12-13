package androidx.navigation.fragment;

import androidx.p516lifecycle.viewmodel.CreationExtras;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1, reason: use source file name */
/* JADX INFO: compiled from: FragmentNavigator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class FragmentNavigator3 extends Lambda implements Function1<CreationExtras, FragmentNavigator.ClearEntryStateViewModel> {
    public static final FragmentNavigator3 INSTANCE = new FragmentNavigator3();

    public FragmentNavigator3() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final FragmentNavigator.ClearEntryStateViewModel invoke(CreationExtras initializer) {
        Intrinsics.m19859f(initializer, "$this$initializer");
        return new FragmentNavigator.ClearEntryStateViewModel();
    }
}
