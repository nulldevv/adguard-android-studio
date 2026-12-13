package com.adguard.mobile.multikit.common.p274ui.extension;

import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.Fragment3;
import androidx.p515activity.OnBackPressedDispatcher;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p016B6.InterfaceC0107a;
import p202W3.NavigationFragmentActivity;
import p211X3.Snack;
import p362l2.C6507g;
import p376m6.Unit;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.f, reason: use source file name */
/* JADX INFO: compiled from: FragmentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0002*\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0011\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0010\u001a=\u0010\u0018\u001a\u00020\u000b*\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00150\u0014\"\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"Landroidx/fragment/app/Fragment;", "Lkotlin/Function0;", "Lm6/E;", "action", IntegerTokenConverter.CONVERTER_KEY, "(Landroidx/fragment/app/Fragment;LB6/a;)V", "Landroidx/navigation/NavController;", DateTokenConverter.CONVERTER_KEY, "(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;", "", "showSnack", "", "customMessage", "b", "(Landroidx/fragment/app/Fragment;ZLB6/a;)V", "h", "(Landroidx/fragment/app/Fragment;)V", "g", "", "resId", "", "", "formatArgs", "defaultString", "e", "(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "LF2/a;", "a", "LF2/a;", "LOG", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class FragmentExtensions {

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator f10941a = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1581a("extension.FragmentExtensions"));

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    /* JADX INFO: renamed from: b */
    public static final void m12047b(Fragment fragment, boolean z9, InterfaceC0107a<String> interfaceC0107a) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        String strM12051f;
        Intrinsics.m19859f(fragment, "<this>");
        View view = fragment.getView();
        if (view != null) {
            if (!z9) {
                view = null;
            }
            if (view != null) {
                Snack snack = new Snack(view);
                if (interfaceC0107a == null || (strM12051f = interfaceC0107a.invoke()) == null) {
                    strM12051f = m12051f(fragment, C6507g.f17099a, new Object[0], null, 4, null);
                }
                ((Snack) snack.m7526r(strM12051f)).m7528t();
            }
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof NavigationFragmentActivity) {
            ((NavigationFragmentActivity) activity).m7346G();
        } else {
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m12048c(Fragment fragment, boolean z9, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = true;
        }
        if ((i9 & 2) != 0) {
            interfaceC0107a = null;
        }
        m12047b(fragment, z9, interfaceC0107a);
    }

    /* JADX INFO: renamed from: d */
    public static final NavController m12049d(Fragment fragment) {
        Intrinsics.m19859f(fragment, "<this>");
        try {
            return Fragment3.findNavController(fragment);
        } catch (IllegalStateException e9) {
            Commons3.m12037a().error("The error occurred while finding the navigation controller", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m12050e(Fragment fragment, @StringRes int i9, Object[] formatArgs, String defaultString) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(formatArgs, "formatArgs");
        Intrinsics.m19859f(defaultString, "defaultString");
        try {
            String string = formatArgs.length == 0 ? fragment.getString(i9) : fragment.getString(i9, Arrays.copyOf(formatArgs, formatArgs.length));
            Intrinsics.m19856c(string);
            return string;
        } catch (IllegalStateException e9) {
            f10941a.debug("The default string was returned, an exception was caught", e9);
            return defaultString;
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m12051f(Fragment fragment, int i9, Object[] objArr, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "";
        }
        return m12050e(fragment, i9, objArr, str);
    }

    /* JADX INFO: renamed from: g */
    public static final void m12052g(Fragment fragment) {
        FragmentActivity activity;
        Intrinsics.m19859f(fragment, "<this>");
        View view = fragment.getView();
        if (view == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        Intrinsics.m19856c(activity);
        ContextExtensions2.m12040b(activity, view);
    }

    @MainThread
    /* JADX INFO: renamed from: h */
    public static final void m12053h(Fragment fragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics.m19859f(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.onBackPressed();
    }

    /* JADX INFO: renamed from: i */
    public static final void m12054i(Fragment fragment, final InterfaceC0107a<Unit> action) {
        Intrinsics.m19859f(fragment, "<this>");
        Intrinsics.m19859f(action, "action");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.adguard.mobile.multikit.common.ui.extension.e
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentExtensions.m12055j(action);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m12055j(InterfaceC0107a tmp0) {
        Intrinsics.m19859f(tmp0, "$tmp0");
        tmp0.invoke();
    }
}
