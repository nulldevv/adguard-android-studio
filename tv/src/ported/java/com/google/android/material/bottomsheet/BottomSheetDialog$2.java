package com.google.android.material.bottomsheet;

/** BottomSheetDialog.java */
class BottomSheetDialog$2 implements android.view.View.OnClickListener {
    final com.google.android.material.bottomsheet.BottomSheetDialog this$0;

    public BottomSheetDialog$2(com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog) {
        this.this$0 = bottomSheetDialog;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = this.this$0;
        boolean flag = bottomSheetDialog.cancelable;
        if (!flag) {
            return;
        }
        boolean flag2 = ((android.app.Dialog) bottomSheetDialog).isShowing();
        if (!flag2) {
            return;
        }
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog2 = this.this$0;
        boolean flag3 = bottomSheetDialog2.shouldWindowCloseOnTouchOutside();
        if (!flag3) {
            return;
        }
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog3 = this.this$0;
        bottomSheetDialog3.cancel();
    }
}
