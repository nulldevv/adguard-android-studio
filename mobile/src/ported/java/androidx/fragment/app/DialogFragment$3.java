package androidx.fragment.app;

/** DialogFragment.java */
class DialogFragment$3 implements android.content.DialogInterface.OnDismissListener {
    final androidx.fragment.app.DialogFragment this$0;

    public DialogFragment$3(androidx.fragment.app.DialogFragment dialogFragment) {
        this.this$0 = dialogFragment;
    }

    public void onDismiss(android.content.DialogInterface dialogInterface) {
        androidx.fragment.app.DialogFragment dialogFragment = this.this$0;
        android.app.Dialog dialog = androidx.fragment.app.DialogFragment.access$000(dialogFragment);
        if (dialog == null) {
            return;
        }
        androidx.fragment.app.DialogFragment dialogFragment2 = this.this$0;
        android.app.Dialog dialog2 = androidx.fragment.app.DialogFragment.access$000(dialogFragment2);
        dialogFragment2.onDismiss((android.content.DialogInterface) dialog2);
    }
}
