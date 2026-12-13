package p255Z4;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7._Arrays;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z4.k, reason: use source file name */
/* JADX INFO: compiled from: NavigationFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J[\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u0007*\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\r2\b\b\u0001\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001b\u001a\u00020\r2\f\b\u0001\u0010\u0019\u001a\u00020\u0018\"\u00020\t2\b\b\u0001\u0010\u001a\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001f\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006#"}, m34209d2 = {"LZ4/k;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "v", "()Z", "Landroid/view/View;", "V", "", "viewId", "actionId", "Lkotlin/Function0;", "Le7/E;", "doOnClick", "Lkotlin/Function1;", "Landroid/os/Bundle;", "inflate", "l", "(Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;)Landroid/view/View;", "resId", "args", "o", "(ILandroid/os/Bundle;)V", "", "intermediateWaypoints", "destination", "s", "([IILandroid/os/Bundle;)V", "", "errorMessage", "r", "(ILjava/lang/String;Landroid/os/Bundle;)V", "e", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class NavigationFragment extends Fragment {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Lazy5<AsyncLoggerDecorator> f12696i = LazyJVM.m27662b(a.f12697e);

    /* JADX INFO: renamed from: Z4.k$a */
    /* JADX INFO: compiled from: NavigationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/a;", "a", "()LC3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f12697e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(NavigationFragment.class)));
        }
    }

    /* JADX INFO: renamed from: Z4.k$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavigationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LZ4/k$b;", "", "<init>", "()V", "LC3/a;", "LOG$delegate", "Le7/g;", "b", "()LC3/a;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final AsyncLoggerDecorator m14051b() {
            return (AsyncLoggerDecorator) NavigationFragment.f12696i.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ View m14038m(NavigationFragment navigationFragment, View view, int i10, int i11, InterfaceC10177a interfaceC10177a, Function1 function1, int i12, Object obj) {
        if (obj == null) {
            return navigationFragment.m14044l(view, i10, i11, (i12 & 4) != 0 ? null : interfaceC10177a, (i12 & 8) != 0 ? null : function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initNavDestination");
    }

    /* JADX INFO: renamed from: n */
    public static final void m14039n(InterfaceC10177a interfaceC10177a, NavigationFragment this$0, int i10, int i11, Function1 function1, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (interfaceC10177a != null) {
            try {
                interfaceC10177a.invoke();
            } catch (Throwable unused) {
                INSTANCE.m14051b().error("The error occurred while trying to navigate with viewId " + i11 + ", actionId " + i10 + " and custom Bundle");
                return;
            }
        }
        Bundle bundle = new Bundle();
        if (function1 != null) {
            function1.invoke(bundle);
        }
        Unit unit = Unit.f31232a;
        this$0.m14045o(i10, bundle);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m14040p(NavigationFragment navigationFragment, int i10, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        navigationFragment.m14045o(i10, bundle);
    }

    /* JADX INFO: renamed from: q */
    public static final void m14041q(NavigationFragment this$0, int i10, String errorMessage, Bundle bundle) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(errorMessage, "$errorMessage");
        this$0.m14046r(i10, errorMessage, bundle);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m14042t(NavigationFragment navigationFragment, int[] iArr, int i10, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateThrough");
        }
        if ((i11 & 4) != 0) {
            bundle = null;
        }
        navigationFragment.m14047s(iArr, i10, bundle);
    }

    /* JADX INFO: renamed from: u */
    public static final void m14043u(NavigationFragment this$0, int[] intermediateWaypoints, int i10, String errorMessage, Bundle bundle) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(intermediateWaypoints, "$intermediateWaypoints");
        Intrinsics3.m34267g(errorMessage, "$errorMessage");
        if (FragmentExtensions.m23994c(this$0) != null) {
            for (int i11 : intermediateWaypoints) {
                this$0.m14046r(i11, errorMessage, bundle);
            }
            this$0.m14046r(i10, errorMessage, bundle);
        }
    }

    /* JADX INFO: renamed from: l */
    public final <V extends View> V m14044l(View view, @IdRes final int i10, @IdRes final int i11, final InterfaceC10177a<Unit> interfaceC10177a, final Function1<? super Bundle, Unit> function1) {
        Intrinsics3.m34267g(view, "<this>");
        V v10 = (V) view.findViewById(i10);
        v10.setOnClickListener(new View.OnClickListener() { // from class: Z4.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NavigationFragment.m14039n(interfaceC10177a, this, i11, i10, function1, view2);
            }
        });
        Intrinsics3.m34266f(v10, "apply(...)");
        return v10;
    }

    /* JADX INFO: renamed from: o */
    public final void m14045o(@IdRes final int resId, final Bundle args) {
        final String str = "The error occurred while trying to navigate to destination " + resId;
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: Z4.i
                @Override // java.lang.Runnable
                public final void run() {
                    NavigationFragment.m14041q(this.f12686e, resId, str, args);
                }
            });
        } else {
            m14046r(resId, str, args);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m14046r(@IdRes int destination, String errorMessage, Bundle args) {
        AsyncLoggerDecorator asyncLoggerDecoratorM14051b = INSTANCE.m14051b();
        try {
            NavController navControllerM23994c = FragmentExtensions.m23994c(this);
            if (navControllerM23994c != null) {
                navControllerM23994c.navigate(destination, args);
            }
        } catch (Throwable th) {
            asyncLoggerDecoratorM14051b.error(errorMessage, th);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m14047s(@IdRes final int[] intermediateWaypoints, @IdRes final int destination, final Bundle args) {
        Intrinsics3.m34267g(intermediateWaypoints, "intermediateWaypoints");
        final String str = "The error occurred while trying to navigate to destination " + destination + " via " + _Arrays.m28496d0(intermediateWaypoints, ", ", null, null, 0, null, null, 62, null);
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: Z4.h
                @Override // java.lang.Runnable
                public final void run() {
                    NavigationFragment.m14043u(this.f12681e, intermediateWaypoints, destination, str, args);
                }
            });
            return;
        }
        if (FragmentExtensions.m23994c(this) != null) {
            for (int i10 : intermediateWaypoints) {
                m14046r(i10, str, args);
            }
            m14046r(destination, str, args);
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        return false;
    }
}
