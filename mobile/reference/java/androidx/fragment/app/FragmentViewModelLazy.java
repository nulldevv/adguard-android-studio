package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.ViewModel;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.net.SyslogConstants;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt, reason: use source file name */
/* JADX INFO: compiled from: FragmentViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aK\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u000e\b\n\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u000e\b\n\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\r\u001a;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\n\u001aQ\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aa\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0014\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018²\u0006\u0018\u0010\u0017\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0017\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelStoreOwner;", "ownerProducer", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Le7/g;", "viewModels", "(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;)Le7/g;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;Lt7/a;)Le7/g;", "activityViewModels", "(Landroidx/fragment/app/Fragment;Lt7/a;)Le7/g;", "Lkotlin/reflect/KClass;", "viewModelClass", "Landroidx/lifecycle/ViewModelStore;", "storeProducer", "createViewModelLazy", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;)Le7/g;", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;", "owner", "fragment-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class FragmentViewModelLazy {

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34881 extends Lambda implements InterfaceC10177a<ViewModelStore> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34881(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34892 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34892(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34903 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34903(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            Intrinsics3.m34266f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34914 extends Lambda implements InterfaceC10177a<ViewModelStore> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34914(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34925 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ InterfaceC10177a<CreationExtras> $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C34925(InterfaceC10177a<? extends CreationExtras> interfaceC10177a, Fragment fragment) {
            super(0);
            this.$extrasProducer = interfaceC10177a;
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC10177a<CreationExtras> interfaceC10177a = this.$extrasProducer;
            if (interfaceC10177a != null && (creationExtrasInvoke = interfaceC10177a.invoke()) != null) {
                return creationExtrasInvoke;
            }
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34936 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34936(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            Intrinsics3.m34266f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$1 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class C34941 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Fragment $this_createViewModelLazy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34941(Fragment fragment) {
            super(0);
            this.$this_createViewModelLazy = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_createViewModelLazy.getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$2 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class C34952 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Fragment $this_createViewModelLazy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34952(Fragment fragment) {
            super(0);
            this.$this_createViewModelLazy = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_createViewModelLazy.getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$1 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34961 extends Lambda implements InterfaceC10177a<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C34961(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34972 extends Lambda implements InterfaceC10177a<ViewModelStore> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C34972(Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40905viewModels$lambda0(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34983 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C34983(Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ViewModelStoreOwner viewModelStoreOwnerM40905viewModels$lambda0 = FragmentViewModelLazy.m40905viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40905viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40905viewModels$lambda0 : null;
            return (hasDefaultViewModelProviderFactory == null || (defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras()) == null) ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C34994 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C34994(Fragment fragment, Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM40905viewModels$lambda0 = FragmentViewModelLazy.m40905viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40905viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40905viewModels$lambda0 : null;
            if (hasDefaultViewModelProviderFactory != null && (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            ViewModelProvider.Factory defaultViewModelProviderFactory2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
            Intrinsics3.m34266f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$5 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C35005 extends Lambda implements InterfaceC10177a<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35005(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C35016 extends Lambda implements InterfaceC10177a<ViewModelStore> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C35016(Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C35027 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ InterfaceC10177a<CreationExtras> $extrasProducer;
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C35027(InterfaceC10177a<? extends CreationExtras> interfaceC10177a, Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$extrasProducer = interfaceC10177a;
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC10177a<CreationExtras> interfaceC10177a = this.$extrasProducer;
            if (interfaceC10177a != null && (creationExtrasInvoke = interfaceC10177a.invoke()) != null) {
                return creationExtrasInvoke;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C35038 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C35038(Fragment fragment, Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory != null && (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            ViewModelProvider.Factory defaultViewModelProviderFactory2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
            Intrinsics3.m34266f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> activityViewModels(Fragment fragment, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C34881 c34881 = new C34881(fragment);
        C34892 c34892 = new C34892(fragment);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C34903(fragment);
        }
        return createViewModelLazy(fragment, kClassM34216b, c34881, c34892, interfaceC10177a);
    }

    public static /* synthetic */ Lazy5 activityViewModels$default(Fragment fragment, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC10177a = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C34881 c34881 = new C34881(fragment);
        C34892 c34892 = new C34892(fragment);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C34903(fragment);
        }
        return createViewModelLazy(fragment, kClassM34216b, c34881, c34892, interfaceC10177a);
    }

    @MainThread
    public static final /* synthetic */ Lazy5 createViewModelLazy(Fragment fragment, KClass viewModelClass, InterfaceC10177a storeProducer, InterfaceC10177a interfaceC10177a) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(viewModelClass, "viewModelClass");
        Intrinsics3.m34267g(storeProducer, "storeProducer");
        return createViewModelLazy(fragment, viewModelClass, storeProducer, new C34941(fragment), interfaceC10177a);
    }

    public static /* synthetic */ Lazy5 createViewModelLazy$default(Fragment fragment, KClass kClass, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = null;
        }
        return createViewModelLazy(fragment, kClass, interfaceC10177a, interfaceC10177a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(Fragment fragment, InterfaceC10177a<? extends ViewModelStoreOwner> ownerProducer, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(ownerProducer, "ownerProducer");
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new FragmentViewModelLazy3(ownerProducer));
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C34972 c34972 = new C34972(lazy5M27661a);
        C34983 c34983 = new C34983(lazy5M27661a);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C34994(fragment, lazy5M27661a);
        }
        return createViewModelLazy(fragment, kClassM34216b, c34972, c34983, interfaceC10177a);
    }

    public static /* synthetic */ Lazy5 viewModels$default(Fragment fragment, InterfaceC10177a ownerProducer, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ownerProducer = new C34961(fragment);
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(ownerProducer, "ownerProducer");
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new FragmentViewModelLazy3(ownerProducer));
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C34972 c34972 = new C34972(lazy5M27661a);
        C34983 c34983 = new C34983(lazy5M27661a);
        if (interfaceC10177a == null) {
            interfaceC10177a = new C34994(fragment, lazy5M27661a);
        }
        return createViewModelLazy(fragment, kClassM34216b, c34972, c34983, interfaceC10177a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-0, reason: not valid java name */
    public static final ViewModelStoreOwner m40905viewModels$lambda0(Lazy5<? extends ViewModelStoreOwner> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-1, reason: not valid java name */
    public static final ViewModelStoreOwner m40906viewModels$lambda1(Lazy5<? extends ViewModelStoreOwner> lazy5) {
        return lazy5.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> activityViewModels(Fragment fragment, InterfaceC10177a<? extends CreationExtras> interfaceC10177a, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a2) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C34914 c34914 = new C34914(fragment);
        C34925 c34925 = new C34925(interfaceC10177a, fragment);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C34936(fragment);
        }
        return createViewModelLazy(fragment, kClassM34216b, c34914, c34925, interfaceC10177a2);
    }

    @MainThread
    public static final <VM extends ViewModel> Lazy5<VM> createViewModelLazy(Fragment fragment, KClass<VM> viewModelClass, InterfaceC10177a<? extends ViewModelStore> storeProducer, InterfaceC10177a<? extends CreationExtras> extrasProducer, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(viewModelClass, "viewModelClass");
        Intrinsics3.m34267g(storeProducer, "storeProducer");
        Intrinsics3.m34267g(extrasProducer, "extrasProducer");
        if (interfaceC10177a == null) {
            interfaceC10177a = new FragmentViewModelLazy2(fragment);
        }
        return new ViewModelLazy(viewModelClass, storeProducer, interfaceC10177a, extrasProducer);
    }

    public static /* synthetic */ Lazy5 createViewModelLazy$default(Fragment fragment, KClass kClass, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, InterfaceC10177a interfaceC10177a3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = new C34952(fragment);
        }
        if ((i10 & 8) != 0) {
            interfaceC10177a3 = null;
        }
        return createViewModelLazy(fragment, kClass, interfaceC10177a, interfaceC10177a2, interfaceC10177a3);
    }

    public static /* synthetic */ Lazy5 activityViewModels$default(Fragment fragment, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC10177a = null;
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a2 = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C34914 c34914 = new C34914(fragment);
        C34925 c34925 = new C34925(interfaceC10177a, fragment);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C34936(fragment);
        }
        return createViewModelLazy(fragment, kClassM34216b, c34914, c34925, interfaceC10177a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(Fragment fragment, InterfaceC10177a<? extends ViewModelStoreOwner> ownerProducer, InterfaceC10177a<? extends CreationExtras> interfaceC10177a, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a2) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(ownerProducer, "ownerProducer");
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new FragmentViewModelLazy4(ownerProducer));
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C35016 c35016 = new C35016(lazy5M27661a);
        C35027 c35027 = new C35027(interfaceC10177a, lazy5M27661a);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C35038(fragment, lazy5M27661a);
        }
        return createViewModelLazy(fragment, kClassM34216b, c35016, c35027, interfaceC10177a2);
    }

    public static /* synthetic */ Lazy5 viewModels$default(Fragment fragment, InterfaceC10177a ownerProducer, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ownerProducer = new C35005(fragment);
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a = null;
        }
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = null;
        }
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(ownerProducer, "ownerProducer");
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new FragmentViewModelLazy4(ownerProducer));
        Intrinsics3.m34273m(4, "VM");
        KClass kClassM34216b = Reflection.m34216b(ViewModel.class);
        C35016 c35016 = new C35016(lazy5M27661a);
        C35027 c35027 = new C35027(interfaceC10177a, lazy5M27661a);
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new C35038(fragment, lazy5M27661a);
        }
        return createViewModelLazy(fragment, kClassM34216b, c35016, c35027, interfaceC10177a2);
    }
}
