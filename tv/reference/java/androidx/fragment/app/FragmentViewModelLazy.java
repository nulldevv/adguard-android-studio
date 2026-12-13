package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.ViewModel;
import androidx.p516lifecycle.ViewModelLazy;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.net.SyslogConstants;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt, reason: use source file name */
/* JADX INFO: compiled from: FragmentViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aK\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u000e\b\n\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u000e\b\n\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\r\u001a;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\n\u001aQ\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aa\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0014\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018²\u0006\u0018\u0010\u0017\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0017\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelStoreOwner;", "ownerProducer", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Lm6/g;", "viewModels", "(Landroidx/fragment/app/Fragment;LB6/a;LB6/a;)Lm6/g;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "(Landroidx/fragment/app/Fragment;LB6/a;LB6/a;LB6/a;)Lm6/g;", "activityViewModels", "(Landroidx/fragment/app/Fragment;LB6/a;)Lm6/g;", "Lkotlin/reflect/KClass;", "viewModelClass", "Landroidx/lifecycle/ViewModelStore;", "storeProducer", "createViewModelLazy", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;LB6/a;LB6/a;)Lm6/g;", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;)Lm6/g;", "owner", "fragment-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class FragmentViewModelLazy {

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27671 extends Lambda implements InterfaceC0107a<ViewModelStore> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27671(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            Intrinsics.m19858e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27682 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27682(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics.m19858e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27693 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27693(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            Intrinsics.m19858e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27704 extends Lambda implements InterfaceC0107a<ViewModelStore> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27704(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            Intrinsics.m19858e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27715 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ InterfaceC0107a<CreationExtras> $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27715(InterfaceC0107a<? extends CreationExtras> interfaceC0107a, Fragment fragment) {
            super(0);
            this.$extrasProducer = interfaceC0107a;
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC0107a<CreationExtras> interfaceC0107a = this.$extrasProducer;
            if (interfaceC0107a != null && (creationExtrasInvoke = interfaceC0107a.invoke()) != null) {
                return creationExtrasInvoke;
            }
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics.m19858e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27726 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27726(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            Intrinsics.m19858e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$1 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class C27731 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Fragment $this_createViewModelLazy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27731(Fragment fragment) {
            super(0);
            this.$this_createViewModelLazy = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_createViewModelLazy.getDefaultViewModelCreationExtras();
            Intrinsics.m19858e(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$2 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class C27742 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Fragment $this_createViewModelLazy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27742(Fragment fragment) {
            super(0);
            this.$this_createViewModelLazy = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_createViewModelLazy.getDefaultViewModelCreationExtras();
            Intrinsics.m19858e(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$1 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27751 extends Lambda implements InterfaceC0107a<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27751(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27762 extends Lambda implements InterfaceC0107a<ViewModelStore> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27762(Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26430viewModels$lambda0(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27773 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27773(Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ViewModelStoreOwner viewModelStoreOwnerM26430viewModels$lambda0 = FragmentViewModelLazy.m26430viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26430viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26430viewModels$lambda0 : null;
            return (hasDefaultViewModelProviderFactory == null || (defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras()) == null) ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27784 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27784(Fragment fragment, Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM26430viewModels$lambda0 = FragmentViewModelLazy.m26430viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26430viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26430viewModels$lambda0 : null;
            if (hasDefaultViewModelProviderFactory != null && (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            ViewModelProvider.Factory defaultViewModelProviderFactory2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
            Intrinsics.m19858e(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$5 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27795 extends Lambda implements InterfaceC0107a<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27795(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27806 extends Lambda implements InterfaceC0107a<ViewModelStore> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27806(Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27817 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ InterfaceC0107a<CreationExtras> $extrasProducer;
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27817(InterfaceC0107a<? extends CreationExtras> interfaceC0107a, Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$extrasProducer = interfaceC0107a;
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC0107a<CreationExtras> interfaceC0107a = this.$extrasProducer;
            if (interfaceC0107a != null && (creationExtrasInvoke = interfaceC0107a.invoke()) != null) {
                return creationExtrasInvoke;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C27828 extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {
        final /* synthetic */ Lazy5<ViewModelStoreOwner> $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27828(Fragment fragment, Lazy5<? extends ViewModelStoreOwner> lazy5) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory != null && (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            ViewModelProvider.Factory defaultViewModelProviderFactory2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
            Intrinsics.m19858e(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> activityViewModels(Fragment fragment, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27671 c27671 = new C27671(fragment);
        C27682 c27682 = new C27682(fragment);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C27693(fragment);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27671, c27682, interfaceC0107a);
    }

    public static /* synthetic */ Lazy5 activityViewModels$default(Fragment fragment, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC0107a = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27671 c27671 = new C27671(fragment);
        C27682 c27682 = new C27682(fragment);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C27693(fragment);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27671, c27682, interfaceC0107a);
    }

    @MainThread
    public static final /* synthetic */ Lazy5 createViewModelLazy(Fragment fragment, KClass viewModelClass, InterfaceC0107a storeProducer, InterfaceC0107a interfaceC0107a) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(viewModelClass, "viewModelClass");
        Intrinsics.m19859f(storeProducer, "storeProducer");
        return createViewModelLazy(fragment, viewModelClass, storeProducer, new C27731(fragment), interfaceC0107a);
    }

    public static /* synthetic */ Lazy5 createViewModelLazy$default(Fragment fragment, KClass kClass, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            interfaceC0107a2 = null;
        }
        return createViewModelLazy(fragment, kClass, interfaceC0107a, interfaceC0107a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(Fragment fragment, InterfaceC0107a<? extends ViewModelStoreOwner> ownerProducer, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(ownerProducer, "ownerProducer");
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new FragmentViewModelLazy3(ownerProducer));
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27762 c27762 = new C27762(lazy5M21606b);
        C27773 c27773 = new C27773(lazy5M21606b);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C27784(fragment, lazy5M21606b);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27762, c27773, interfaceC0107a);
    }

    public static /* synthetic */ Lazy5 viewModels$default(Fragment fragment, InterfaceC0107a ownerProducer, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            ownerProducer = new C27751(fragment);
        }
        if ((i9 & 2) != 0) {
            interfaceC0107a = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(ownerProducer, "ownerProducer");
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new FragmentViewModelLazy3(ownerProducer));
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27762 c27762 = new C27762(lazy5M21606b);
        C27773 c27773 = new C27773(lazy5M21606b);
        if (interfaceC0107a == null) {
            interfaceC0107a = new C27784(fragment, lazy5M21606b);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27762, c27773, interfaceC0107a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-0, reason: not valid java name */
    public static final ViewModelStoreOwner m26430viewModels$lambda0(Lazy5<? extends ViewModelStoreOwner> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-1, reason: not valid java name */
    public static final ViewModelStoreOwner m26431viewModels$lambda1(Lazy5<? extends ViewModelStoreOwner> lazy5) {
        return lazy5.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> activityViewModels(Fragment fragment, InterfaceC0107a<? extends CreationExtras> interfaceC0107a, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a2) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27704 c27704 = new C27704(fragment);
        C27715 c27715 = new C27715(interfaceC0107a, fragment);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C27726(fragment);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27704, c27715, interfaceC0107a2);
    }

    @MainThread
    public static final <VM extends ViewModel> Lazy5<VM> createViewModelLazy(Fragment fragment, KClass<VM> viewModelClass, InterfaceC0107a<? extends ViewModelStore> storeProducer, InterfaceC0107a<? extends CreationExtras> extrasProducer, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(viewModelClass, "viewModelClass");
        Intrinsics.m19859f(storeProducer, "storeProducer");
        Intrinsics.m19859f(extrasProducer, "extrasProducer");
        if (interfaceC0107a == null) {
            interfaceC0107a = new FragmentViewModelLazy2(fragment);
        }
        return new ViewModelLazy(viewModelClass, storeProducer, interfaceC0107a, extrasProducer);
    }

    public static /* synthetic */ Lazy5 createViewModelLazy$default(Fragment fragment, KClass kClass, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, InterfaceC0107a interfaceC0107a3, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            interfaceC0107a2 = new C27742(fragment);
        }
        if ((i9 & 8) != 0) {
            interfaceC0107a3 = null;
        }
        return createViewModelLazy(fragment, kClass, interfaceC0107a, interfaceC0107a2, interfaceC0107a3);
    }

    public static /* synthetic */ Lazy5 activityViewModels$default(Fragment fragment, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC0107a = null;
        }
        if ((i9 & 2) != 0) {
            interfaceC0107a2 = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27704 c27704 = new C27704(fragment);
        C27715 c27715 = new C27715(interfaceC0107a, fragment);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C27726(fragment);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27704, c27715, interfaceC0107a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(Fragment fragment, InterfaceC0107a<? extends ViewModelStoreOwner> ownerProducer, InterfaceC0107a<? extends CreationExtras> interfaceC0107a, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a2) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(ownerProducer, "ownerProducer");
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new FragmentViewModelLazy4(ownerProducer));
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27806 c27806 = new C27806(lazy5M21606b);
        C27817 c27817 = new C27817(interfaceC0107a, lazy5M21606b);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C27828(fragment, lazy5M21606b);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27806, c27817, interfaceC0107a2);
    }

    public static /* synthetic */ Lazy5 viewModels$default(Fragment fragment, InterfaceC0107a ownerProducer, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            ownerProducer = new C27795(fragment);
        }
        if ((i9 & 2) != 0) {
            interfaceC0107a = null;
        }
        if ((i9 & 4) != 0) {
            interfaceC0107a2 = null;
        }
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(ownerProducer, "ownerProducer");
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new FragmentViewModelLazy4(ownerProducer));
        Intrinsics.m19865l(4, "VM");
        KClass kClassM19809b = Reflection.m19809b(ViewModel.class);
        C27806 c27806 = new C27806(lazy5M21606b);
        C27817 c27817 = new C27817(interfaceC0107a, lazy5M21606b);
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new C27828(fragment, lazy5M21606b);
        }
        return createViewModelLazy(fragment, kClassM19809b, c27806, c27817, interfaceC0107a2);
    }
}
