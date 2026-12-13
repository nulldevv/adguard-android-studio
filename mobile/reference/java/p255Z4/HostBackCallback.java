package p255Z4;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p561activity.OnBackPressedCallback;
import androidx.p561activity.OnBackPressedDispatcher;
import androidx.p561activity.OnBackPressedDispatcher4;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Z4.f, reason: use source file name */
/* JADX INFO: compiled from: HostBackCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/Fragment;", "navHost", "Lkotlin/Function0;", "Le7/E;", "action", "a", "(Landroidx/fragment/app/FragmentActivity;Landroidx/fragment/app/Fragment;Lt7/a;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HostBackCallback {

    /* JADX INFO: renamed from: Z4.f$a */
    /* JADX INFO: compiled from: HostBackCallback.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroidx/lifecycle/LifecycleOwner;", "kotlin.jvm.PlatformType", "owner", "Le7/E;", "invoke", "(Landroidx/lifecycle/LifecycleOwner;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<LifecycleOwner, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f12673e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f12674i;

        /* JADX INFO: renamed from: Z4.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HostBackCallback.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11016a extends Lambda implements Function1<OnBackPressedCallback, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f12675e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11016a(InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f12675e = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m14029a(OnBackPressedCallback addCallback) {
                Intrinsics3.m34267g(addCallback, "$this$addCallback");
                this.f12675e.invoke();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
                m14029a(onBackPressedCallback);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FragmentActivity fragmentActivity, InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f12673e = fragmentActivity;
            this.f12674i = interfaceC10177a;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LifecycleOwner lifecycleOwner) {
            invoke2(lifecycleOwner);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner == null) {
                return;
            }
            OnBackPressedDispatcher onBackPressedDispatcher = this.f12673e.getOnBackPressedDispatcher();
            Intrinsics3.m34266f(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
            OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, lifecycleOwner, false, new C11016a(this.f12674i), 2, null);
        }
    }

    /* JADX INFO: renamed from: Z4.f$b */
    /* JADX INFO: compiled from: HostBackCallback.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f12676a;

        public b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f12676a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f12676a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f12676a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14028a(FragmentActivity fragmentActivity, Fragment navHost, InterfaceC10177a<Unit> action) {
        Intrinsics3.m34267g(fragmentActivity, "<this>");
        Intrinsics3.m34267g(navHost, "navHost");
        Intrinsics3.m34267g(action, "action");
        navHost.getViewLifecycleOwnerLiveData().observe(navHost, new b(new a(fragmentActivity, action)));
    }
}
