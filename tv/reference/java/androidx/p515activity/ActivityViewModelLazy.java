package androidx.p515activity;

import androidx.annotation.MainThread;
import androidx.p516lifecycle.ViewModel;
import androidx.p516lifecycle.ViewModelLazy;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.net.SyslogConstants;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt, reason: use source file name */
/* JADX INFO: compiled from: ActivityViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001aJ\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0087\b¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/activity/ComponentActivity;", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Lm6/g;", "viewModels", "(Landroidx/activity/ComponentActivity;LB6/a;)Lm6/g;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "(Landroidx/activity/ComponentActivity;LB6/a;LB6/a;)Lm6/g;", "activity-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ActivityViewModelLazy {

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$1 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C21171 extends Lambda implements InterfaceC0107a<ViewModelStore> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21171(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$2 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C21182 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21182(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            return this.$this_viewModels.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$3 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C21193 extends Lambda implements InterfaceC0107a<ViewModelStore> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21193(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$4 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    public static final class C21204 extends Lambda implements InterfaceC0107a<CreationExtras> {
        final /* synthetic */ InterfaceC0107a<CreationExtras> $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C21204(InterfaceC0107a<? extends CreationExtras> interfaceC0107a, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = interfaceC0107a;
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC0107a<CreationExtras> interfaceC0107a = this.$extrasProducer;
            return (interfaceC0107a == null || (creationExtrasInvoke = interfaceC0107a.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(ComponentActivity componentActivity, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a) {
        if (interfaceC0107a == null) {
            interfaceC0107a = new ActivityViewModelLazy2(componentActivity);
        }
        Intrinsics.m19865l(4, "VM");
        return new ViewModelLazy(Reflection.m19809b(ViewModel.class), new C21171(componentActivity), interfaceC0107a, new C21182(componentActivity));
    }

    public static /* synthetic */ Lazy5 viewModels$default(ComponentActivity componentActivity, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC0107a = null;
        }
        if (interfaceC0107a == null) {
            interfaceC0107a = new ActivityViewModelLazy2(componentActivity);
        }
        Intrinsics.m19865l(4, "VM");
        return new ViewModelLazy(Reflection.m19809b(ViewModel.class), new C21171(componentActivity), interfaceC0107a, new C21182(componentActivity));
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(ComponentActivity componentActivity, InterfaceC0107a<? extends CreationExtras> interfaceC0107a, InterfaceC0107a<? extends ViewModelProvider.Factory> interfaceC0107a2) {
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new ActivityViewModelLazy3(componentActivity);
        }
        Intrinsics.m19865l(4, "VM");
        return new ViewModelLazy(Reflection.m19809b(ViewModel.class), new C21193(componentActivity), interfaceC0107a2, new C21204(interfaceC0107a, componentActivity));
    }

    public static /* synthetic */ Lazy5 viewModels$default(ComponentActivity componentActivity, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC0107a = null;
        }
        if ((i9 & 2) != 0) {
            interfaceC0107a2 = null;
        }
        if (interfaceC0107a2 == null) {
            interfaceC0107a2 = new ActivityViewModelLazy3(componentActivity);
        }
        Intrinsics.m19865l(4, "VM");
        return new ViewModelLazy(Reflection.m19809b(ViewModel.class), new C21193(componentActivity), interfaceC0107a2, new C21204(interfaceC0107a, componentActivity));
    }
}
