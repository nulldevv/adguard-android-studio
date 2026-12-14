package com.adguard.android.ui.view;

/** View.kt */
public final class ThumbDraggableVerticalScrollBarScrollView$c implements android.view.View.OnLayoutChangeListener {
    public final com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView a;

    public ThumbDraggableVerticalScrollBarScrollView$c(com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView) {
        this.a = thumbDraggableVerticalScrollBarScrollView;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView = this.a;
        int value9 = ((android.view.View) thumbDraggableVerticalScrollBarScrollView).getTop();
        com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView.a(thumbDraggableVerticalScrollBarScrollView, value9);
    }
}
