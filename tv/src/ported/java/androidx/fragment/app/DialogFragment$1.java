package androidx.fragment.app;

/** DialogFragment.java */
class DialogFragment$1 implements Runnable {
    final androidx.fragment.app.DialogFragment this$0;

    public DialogFragment$1(androidx.fragment.app.DialogFragment dialogFragment) {
        this.this$0 = dialogFragment;
    }

    public void run() {
        androidx.fragment.app.DialogFragment dialogFragment = this.this$0;
        android.content.DialogInterface.OnDismissListener onDismissListener = androidx.fragment.app.DialogFragment.access$100(dialogFragment);
        androidx.fragment.app.DialogFragment dialogFragment2 = this.this$0;
        android.app.Dialog dialog = androidx.fragment.app.DialogFragment.access$000(dialogFragment2);
        onDismissListener.onDismiss((android.content.DialogInterface) dialog);
    }
}
