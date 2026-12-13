package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.GestureTargetLocator;
import io.sentry.internal.gestures.UiElement;
import io.sentry.util.Objects;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.i, reason: use source file name */
/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewUtils2 {
    /* JADX INFO: renamed from: a */
    public static UiElement m16788a(SentryAndroidOptions sentryAndroidOptions, View view, float f9, float f10, UiElement.a aVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        UiElement uiElement = null;
        while (linkedList.size() > 0) {
            View view2 = (View) Objects.m18574c((View) linkedList.poll(), "view is required");
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    linkedList.add(viewGroup.getChildAt(i9));
                }
            }
            Iterator<GestureTargetLocator> it = sentryAndroidOptions.getGestureTargetLocators().iterator();
            while (it.hasNext()) {
                UiElement uiElementMo16753a = it.next().mo16753a(view2, f9, f10, aVar);
                if (uiElementMo16753a != null) {
                    if (aVar != UiElement.a.CLICKABLE) {
                        return uiElementMo16753a;
                    }
                    uiElement = uiElementMo16753a;
                }
            }
        }
        return uiElement;
    }

    /* JADX INFO: renamed from: b */
    public static String m16789b(View view) {
        int id = view.getId();
        if (id == -1 || m16790c(id)) {
            throw new Resources.NotFoundException();
        }
        Resources resources = view.getContext().getResources();
        return resources != null ? resources.getResourceEntryName(id) : "";
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16790c(int i9) {
        return ((-16777216) & i9) == 0 && (i9 & ViewCompat.MEASURED_SIZE_MASK) != 0;
    }
}
