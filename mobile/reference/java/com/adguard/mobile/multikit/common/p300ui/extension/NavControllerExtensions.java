package com.adguard.mobile.multikit.common.p300ui.extension;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroup2;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p129M8.Sequence2;
import p129M8._Sequences;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.k, reason: use source file name */
/* JADX INFO: compiled from: NavControllerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\r"}, m34209d2 = {"Landroidx/navigation/NavController;", "", "id", "Landroid/view/ViewGroup;", "wrapper", "b", "(Landroidx/navigation/NavController;Ljava/lang/Integer;Landroid/view/ViewGroup;)Ljava/lang/Integer;", "Landroidx/navigation/NavGraph;", "a", "(Landroidx/navigation/NavController;)Landroidx/navigation/NavGraph;", "LC3/a;", "LC3/a;", "LOG", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class NavControllerExtensions {

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator f25267a = new AsyncLoggerDecorator(LoggerFactory.f756a.m1214a("extension.NavControllerExtensions"));

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.k$a */
    /* JADX INFO: compiled from: NavControllerExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Integer> {

        /* JADX INFO: renamed from: e */
        public static final a f25268e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(View it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(it.getId());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final NavGraph m24002a(NavController navController) {
        Intrinsics3.m34267g(navController, "<this>");
        try {
            return navController.getGraph();
        } catch (Throwable th) {
            f25267a.error("Error while trying to get graph", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Integer m24003b(NavController navController, Integer num, ViewGroup wrapper) {
        Intrinsics3.m34267g(navController, "<this>");
        Intrinsics3.m34267g(wrapper, "wrapper");
        Sequence2 sequence2M8239y = _Sequences.m8239y(ViewGroup2.getChildren(wrapper), a.f25268e);
        if (_Sequences.m8226l(sequence2M8239y, num)) {
            return num;
        }
        try {
            List<NavBackStackEntry> value = navController.getCurrentBackStack().getValue();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((NavBackStackEntry) it.next()).getDestination().getId()));
            }
            Iterator it2 = _Collections.m28177K0(arrayList).iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (_Sequences.m8226l(sequence2M8239y, Integer.valueOf(iIntValue))) {
                    return Integer.valueOf(iIntValue);
                }
            }
            return null;
        } catch (Throwable unused) {
            return num;
        }
    }
}
