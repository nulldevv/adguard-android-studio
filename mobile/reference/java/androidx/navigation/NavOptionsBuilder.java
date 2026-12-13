package androidx.navigation;

import androidx.annotation.IdRes;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import p139N8.StringsJVM;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NavOptionsBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\n\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R*\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010%\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001cR\u0016\u00103\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001cR*\u0010\n\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00048F@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\b6\u0010\u0003\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+¨\u00067"}, m34209d2 = {"Landroidx/navigation/NavOptionsBuilder;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/PopUpToBuilder;", "Le7/E;", "popUpToBuilder", "popUpTo", "(ILkotlin/jvm/functions/Function1;)V", "", "route", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/AnimBuilder;", "animBuilder", "anim", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/NavOptions;", "build$navigation_common_release", "()Landroidx/navigation/NavOptions;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Landroidx/navigation/NavOptions$Builder;", "builder", "Landroidx/navigation/NavOptions$Builder;", "", "launchSingleTop", "Z", "getLaunchSingleTop", "()Z", "setLaunchSingleTop", "(Z)V", "<set-?>", "restoreState", "getRestoreState", "setRestoreState", "value", "popUpToId", "I", "getPopUpToId", "()I", "setPopUpToId$navigation_common_release", "(I)V", "popUpToRoute", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "setPopUpToRoute", "(Ljava/lang/String;)V", "inclusive", "saveState", "getPopUpTo", "setPopUpTo", "getPopUpTo$annotations", "navigation-common_release"}, m34210k = 1, m34211mv = {1, 8, 0})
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
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/navigation/PopUpToBuilder;", "Le7/E;", "invoke", "(Landroidx/navigation/PopUpToBuilder;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C36251 extends Lambda implements Function1<NavOptionsBuilder5, Unit> {
        public static final C36251 INSTANCE = new C36251();

        public C36251() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(NavOptionsBuilder5 navOptionsBuilder5) {
            Intrinsics3.m34267g(navOptionsBuilder5, "$this$null");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NavOptionsBuilder5 navOptionsBuilder5) {
            invoke2(navOptionsBuilder5);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavOptionsBuilder$popUpTo$2 */
    /* JADX INFO: compiled from: NavOptionsBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/navigation/PopUpToBuilder;", "Le7/E;", "invoke", "(Landroidx/navigation/PopUpToBuilder;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C36262 extends Lambda implements Function1<NavOptionsBuilder5, Unit> {
        public static final C36262 INSTANCE = new C36262();

        public C36262() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(NavOptionsBuilder5 navOptionsBuilder5) {
            Intrinsics3.m34267g(navOptionsBuilder5, "$this$null");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NavOptionsBuilder5 navOptionsBuilder5) {
            invoke2(navOptionsBuilder5);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void popUpTo$default(NavOptionsBuilder navOptionsBuilder, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = C36251.INSTANCE;
        }
        navOptionsBuilder.popUpTo(i10, (Function1<? super NavOptionsBuilder5, Unit>) function1);
    }

    private final void setPopUpToRoute(String str) {
        if (str != null) {
            if (!(!StringsJVM.m8997y(str))) {
                throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void anim(Function1<? super NavOptionsBuilder2, Unit> animBuilder) {
        Intrinsics3.m34267g(animBuilder, "animBuilder");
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
        Intrinsics3.m34267g(popUpToBuilder, "popUpToBuilder");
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

    public final void setPopUpTo(int i10) {
        popUpTo$default(this, i10, (Function1) null, 2, (Object) null);
    }

    public final void setPopUpToId$navigation_common_release(int i10) {
        this.popUpToId = i10;
        this.inclusive = false;
    }

    public final void setRestoreState(boolean z9) {
        this.restoreState = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void popUpTo$default(NavOptionsBuilder navOptionsBuilder, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = C36262.INSTANCE;
        }
        navOptionsBuilder.popUpTo(str, (Function1<? super NavOptionsBuilder5, Unit>) function1);
    }

    public final void popUpTo(String route, Function1<? super NavOptionsBuilder5, Unit> popUpToBuilder) {
        Intrinsics3.m34267g(route, "route");
        Intrinsics3.m34267g(popUpToBuilder, "popUpToBuilder");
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
