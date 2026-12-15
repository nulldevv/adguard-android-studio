package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo;
import java.util.Iterator;

/** CascadingMenuPopup.java */
class CascadingMenuPopup$1 implements OnGlobalLayoutListener {
    final CascadingMenuPopup this$0;

    public CascadingMenuPopup$1(CascadingMenuPopup this$0) {
        this.this$0 = this$0;
    }

    public void onGlobalLayout() {
        if (this.this$0.isShowing() && this.this$0.mShowingMenus.size() > 0 && !((CascadingMenuPopup$CascadingMenuInfo)this.this$0.mShowingMenus.get(0)).window.isModal()) {
            View view = this.this$0.mShownAnchorView;
            if (view != null && view.isShown()) {
                Iterator iterator = this.this$0.mShowingMenus.iterator();

                while (iterator.hasNext()) {
                    ((CascadingMenuPopup$CascadingMenuInfo)iterator.next()).window.show();
                }
            } else {
                this.this$0.dismiss();
            }
        }
    }
}
