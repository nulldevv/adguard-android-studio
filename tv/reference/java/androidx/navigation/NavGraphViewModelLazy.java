package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.ViewModel;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.net.SyslogConstants;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt, reason: use source file name */
/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aW\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\r\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0010\u001aU\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0013\u001a\u00020\u0012\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "", "navGraphId", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Lm6/g;", "navGraphViewModels", "(Landroidx/fragment/app/Fragment;ILB6/a;)Lm6/g;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "(Landroidx/fragment/app/Fragment;ILB6/a;LB6/a;)Lm6/g;", "", "navGraphRoute", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;LB6/a;)Lm6/g;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;LB6/a;LB6/a;)Lm6/g;", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "navigation-fragment_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class NavGraphViewModelLazy {

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28961 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28961(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            return NavGraphViewModelLazy.m26438navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28972 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28972(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m26438navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28983 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;
        final /* synthetic */ InterfaceC0107a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28983(InterfaceC0107a<? extends CreationExtras> interfaceC0107a, Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$extrasProducer = interfaceC0107a;
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC0107a<CreationExtras> interfaceC0107a = this.$extrasProducer;
            return (interfaceC0107a == null || (creationExtrasInvoke = interfaceC0107a.invoke()) == null) ? NavGraphViewModelLazy.m26439navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28994 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28994(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m26439navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C29005 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29005(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            return NavGraphViewModelLazy.m26440navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C29016 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29016(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m26440navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C29027 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;
        final /* synthetic */ InterfaceC0107a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C29027(InterfaceC0107a<? extends CreationExtras> interfaceC0107a, Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$extrasProducer = interfaceC0107a;
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC0107a<CreationExtras> interfaceC0107a = this.$extrasProducer;
            return (interfaceC0107a == null || (creationExtrasInvoke = interfaceC0107a.invoke()) == null) ? NavGraphViewModelLazy.m26441navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8 */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C29038 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29038(Lazy5<NavBackStackEntry> lazy5) {
            super(0);
            this.$backStackEntry$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazy.m26441navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, @IdRes int i9, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a) {
        Intrinsics.m19859f(fragment, "<this>");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy2(fragment, i9));
        NavGraphViewModelLazy6 navGraphViewModelLazy6 = new NavGraphViewModelLazy6(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C28961 c28961 = new C28961(lazy5M21605a);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C28972(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy6, c28961, interfaceC0107a);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, int i9, InterfaceC0107a interfaceC0107a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC0107a = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy2(fragment, i9));
        NavGraphViewModelLazy6 navGraphViewModelLazy6 = new NavGraphViewModelLazy6(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C28961 c28961 = new C28961(lazy5M21605a);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C28972(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy6, c28961, interfaceC0107a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-0, reason: not valid java name */
    public static final NavBackStackEntry m26438navGraphViewModels$lambda0(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-1, reason: not valid java name */
    public static final NavBackStackEntry m26439navGraphViewModels$lambda1(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-2, reason: not valid java name */
    public static final NavBackStackEntry m26440navGraphViewModels$lambda2(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-3, reason: not valid java name */
    public static final NavBackStackEntry m26441navGraphViewModels$lambda3(Lazy5<NavBackStackEntry> lazy5) {
        return lazy5.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, @IdRes int i9, InterfaceC0107a<? extends CreationExtras> interfaceC0107a, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a2) {
        Intrinsics.m19859f(fragment, "<this>");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy3(fragment, i9));
        NavGraphViewModelLazy7 navGraphViewModelLazy7 = new NavGraphViewModelLazy7(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C28983 c28983 = new C28983(interfaceC0107a, lazy5M21605a);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C28994(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy7, c28983, interfaceC0107a2);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, int i9, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC0107a = null;
        }
        if ((i10 & 4) != 0) {
            interfaceC0107a2 = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy3(fragment, i9));
        NavGraphViewModelLazy7 navGraphViewModelLazy7 = new NavGraphViewModelLazy7(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C28983 c28983 = new C28983(interfaceC0107a, lazy5M21605a);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C28994(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy7, c28983, interfaceC0107a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, String navGraphRoute, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy4(fragment, navGraphRoute));
        NavGraphViewModelLazy8 navGraphViewModelLazy8 = new NavGraphViewModelLazy8(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C29005 c29005 = new C29005(lazy5M21605a);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C29016(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy8, c29005, interfaceC0107a);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, String navGraphRoute, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            interfaceC0107a = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy4(fragment, navGraphRoute));
        NavGraphViewModelLazy8 navGraphViewModelLazy8 = new NavGraphViewModelLazy8(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C29005 c29005 = new C29005(lazy5M21605a);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C29016(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy8, c29005, interfaceC0107a);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> navGraphViewModels(Fragment fragment, String navGraphRoute, InterfaceC0107a<? extends CreationExtras> interfaceC0107a, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a2) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy5(fragment, navGraphRoute));
        NavGraphViewModelLazy9 navGraphViewModelLazy9 = new NavGraphViewModelLazy9(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C29027 c29027 = new C29027(interfaceC0107a, lazy5M21605a);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C29038(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy9, c29027, interfaceC0107a2);
    }

    public static /* synthetic */ Lazy5 navGraphViewModels$default(Fragment fragment, String navGraphRoute, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            interfaceC0107a = null;
        }
        if ((i9 & 4) != 0) {
            interfaceC0107a2 = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(navGraphRoute, "navGraphRoute");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new NavGraphViewModelLazy5(fragment, navGraphRoute));
        NavGraphViewModelLazy9 navGraphViewModelLazy9 = new NavGraphViewModelLazy9(lazy5M21605a);
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C29027 c29027 = new C29027(interfaceC0107a, lazy5M21605a);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C29038(lazy5M21605a);
        }
        return FragmentViewModelLazy.createViewModelLazy(fragment, kClassM19809b, navGraphViewModelLazy9, c29027, interfaceC0107a2);
    }
}
