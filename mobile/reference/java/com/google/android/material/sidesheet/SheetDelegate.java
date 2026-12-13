package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class SheetDelegate {
    public abstract int calculateInnerMargin(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float calculateSlideOffset(int i10);

    public abstract int calculateTargetStateOnViewReleased(@NonNull View view, float f10, float f11);

    public abstract int getExpandedOffset();

    public abstract int getHiddenOffset();

    public abstract <V extends View> int getOuterEdge(@NonNull V v10);

    public abstract int getSheetEdge();

    public abstract boolean isSettling(View view, int i10, boolean z9);

    public abstract boolean shouldHide(@NonNull View view, float f10);

    public abstract void updateCoplanarSiblingLayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11);
}
