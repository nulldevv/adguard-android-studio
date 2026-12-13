package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.ViewModel;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.net.SyslogConstants;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt, reason: use source file name */
/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aW\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\r\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0010\u001aU\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "", "navGraphId", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Le7/g;", "navGraphViewModels", "(Landroidx/fragment/app/Fragment;ILt7/a;)Le7/g;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "(Landroidx/fragment/app/Fragment;ILt7/a;Lt7/a;)Le7/g;", "", "navGraphRoute", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lt7/a;)Le7/g;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lt7/a;Lt7/a;)Le7/g;", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "navigation-fragment_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class NavGraphViewModelLazy {

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36171 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36171(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            return NavGraphViewModelLazy.m40913navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36182 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36182(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m40913navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36193 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;
        final /* synthetic */ InterfaceC10177a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C36193(InterfaceC10177a<? extends CreationExtras> interfaceC10177a, Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$extrasProducer = interfaceC10177a;
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC10177a<CreationExtras> interfaceC10177a = this.$extrasProducer;
            return (interfaceC10177a == null || (creationExtrasInvoke = interfaceC10177a.invoke()) == null) ? NavGraphViewModelLazy.m40914navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36204 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36204(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m40914navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36215 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36215(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            return NavGraphViewModelLazy.m40915navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36226 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36226(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m40915navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36237 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;
        final /* synthetic */ InterfaceC10177a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C36237(InterfaceC10177a<? extends CreationExtras> interfaceC10177a, Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$extrasProducer = interfaceC10177a;
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC10177a<CreationExtras> interfaceC10177a = this.$extrasProducer;
            return (interfaceC10177a == null || (creationExtrasInvoke = interfaceC10177a.invoke()) == null) ? NavGraphViewModelLazy.m40916navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C36248 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36248(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m40916navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, @IdRes int i10, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a) {
        Intrinsics3.m34267g(fragment, "<this>");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy2(fragment, i10));
        NavGraphViewModelLazy6 navGraphViewModelLazy6 = new NavGraphViewModelLazy6(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36171 c36171 = new C36171(lazy5M27662b);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C36182(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy6, c36171, interfaceC10177a);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, int i10, InterfaceC10177a interfaceC10177a, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC10177a = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy2(fragment, i10));
        NavGraphViewModelLazy6 navGraphViewModelLazy6 = new NavGraphViewModelLazy6(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36171 c36171 = new C36171(lazy5M27662b);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C36182(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy6, c36171, interfaceC10177a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-0, reason: not valid java name */
    public static final NavBackStackEntry m40913navGraphViewModels$lambda0(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-1, reason: not valid java name */
    public static final NavBackStackEntry m40914navGraphViewModels$lambda1(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-2, reason: not valid java name */
    public static final NavBackStackEntry m40915navGraphViewModels$lambda2(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-3, reason: not valid java name */
    public static final NavBackStackEntry m40916navGraphViewModels$lambda3(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, @IdRes int i10, InterfaceC10177a<? extends CreationExtras> interfaceC10177a, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a2) {
        Intrinsics3.m34267g(fragment, "<this>");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy3(fragment, i10));
        NavGraphViewModelLazy7 navGraphViewModelLazy7 = new NavGraphViewModelLazy7(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36193 c36193 = new C36193(interfaceC10177a, lazy5M27662b);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C36204(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy7, c36193, interfaceC10177a2);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, int i10, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC10177a = null;
        }
        if ((i11 & 4) != 0) {
            interfaceC10177a2 = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy3(fragment, i10));
        NavGraphViewModelLazy7 navGraphViewModelLazy7 = new NavGraphViewModelLazy7(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36193 c36193 = new C36193(interfaceC10177a, lazy5M27662b);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C36204(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy7, c36193, interfaceC10177a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, String navGraphRoute, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy4(fragment, navGraphRoute));
        NavGraphViewModelLazy8 navGraphViewModelLazy8 = new NavGraphViewModelLazy8(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36215 c36215 = new C36215(lazy5M27662b);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C36226(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy8, c36215, interfaceC10177a);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, String navGraphRoute, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC10177a = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy4(fragment, navGraphRoute));
        NavGraphViewModelLazy8 navGraphViewModelLazy8 = new NavGraphViewModelLazy8(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36215 c36215 = new C36215(lazy5M27662b);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C36226(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy8, c36215, interfaceC10177a);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, String navGraphRoute, InterfaceC10177a<? extends CreationExtras> interfaceC10177a, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a2) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy5(fragment, navGraphRoute));
        NavGraphViewModelLazy9 navGraphViewModelLazy9 = new NavGraphViewModelLazy9(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36237 c36237 = new C36237(interfaceC10177a, lazy5M27662b);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C36248(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy9, c36237, interfaceC10177a2);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, String navGraphRoute, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC10177a = null;
        }
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M27662b = LazyJVM.m27662b(new NavGraphViewModelLazy5(fragment, navGraphRoute));
        NavGraphViewModelLazy9 navGraphViewModelLazy9 = new NavGraphViewModelLazy9(lazy5M27662b);
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C36237 c36237 = new C36237(interfaceC10177a, lazy5M27662b);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C36248(lazy5M27662b);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM34216b, navGraphViewModelLazy9, c36237, interfaceC10177a2);
    }
}
