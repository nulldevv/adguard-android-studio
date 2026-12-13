package com.adguard.mobile.multikit.common.p300ui.extension;

import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.Fragment3;
import androidx.p561activity.OnBackPressedDispatcher;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p255Z4.NavigationFragmentActivity;
import p266a5.Snack;
import p323e7.Unit;
import p343g5.FileManagerWrapper;
import p363i3.C8501h;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.i, reason: use source file name */
/* JADX INFO: compiled from: FragmentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aA\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u001b\u0010\u001b\u001a\u00020\u0007*\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a=\u0010\"\u001a\u00020\u0012*\u00020\u00002\b\b\u0001\u0010\u001d\u001a\u00020\t2\u0016\u0010 \u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001f0\u001e\"\u0004\u0018\u00010\u001f2\b\b\u0002\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#\"\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%¨\u0006'"}, m34209d2 = {"Landroidx/fragment/app/Fragment;", "Landroidx/navigation/NavController;", "c", "(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;", "", "grantResults", "Lkotlin/Function0;", "Le7/E;", "payloadOnPermissionGranted", "", "snackMessageIfPermissionDenied", "requestCode", "Lg5/b$a;", "permission", "g", "(Landroidx/fragment/app/Fragment;[ILt7/a;IILg5/b$a;)V", "", "showSnack", "", "customMessage", "a", "(Landroidx/fragment/app/Fragment;ZLt7/a;)V", "h", "(Landroidx/fragment/app/Fragment;)V", "f", "Landroid/view/View;", "targetView", IntegerTokenConverter.CONVERTER_KEY, "(Landroidx/fragment/app/Fragment;Landroid/view/View;)V", "resId", "", "", "formatArgs", "defaultString", DateTokenConverter.CONVERTER_KEY, "(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "LC3/a;", "LC3/a;", "LOG", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FragmentExtensions {

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator f25266a = new AsyncLoggerDecorator(LoggerFactory.f756a.m1214a("extension.FragmentExtensions"));

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    /* JADX INFO: renamed from: a */
    public static final void m23992a(Fragment fragment, boolean z9, InterfaceC10177a<String> interfaceC10177a) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        String strM23996e;
        Intrinsics3.m34267g(fragment, "<this>");
        View view = fragment.getView();
        if (view != null) {
            if (!z9) {
                view = null;
            }
            if (view != null) {
                Snack snack = new Snack(view);
                if (interfaceC10177a == null || (strM23996e = interfaceC10177a.invoke()) == null) {
                    strM23996e = m23996e(fragment, C8501h.f33303c, new Object[0], null, 4, null);
                }
                ((Snack) snack.m14366v(strM23996e)).m14369y();
            }
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof NavigationFragmentActivity) {
            ((NavigationFragmentActivity) activity).m14058O();
        } else {
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m23993b(Fragment fragment, boolean z9, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = true;
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a = null;
        }
        m23992a(fragment, z9, interfaceC10177a);
    }

    /* JADX INFO: renamed from: c */
    public static final NavController m23994c(Fragment fragment) {
        Intrinsics3.m34267g(fragment, "<this>");
        try {
            return Fragment3.findNavController(fragment);
        } catch (IllegalStateException e10) {
            Commons.m23975a().error("The error occurred while finding the navigation controller", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m23995d(Fragment fragment, @StringRes int i10, Object[] formatArgs, String defaultString) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(formatArgs, "formatArgs");
        Intrinsics3.m34267g(defaultString, "defaultString");
        try {
            String string = formatArgs.length == 0 ? fragment.getString(i10) : fragment.getString(i10, Arrays.copyOf(formatArgs, formatArgs.length));
            Intrinsics3.m34264d(string);
            return string;
        } catch (IllegalStateException e10) {
            f25266a.debug("The default string was returned, an exception was caught", e10);
            return defaultString;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m23996e(Fragment fragment, int i10, Object[] objArr, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "";
        }
        return m23995d(fragment, i10, objArr, str);
    }

    /* JADX INFO: renamed from: f */
    public static final void m23997f(Fragment fragment) {
        FragmentActivity activity;
        Intrinsics3.m34267g(fragment, "<this>");
        View view = fragment.getView();
        if (view == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        Intrinsics3.m34264d(activity);
        ContextExtensions2.m23982b(activity, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final void m23998g(Fragment fragment, int[] grantResults, InterfaceC10177a<Unit> payloadOnPermissionGranted, @StringRes int i10, int i11, FileManagerWrapper.a permission) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(grantResults, "grantResults");
        Intrinsics3.m34267g(payloadOnPermissionGranted, "payloadOnPermissionGranted");
        Intrinsics3.m34267g(permission, "permission");
        if (i11 != permission.getRequestCode()) {
            return;
        }
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            payloadOnPermissionGranted.invoke();
            return;
        }
        View view = fragment.getView();
        if (view != null) {
            ((Snack) new Snack(view).m14362r(i10)).m14369y();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: h */
    public static final void m23999h(Fragment fragment) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics3.m34267g(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.onBackPressed();
    }

    /* JADX INFO: renamed from: i */
    public static final void m24000i(Fragment fragment, View view) {
        FragmentActivity activity;
        Intrinsics3.m34267g(fragment, "<this>");
        if (view == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        Intrinsics3.m34264d(activity);
        ContextExtensions2.m23984d(activity, view);
    }
}
