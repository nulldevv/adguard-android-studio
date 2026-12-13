package androidx.navigation;

import androidx.annotation.IdRes;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import p197V7.StringsJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NavOptionsBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\n\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R*\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010%\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001cR\u0016\u00103\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001cR*\u0010\n\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00048F@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\b6\u0010\u0003\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+¨\u00067"}, m19802d2 = {"Landroidx/navigation/NavOptionsBuilder;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/PopUpToBuilder;", "Lm6/E;", "popUpToBuilder", "popUpTo", "(ILkotlin/jvm/functions/Function1;)V", "", "route", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/AnimBuilder;", "animBuilder", "anim", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/NavOptions;", "build$navigation_common_release", "()Landroidx/navigation/NavOptions;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Landroidx/navigation/NavOptions$Builder;", "builder", "Landroidx/navigation/NavOptions$Builder;", "", "launchSingleTop", "Z", "getLaunchSingleTop", "()Z", "setLaunchSingleTop", "(Z)V", "<set-?>", "restoreState", "getRestoreState", "setRestoreState", "value", "popUpToId", "I", "getPopUpToId", "()I", "setPopUpToId$navigation_common_release", "(I)V", "popUpToRoute", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "setPopUpToRoute", "(Ljava/lang/String;)V", "inclusive", "saveState", "getPopUpTo", "setPopUpTo", "getPopUpTo$annotations", "navigation-common_release"}, m19803k = 1, m19804mv = {1, 8, 0})
@NavOptionsBuilder4
public final class NavOptionsBuilder {
    private boolean inclusive;
    private boolean launchSingleTop;
    private String popUpToRoute;
    private boolean restoreState;
    private boolean saveState;
    private final NavOptions.Builder builder = new NavOptions.Builder();

    @IdRes
    private int popUpToId = -1;

    /* JADX INFO: renamed from: androidx.navigation.NavOptionsBuilder$popUpTo$1 */
    /* JADX INFO: compiled from: NavOptionsBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/navigation/PopUpToBuilder;", "Lm6/E;", "invoke", "(Landroidx/navigation/PopUpToBuilder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C29041 extends Lambda implements Function1<NavOptionsBuilder5, Unit> {
        public static final C29041 INSTANCE = new C29041();

        public C29041() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(NavOptionsBuilder5 navOptionsBuilder5) {
            Intrinsics.m19859f(navOptionsBuilder5, "$this$null");
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NavOptionsBuilder5 navOptionsBuilder5) {
            invoke2(navOptionsBuilder5);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavOptionsBuilder$popUpTo$2 */
    /* JADX INFO: compiled from: NavOptionsBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/navigation/PopUpToBuilder;", "Lm6/E;", "invoke", "(Landroidx/navigation/PopUpToBuilder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C29052 extends Lambda implements Function1<NavOptionsBuilder5, Unit> {
        public static final C29052 INSTANCE = new C29052();

        public C29052() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(NavOptionsBuilder5 navOptionsBuilder5) {
            Intrinsics.m19859f(navOptionsBuilder5, "$this$null");
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NavOptionsBuilder5 navOptionsBuilder5) {
            invoke2(navOptionsBuilder5);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void popUpTo$default(NavOptionsBuilder navOptionsBuilder, int i9, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = C29041.INSTANCE;
        }
        navOptionsBuilder.popUpTo(i9, (Function1<? super NavOptionsBuilder5, Unit>) function1);
    }

    private final void setPopUpToRoute(String str) {
        if (str != null) {
            if (!(!StringsJVM.m7143y(str))) {
                throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void anim(Function1<? super NavOptionsBuilder2, Unit> animBuilder) {
        Intrinsics.m19859f(animBuilder, "animBuilder");
        NavOptionsBuilder2 navOptionsBuilder2 = new NavOptionsBuilder2();
        animBuilder.invoke(navOptionsBuilder2);
        this.builder.setEnterAnim(navOptionsBuilder2.getEnter()).setExitAnim(navOptionsBuilder2.getExit()).setPopEnterAnim(navOptionsBuilder2.getPopEnter()).setPopExitAnim(navOptionsBuilder2.getPopExit());
    }

    public final NavOptions build$navigation_common_release() {
        NavOptions.Builder builder = this.builder;
        builder.setLaunchSingleTop(this.launchSingleTop);
        builder.setRestoreState(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            builder.setPopUpTo(str, this.inclusive, this.saveState);
        } else {
            builder.setPopUpTo(this.popUpToId, this.inclusive, this.saveState);
        }
        return builder.build();
    }

    public final boolean getLaunchSingleTop() {
        return this.launchSingleTop;
    }

    /* JADX INFO: renamed from: getPopUpTo, reason: from getter */
    public final int getPopUpToId() {
        return this.popUpToId;
    }

    public final int getPopUpToId() {
        return this.popUpToId;
    }

    public final String getPopUpToRoute() {
        return this.popUpToRoute;
    }

    public final boolean getRestoreState() {
        return this.restoreState;
    }

    public final void popUpTo(@IdRes int id, Function1<? super NavOptionsBuilder5, Unit> popUpToBuilder) {
        Intrinsics.m19859f(popUpToBuilder, "popUpToBuilder");
        setPopUpToId$navigation_common_release(id);
        setPopUpToRoute(null);
        NavOptionsBuilder5 navOptionsBuilder5 = new NavOptionsBuilder5();
        popUpToBuilder.invoke(navOptionsBuilder5);
        this.inclusive = navOptionsBuilder5.getInclusive();
        this.saveState = navOptionsBuilder5.getSaveState();
    }

    public final void setLaunchSingleTop(boolean z9) {
        this.launchSingleTop = z9;
    }

    public final void setPopUpTo(int i9) {
        popUpTo$default(this, i9, (Function1) null, 2, (Object) null);
    }

    public final void setPopUpToId$navigation_common_release(int i9) {
        this.popUpToId = i9;
        this.inclusive = false;
    }

    public final void setRestoreState(boolean z9) {
        this.restoreState = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void popUpTo$default(NavOptionsBuilder navOptionsBuilder, String str, Function1 function1, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            function1 = C29052.INSTANCE;
        }
        navOptionsBuilder.popUpTo(str, (Function1<? super NavOptionsBuilder5, Unit>) function1);
    }

    public final void popUpTo(String route, Function1<? super NavOptionsBuilder5, Unit> popUpToBuilder) {
        Intrinsics.m19859f(route, "route");
        Intrinsics.m19859f(popUpToBuilder, "popUpToBuilder");
        setPopUpToRoute(route);
        setPopUpToId$navigation_common_release(-1);
        NavOptionsBuilder5 navOptionsBuilder5 = new NavOptionsBuilder5();
        popUpToBuilder.invoke(navOptionsBuilder5);
        this.inclusive = navOptionsBuilder5.getInclusive();
        this.saveState = navOptionsBuilder5.getSaveState();
    }

    public static /* synthetic */ void getPopUpTo$annotations() {
    }
}
