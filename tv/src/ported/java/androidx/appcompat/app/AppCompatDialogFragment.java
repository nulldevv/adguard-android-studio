package androidx.appcompat.app;

/** AppCompatDialogFragment.java */
public class AppCompatDialogFragment extends androidx.fragment.app.DialogFragment {
    public AppCompatDialogFragment() {
        super();
    }

    public AppCompatDialogFragment(int value) {
        super(value);
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle bundle) {
        android.content.Context context = this.getContext();
        int value = this.getTheme();
        androidx.appcompat.app.AppCompatDialog appCompatDialog = new androidx.appcompat.app.AppCompatDialog(context, value);
        return appCompatDialog;
    }

    public void setupDialog(android.app.Dialog dialog, int value) {
        boolean flag = dialog instanceof androidx.appcompat.app.AppCompatDialog;
        if (!flag) {
            super.setupDialog(dialog, value);
            return;
        }
        androidx.appcompat.app.AppCompatDialog appCompatDialog = (androidx.appcompat.app.AppCompatDialog) dialog;
        if (value == 1) {
            appCompatDialog.supportRequestWindowFeature(1);
            return;
        }
        if (value == 2) {
            appCompatDialog.supportRequestWindowFeature(1);
            return;
        }
        if (value == 3) {
            android.view.Window window = dialog.getWindow();
            window.addFlags(24);
            appCompatDialog.supportRequestWindowFeature(1);
            return;
        }
    }
}
