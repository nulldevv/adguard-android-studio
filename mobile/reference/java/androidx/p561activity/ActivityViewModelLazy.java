package androidx.p561activity;

import androidx.annotation.MainThread;
import androidx.p562lifecycle.ViewModel;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.net.SyslogConstants;
import p323e7.Lazy5;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt, reason: use source file name */
/* JADX INFO: compiled from: ActivityViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001aJ\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0087\b¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/activity/ComponentActivity;", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Le7/g;", "viewModels", "(Landroidx/activity/ComponentActivity;Lt7/a;)Le7/g;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "(Landroidx/activity/ComponentActivity;Lt7/a;Lt7/a;)Le7/g;", "activity-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ActivityViewModelLazy {

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$1 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28381 extends Lambda implements InterfaceC10177a<ViewModelStore> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28381(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$2 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28392 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28392(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            return this.$this_viewModels.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$3 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28403 extends Lambda implements InterfaceC10177a<ViewModelStore> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28403(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$4 */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C28414 extends Lambda implements InterfaceC10177a<CreationExtras> {
        final /* synthetic */ InterfaceC10177a<CreationExtras> $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28414(InterfaceC10177a<? extends CreationExtras> interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = interfaceC10177a;
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC10177a<CreationExtras> interfaceC10177a = this.$extrasProducer;
            return (interfaceC10177a == null || (creationExtrasInvoke = interfaceC10177a.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(ComponentActivity componentActivity, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a) {
        if (interfaceC10177a == null) {
            interfaceC10177a = new ActivityViewModelLazy2(componentActivity);
        }
        Intrinsics3.m34273m(4, "VM");
        return new ViewModelLazy(Reflection.m34216b(ViewModel.class), new C28381(componentActivity), interfaceC10177a, new C28392(componentActivity));
    }

    public static /* synthetic */ Lazy5 viewModels$default(ComponentActivity componentActivity, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC10177a = null;
        }
        if (interfaceC10177a == null) {
            interfaceC10177a = new ActivityViewModelLazy2(componentActivity);
        }
        Intrinsics3.m34273m(4, "VM");
        return new ViewModelLazy(Reflection.m34216b(ViewModel.class), new C28381(componentActivity), interfaceC10177a, new C28392(componentActivity));
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> Lazy5<VM> viewModels(ComponentActivity componentActivity, InterfaceC10177a<? extends CreationExtras> interfaceC10177a, InterfaceC10177a<? extends ViewModelProvider.Factory> interfaceC10177a2) {
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new ActivityViewModelLazy3(componentActivity);
        }
        Intrinsics3.m34273m(4, "VM");
        return new ViewModelLazy(Reflection.m34216b(ViewModel.class), new C28403(componentActivity), interfaceC10177a2, new C28414(interfaceC10177a, componentActivity));
    }

    public static /* synthetic */ Lazy5 viewModels$default(ComponentActivity componentActivity, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC10177a = null;
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a2 = null;
        }
        if (interfaceC10177a2 == null) {
            interfaceC10177a2 = new ActivityViewModelLazy3(componentActivity);
        }
        Intrinsics3.m34273m(4, "VM");
        return new ViewModelLazy(Reflection.m34216b(ViewModel.class), new C28403(componentActivity), interfaceC10177a2, new C28414(interfaceC10177a, componentActivity));
    }
}
