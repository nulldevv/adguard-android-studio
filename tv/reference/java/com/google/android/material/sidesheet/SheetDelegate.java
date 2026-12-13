package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class SheetDelegate {
    public abstract int calculateInnerMargin(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float calculateSlideOffset(int i9);

    public abstract int calculateTargetStateOnViewReleased(@NonNull View view, float f9, float f10);

    public abstract int getExpandedOffset();

    public abstract int getHiddenOffset();

    public abstract <V extends View> int getOuterEdge(@NonNull V v9);

    public abstract int getSheetEdge();

    public abstract boolean isSettling(View view, int i9, boolean z9);

    public abstract boolean shouldHide(@NonNull View view, float f9);

    public abstract void updateCoplanarSiblingLayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i9, int i10);
}
