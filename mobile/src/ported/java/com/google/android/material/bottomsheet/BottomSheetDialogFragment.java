package com.google.android.material.bottomsheet;

/** BottomSheetDialogFragment.java */
public class BottomSheetDialogFragment extends androidx.appcompat.app.AppCompatDialogFragment {
    private boolean waitingForDismissAllowingStateLoss;

    public BottomSheetDialogFragment() {
        super();
    }

    public BottomSheetDialogFragment(int value) {
        super(value);
    }

    public static void access$100(com.google.android.material.bottomsheet.BottomSheetDialogFragment bottomSheetDialogFragment) {
        bottomSheetDialogFragment.dismissAfterAnimation();
    }

    private void dismissAfterAnimation() {
        boolean flag = this.waitingForDismissAllowingStateLoss;
        if (!flag) {
            super.dismiss();
            return;
        }
        super.dismissAllowingStateLoss();
    }

    private void dismissWithAnimation(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior, boolean flag) {
        this.waitingForDismissAllowingStateLoss = flag;
        int value = bottomSheetBehavior.getState();
        if (value != 5) {
            android.app.Dialog dialog = this.getDialog();
            boolean flag2 = dialog instanceof com.google.android.material.bottomsheet.BottomSheetDialog;
            if (!flag2) {
                com.google.android.material.bottomsheet.BottomSheetDialogFragment$BottomSheetDismissCallback bottomSheetDismissCallback = new com.google.android.material.bottomsheet.BottomSheetDialogFragment$BottomSheetDismissCallback(this, (com.google.android.material.bottomsheet.BottomSheetDialogFragment$1) null);
                bottomSheetBehavior.addBottomSheetCallback((com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) bottomSheetDismissCallback);
                bottomSheetBehavior.setState(5);
                return;
            }
            android.app.Dialog dialog2 = this.getDialog();
            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = (com.google.android.material.bottomsheet.BottomSheetDialog) dialog2;
            bottomSheetDialog.removeDefaultCallback();
            com.google.android.material.bottomsheet.BottomSheetDialogFragment$BottomSheetDismissCallback bottomSheetDismissCallback2 = new com.google.android.material.bottomsheet.BottomSheetDialogFragment$BottomSheetDismissCallback(this, (com.google.android.material.bottomsheet.BottomSheetDialogFragment$1) null);
            bottomSheetBehavior.addBottomSheetCallback((com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) bottomSheetDismissCallback2);
            bottomSheetBehavior.setState(5);
            return;
        }
        this.dismissAfterAnimation();
    }

    private boolean tryDismissWithAnimation(boolean flag) {
        android.app.Dialog dialog = this.getDialog();
        boolean flag2 = dialog instanceof com.google.android.material.bottomsheet.BottomSheetDialog;
        if (!flag2) {
            return false;
        }
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = (com.google.android.material.bottomsheet.BottomSheetDialog) dialog;
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = bottomSheetDialog.getBehavior();
        boolean flag3 = bottomSheetBehavior.isHideable();
        if (!flag3) {
            return false;
        }
        boolean flag4 = bottomSheetDialog.getDismissWithAnimation();
        if (!flag4) {
            return false;
        }
        this.dismissWithAnimation(bottomSheetBehavior, flag);
        return true;
    }

    public void dismiss() {
        boolean flag = this.tryDismissWithAnimation(false);
        if (flag) {
            return;
        }
        super.dismiss();
    }

    public void dismissAllowingStateLoss() {
        boolean flag = this.tryDismissWithAnimation(true);
        if (flag) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle bundle) {
        android.content.Context context = this.getContext();
        int value = this.getTheme();
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(context, value);
        return bottomSheetDialog;
    }
}
