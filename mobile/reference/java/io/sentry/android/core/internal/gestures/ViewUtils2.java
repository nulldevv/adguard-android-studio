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
/* JADX INFO: loaded from: classes3.dex */
public final class ViewUtils2 {
    /* JADX INFO: renamed from: a */
    public static UiElement m30968a(SentryAndroidOptions sentryAndroidOptions, View view, float f10, float f11, UiElement.a aVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        UiElement uiElement = null;
        while (linkedList.size() > 0) {
            View view2 = (View) Objects.m32754c((View) linkedList.poll(), "view is required");
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    linkedList.add(viewGroup.getChildAt(i10));
                }
            }
            Iterator<GestureTargetLocator> it = sentryAndroidOptions.getGestureTargetLocators().iterator();
            while (it.hasNext()) {
                UiElement uiElementMo30933a = it.next().mo30933a(view2, f10, f11, aVar);
                if (uiElementMo30933a != null) {
                    if (aVar != UiElement.a.CLICKABLE) {
                        return uiElementMo30933a;
                    }
                    uiElement = uiElementMo30933a;
                }
            }
        }
        return uiElement;
    }

    /* JADX INFO: renamed from: b */
    public static String m30969b(View view) {
        int id = view.getId();
        if (id == -1 || m30970c(id)) {
            throw new Resources.NotFoundException();
        }
        Resources resources = view.getContext().getResources();
        return resources != null ? resources.getResourceEntryName(id) : "";
    }

    /* JADX INFO: renamed from: c */
    public static boolean m30970c(int i10) {
        return ((-16777216) & i10) == 0 && (i10 & ViewCompat.MEASURED_SIZE_MASK) != 0;
    }
}
