package androidx.navigation;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.NavController$clearBackStackInternal$restored$1, reason: use source file name */
/* JADX INFO: compiled from: NavController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/navigation/NavOptionsBuilder;", "Le7/E;", "invoke", "(Landroidx/navigation/NavOptionsBuilder;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
public final class NavController4 extends Lambda implements Function1<NavOptionsBuilder, Unit> {
    public static final NavController4 INSTANCE = new NavController4();

    public NavController4() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NavOptionsBuilder navOptionsBuilder) {
        invoke2(navOptionsBuilder);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NavOptionsBuilder navOptions) {
        Intrinsics3.m34267g(navOptions, "$this$navOptions");
        navOptions.setRestoreState(true);
    }
}
