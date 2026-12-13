package p202W3;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p515activity.OnBackPressedCallback;
import androidx.p515activity.OnBackPressedDispatcher;
import androidx.p515activity.OnBackPressedDispatcher4;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W3.a, reason: use source file name */
/* JADX INFO: compiled from: HostBackCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/Fragment;", "navHost", "Lkotlin/Function0;", "Lm6/E;", "action", "a", "(Landroidx/fragment/app/FragmentActivity;Landroidx/fragment/app/Fragment;LB6/a;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class HostBackCallback {

    /* JADX INFO: renamed from: W3.a$a */
    /* JADX INFO: compiled from: HostBackCallback.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Landroidx/lifecycle/LifecycleOwner;", "kotlin.jvm.PlatformType", "owner", "Lm6/E;", "invoke", "(Landroidx/lifecycle/LifecycleOwner;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<LifecycleOwner, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f6092e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC0107a<Unit> f6093i;

        /* JADX INFO: renamed from: W3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HostBackCallback.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/activity/OnBackPressedCallback;", "Lm6/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7728a extends Lambda implements Function1<OnBackPressedCallback, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a<Unit> f6094e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7728a(InterfaceC0107a<Unit> interfaceC0107a) {
                super(1);
                this.f6094e = interfaceC0107a;
            }

            /* JADX INFO: renamed from: a */
            public final void m7321a(OnBackPressedCallback addCallback) {
                Intrinsics.m19859f(addCallback, "$this$addCallback");
                this.f6094e.invoke();
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
                m7321a(onBackPressedCallback);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FragmentActivity fragmentActivity, InterfaceC0107a<Unit> interfaceC0107a) {
            super(1);
            this.f6092e = fragmentActivity;
            this.f6093i = interfaceC0107a;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LifecycleOwner lifecycleOwner) {
            invoke2(lifecycleOwner);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner == null) {
                return;
            }
            OnBackPressedDispatcher onBackPressedDispatcher = this.f6092e.getOnBackPressedDispatcher();
            Intrinsics.m19858e(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
            OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, lifecycleOwner, false, new C7728a(this.f6093i), 2, null);
        }
    }

    /* JADX INFO: renamed from: W3.a$b */
    /* JADX INFO: compiled from: HostBackCallback.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f6095a;

        public b(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f6095a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f6095a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f6095a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m7320a(FragmentActivity fragmentActivity, Fragment navHost, InterfaceC0107a<Unit> action) {
        Intrinsics.m19859f(fragmentActivity, "<this>");
        Intrinsics.m19859f(navHost, "navHost");
        Intrinsics.m19859f(action, "action");
        navHost.getViewLifecycleOwnerLiveData().observe(navHost, new b(new a(fragmentActivity, action)));
    }
}
