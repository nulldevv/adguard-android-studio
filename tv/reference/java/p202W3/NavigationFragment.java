package p202W3;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W3.e, reason: use source file name */
/* JADX INFO: compiled from: NavigationFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000 \u00122\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J[\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u0007*\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\r2\b\b\u0001\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001b\u001a\u00020\r2\b\b\u0001\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LW3/e;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "l", "()Z", "Landroid/view/View;", "V", "", "viewId", "actionId", "Lkotlin/Function0;", "Lm6/E;", "doOnClick", "Lkotlin/Function1;", "Landroid/os/Bundle;", "inflate", "e", "(Landroid/view/View;IILB6/a;Lkotlin/jvm/functions/Function1;)Landroid/view/View;", "resId", "args", "h", "(ILandroid/os/Bundle;)V", "destination", "", "errorMessage", "k", "(ILjava/lang/String;Landroid/os/Bundle;)V", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class NavigationFragment extends Fragment {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Lazy5<AsyncLoggerDecorator> f6110i = LazyJVM.m21605a(a.f6111e);

    /* JADX INFO: renamed from: W3.e$a */
    /* JADX INFO: compiled from: NavigationFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LF2/a;", "a", "()LF2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f6111e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(NavigationFragment.class)));
        }
    }

    /* JADX INFO: renamed from: W3.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavigationFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"LW3/e$b;", "", "<init>", "()V", "LF2/a;", "LOG$delegate", "Lm6/g;", "b", "()LF2/a;", "LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final AsyncLoggerDecorator m7339b() {
            return (AsyncLoggerDecorator) NavigationFragment.f6110i.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ View m7329f(NavigationFragment navigationFragment, View view, int i9, int i10, InterfaceC0107a interfaceC0107a, Function1 function1, int i11, Object obj) {
        if (obj == null) {
            return navigationFragment.m7333e(view, i9, i10, (i11 & 4) != 0 ? null : interfaceC0107a, (i11 & 8) != 0 ? null : function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initNavDestination");
    }

    /* JADX INFO: renamed from: g */
    public static final void m7330g(InterfaceC0107a interfaceC0107a, NavigationFragment this$0, int i9, int i10, Function1 function1, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        if (interfaceC0107a != null) {
            try {
                interfaceC0107a.invoke();
            } catch (Throwable unused) {
                INSTANCE.m7339b().error("The error occurred while trying to navigate with viewId " + i10 + ", actionId " + i9 + " and custom Bundle");
                return;
            }
        }
        Bundle bundle = new Bundle();
        if (function1 != null) {
            function1.invoke(bundle);
        }
        Unit unit = Unit.f18551a;
        this$0.m7334h(i9, bundle);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m7331i(NavigationFragment navigationFragment, int i9, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        navigationFragment.m7334h(i9, bundle);
    }

    /* JADX INFO: renamed from: j */
    public static final void m7332j(NavigationFragment this$0, int i9, String errorMessage, Bundle bundle) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(errorMessage, "$errorMessage");
        this$0.m7335k(i9, errorMessage, bundle);
    }

    /* JADX INFO: renamed from: e */
    public final <V extends View> V m7333e(View view, @IdRes final int i9, @IdRes final int i10, final InterfaceC0107a<Unit> interfaceC0107a, final Function1<? super Bundle, Unit> function1) {
        Intrinsics.m19859f(view, "<this>");
        V v9 = (V) view.findViewById(i9);
        v9.setOnClickListener(new View.OnClickListener() { // from class: W3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NavigationFragment.m7330g(interfaceC0107a, this, i10, i9, function1, view2);
            }
        });
        Intrinsics.m19858e(v9, "apply(...)");
        return v9;
    }

    /* JADX INFO: renamed from: h */
    public final void m7334h(@IdRes final int resId, final Bundle args) {
        final String str = "The error occurred while trying to navigate to destination " + resId;
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: W3.c
                @Override // java.lang.Runnable
                public final void run() {
                    NavigationFragment.m7332j(this.f6100e, resId, str, args);
                }
            });
        } else {
            m7335k(resId, str, args);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7335k(@IdRes int destination, String errorMessage, Bundle args) {
        AsyncLoggerDecorator asyncLoggerDecoratorM7339b = INSTANCE.m7339b();
        try {
            NavController navControllerM12049d = FragmentExtensions.m12049d(this);
            if (navControllerM12049d != null) {
                navControllerM12049d.navigate(destination, args);
            }
        } catch (Throwable th) {
            asyncLoggerDecoratorM7339b.error(errorMessage, th);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean mo7336l() {
        return false;
    }
}
