package com.adguard.android.ui.fragment.preferences;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;

    public ExtensionEditorFragment$e(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment) {
        super(1);
        this.e = extensionEditorFragment;
    }

    public final void a(com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = ((android.view.View) it).canScrollVertically(1);
        if (!flag) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.E(extensionEditorFragment);
        if (collapsingView == null) {
            ((android.widget.ScrollView) it).fullScroll(130);
            ((android.widget.ScrollView) it).pageScroll(130);
            return;
        }
        ((com.google.android.material.appbar.AppBarLayout) collapsingView).setExpanded(false);
        ((android.widget.ScrollView) it).fullScroll(130);
        ((android.widget.ScrollView) it).pageScroll(130);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView = (com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) object;
        this.a(thumbDraggableVerticalScrollBarScrollView);
        e7.E item = e7.E.a;
        return item;
    }
}
