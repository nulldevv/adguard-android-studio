package androidx.fragment.app;

/** DialogFragment.java */
class DialogFragment$4 implements androidx.lifecycle.Observer {
    final androidx.fragment.app.DialogFragment this$0;

    public DialogFragment$4(androidx.fragment.app.DialogFragment dialogFragment) {
        this.this$0 = dialogFragment;
    }

    public void onChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner == null) {
            return;
        }
        androidx.fragment.app.DialogFragment dialogFragment = this.this$0;
        boolean flag = androidx.fragment.app.DialogFragment.access$200(dialogFragment);
        if (!flag) {
            return;
        }
        androidx.fragment.app.DialogFragment dialogFragment2 = this.this$0;
        android.view.View view = ((androidx.fragment.app.Fragment) dialogFragment2).requireView();
        android.view.ViewParent viewParent = view.getParent();
        if (viewParent != null) {
            IllegalStateException illegalStateException = new IllegalStateException("DialogFragment can not be attached to a container view");
            throw illegalStateException;
        }
        androidx.fragment.app.DialogFragment dialogFragment3 = this.this$0;
        android.app.Dialog dialog = androidx.fragment.app.DialogFragment.access$000(dialogFragment3);
        if (dialog == null) {
            return;
        }
        boolean flag2 = androidx.fragment.app.FragmentManager.isLoggingEnabled(3);
        if (!flag2) {
            androidx.fragment.app.DialogFragment dialogFragment4 = this.this$0;
            android.app.Dialog dialog2 = androidx.fragment.app.DialogFragment.access$000(dialogFragment4);
            dialog2.setContentView(view);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DialogFragment ");
        stringBuilder.append((Object) this);
        stringBuilder.append(" setting the content view on ");
        androidx.fragment.app.DialogFragment dialogFragment5 = this.this$0;
        android.app.Dialog dialog3 = androidx.fragment.app.DialogFragment.access$000(dialogFragment5);
        stringBuilder.append((Object) dialog3);
        String text = stringBuilder.toString();
        android.util.Log.d("FragmentManager", text);
        androidx.fragment.app.DialogFragment dialogFragment6 = this.this$0;
        android.app.Dialog dialog4 = androidx.fragment.app.DialogFragment.access$000(dialogFragment6);
        dialog4.setContentView(view);
    }

    public void onChanged(Object object) {
        androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) object;
        this.onChanged(lifecycleOwner);
    }
}
