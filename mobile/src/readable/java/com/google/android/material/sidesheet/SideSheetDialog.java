package com.google.android.material.sidesheet;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.google.android.material.sidesheet.Sheet;
import com.google.android.material.sidesheet.SheetCallback;
import com.google.android.material.sidesheet.SheetDialog;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.sidesheet.SideSheetDialog$1;

public class SideSheetDialog extends SheetDialog {
    private static final int SIDE_SHEET_DIALOG_DEFAULT_THEME_RES;
    private static final int SIDE_SHEET_DIALOG_THEME_ATTR;

    static {
        SIDE_SHEET_DIALOG_THEME_ATTR = R.attr.sideSheetDialogTheme;
        SIDE_SHEET_DIALOG_DEFAULT_THEME_RES = R.style.Theme_Material3_Light_SideSheetDialog;
    }

    public SideSheetDialog(Context context) {
        this(context, 0);
    }

    public SideSheetDialog(Context context, int n3) {
        super(context, n3, SIDE_SHEET_DIALOG_THEME_ATTR, SIDE_SHEET_DIALOG_DEFAULT_THEME_RES);
    }

    public void addSheetCancelOnHideCallback(Sheet sheet) {
        sheet.addCallback((SheetCallback)new SideSheetDialog$1(this));
    }

    public void cancel() {
        super.cancel();
    }

    public SideSheetBehavior getBehavior() {
        Sheet sheet = super.getBehavior();
        if (sheet instanceof SideSheetBehavior) {
            return (SideSheetBehavior)sheet;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    public Sheet getBehaviorFromSheet(FrameLayout frameLayout) {
        return SideSheetBehavior.from((View)frameLayout);
    }

    public int getDialogId() {
        return R.id.m3_side_sheet;
    }

    public int getLayoutResId() {
        return R.layout.m3_side_sheet_dialog;
    }

    public int getStateOnStart() {
        return 3;
    }

    public boolean isDismissWithSheetAnimationEnabled() {
        return super.isDismissWithSheetAnimationEnabled();
    }

    public void setCancelable(boolean bl) {
        super.setCancelable(bl);
    }

    public void setCanceledOnTouchOutside(boolean bl) {
        super.setCanceledOnTouchOutside(bl);
    }

    public void setContentView(int n3) {
        super.setContentView(n3);
    }

    public void setContentView(View view) {
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    public void setDismissWithSheetAnimationEnabled(boolean bl) {
        super.setDismissWithSheetAnimationEnabled(bl);
    }
}
