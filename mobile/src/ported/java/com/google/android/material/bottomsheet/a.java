package com.google.android.material.bottomsheet;

/** R8$$SyntheticClass */
public final class a implements androidx.core.view.accessibility.AccessibilityViewCommand {
    public final com.google.android.material.bottomsheet.BottomSheetDragHandleView a;

    public a(com.google.android.material.bottomsheet.BottomSheetDragHandleView bottomSheetDragHandleView) {
        this.a = bottomSheetDragHandleView;
    }

    public final boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        com.google.android.material.bottomsheet.BottomSheetDragHandleView bottomSheetDragHandleView = this.a;
        return com.google.android.material.bottomsheet.BottomSheetDragHandleView.a(bottomSheetDragHandleView, view, commandArguments);
    }
}
