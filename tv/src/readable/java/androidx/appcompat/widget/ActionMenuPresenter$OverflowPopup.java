package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$OverflowPopup extends MenuPopupHelper {
    final ActionMenuPresenter this$0;

    public ActionMenuPresenter$OverflowPopup(ActionMenuPresenter this$0, Context context, MenuBuilder menuBuilder, View view, boolean flag) {
        super(context, menuBuilder, view, flag, attr.actionOverflowMenuStyle);
        this.this$0 = this$0;
        this.setGravity(8388613);
        this.setPresenterCallback(this$0.mPopupPresenterCallback);
    }

    public void onDismiss() {
        if (ActionMenuPresenter.access$000(this.this$0) != null) {
            ActionMenuPresenter.access$100(this.this$0).close();
        }

        this.this$0.mOverflowPopup = null;
        super.onDismiss();
    }
}
