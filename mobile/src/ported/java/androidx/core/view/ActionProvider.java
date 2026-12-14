package androidx.core.view;

/** ActionProvider.java */
public abstract class ActionProvider {
    private static final String TAG = "ActionProvider(support)";
    private final android.content.Context mContext;
    private androidx.core.view.ActionProvider$SubUiVisibilityListener mSubUiVisibilityListener;
    private androidx.core.view.ActionProvider$VisibilityListener mVisibilityListener;

    public ActionProvider(android.content.Context context) {
        this.mContext = context;
    }

    public android.content.Context getContext() {
        return this.mContext;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    public abstract android.view.View onCreateActionView();

    public android.view.View onCreateActionView(android.view.MenuItem menuItem) {
        return this.onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
        return false;
    }

    public void onPrepareSubMenu(android.view.SubMenu subMenu) {

    }

    public boolean overridesItemVisibility() {
        return false;
    }

    public void refreshVisibility() {
        androidx.core.view.ActionProvider$VisibilityListener visibilityListener = this.mVisibilityListener;
        if (visibilityListener == null) {
            return;
        }
        boolean flag = this.overridesItemVisibility();
        if (!flag) {
            return;
        }
        androidx.core.view.ActionProvider$VisibilityListener visibilityListener2 = this.mVisibilityListener;
        boolean flag2 = this.isVisible();
        visibilityListener2.onActionProviderVisibilityChanged(flag2);
    }

    public void reset() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public void setSubUiVisibilityListener(androidx.core.view.ActionProvider$SubUiVisibilityListener subUiVisibilityListener) {
        this.mSubUiVisibilityListener = subUiVisibilityListener;
    }

    public void setVisibilityListener(androidx.core.view.ActionProvider$VisibilityListener visibilityListener) {
        androidx.core.view.ActionProvider$VisibilityListener visibilityListener2 = this.mVisibilityListener;
        if (visibilityListener2 == null) {
            this.mVisibilityListener = visibilityListener;
            return;
        }
        if (visibilityListener == null) {
            this.mVisibilityListener = visibilityListener;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this ");
        Class type = this.getClass();
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(" instance while it is still in use somewhere else?");
        String text2 = stringBuilder.toString();
        io.sentry.android.core.w0.f("ActionProvider(support)", text2);
        this.mVisibilityListener = visibilityListener;
    }

    public void subUiVisibilityChanged(boolean flag) {
        androidx.core.view.ActionProvider$SubUiVisibilityListener subUiVisibilityListener = this.mSubUiVisibilityListener;
        if (subUiVisibilityListener == null) {
            return;
        }
        subUiVisibilityListener.onSubUiVisibilityChanged(flag);
    }
}
