package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.PreferenceManager$OnNavigateToScreenListener;
import androidx.preference.R.attr;

public final class PreferenceScreen extends PreferenceGroup {
    private boolean mShouldUseGeneratedIds = true;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, TypedArrayUtils.getAttr(context, attr.preferenceScreenStyle, 16842891));
    }

    public boolean isOnSameScreenAsChildren() {
        return false;
    }

    public void onClick() {
        if (this.getIntent() == null && this.getFragment() == null && this.getPreferenceCount() != 0) {
            PreferenceManager$OnNavigateToScreenListener preferenceManager = this.getPreferenceManager().getOnNavigateToScreenListener();
            if (preferenceManager != null) {
                preferenceManager.onNavigateToScreen(this);
            }
        }
    }

    public void setShouldUseGeneratedIds(boolean mShouldUseGeneratedIds) {
        if (!this.isAttached()) {
            this.mShouldUseGeneratedIds = mShouldUseGeneratedIds;
        } else {
            throw new IllegalStateException("Cannot change the usage of generated IDs while attached to the preference hierarchy");
        }
    }

    public boolean shouldUseGeneratedIds() {
        return this.mShouldUseGeneratedIds;
    }
}
