package androidx.fragment.app;

import android.view.View;

/** DialogFragment.java */
class DialogFragment$5 extends FragmentContainer {
    final DialogFragment this$0;
    final FragmentContainer val$fragmentContainer;

    public DialogFragment$5(DialogFragment this$0, FragmentContainer val$fragmentContainer) {
        this.this$0 = this$0;
        this.val$fragmentContainer = val$fragmentContainer;
    }

    public View onFindViewById(int number) {
        return this.val$fragmentContainer.onHasView() ? this.val$fragmentContainer.onFindViewById(number) : this.this$0.onFindViewById(number);
    }

    public boolean onHasView() {
        boolean flag;
        if (!this.val$fragmentContainer.onHasView() && !this.this$0.onHasView()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }
}
