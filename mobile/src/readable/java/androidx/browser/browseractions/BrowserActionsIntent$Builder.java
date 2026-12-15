package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** BrowserActionsIntent.java */
public final class BrowserActionsIntent$Builder {
    private Context mContext;
    private List mImageUris;
    private final Intent mIntent = new Intent("androidx.browser.browseractions.browser_action_open");
    private ArrayList mMenuItems;
    private PendingIntent mOnItemSelectedPendingIntent;
    private int mType = 0;
    private Uri mUri;

    public BrowserActionsIntent$Builder(Context mContext, Uri mUri) {
        this.mMenuItems = new ArrayList();
        this.mOnItemSelectedPendingIntent = null;
        this.mImageUris = new ArrayList();
        this.mContext = mContext;
        this.mUri = mUri;
    }

    private Bundle getBundleFromItem(BrowserActionItem browserActionItem) {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.browser.browseractions.TITLE", browserActionItem.getTitle());
        bundle.putParcelable("androidx.browser.browseractions.ACTION", browserActionItem.getAction());
        if (browserActionItem.getIconId() != 0) {
            bundle.putInt("androidx.browser.browseractions.ICON_ID", browserActionItem.getIconId());
        }

        if (browserActionItem.getIconUri() != null) {
            bundle.putParcelable("androidx.browser.browseractions.ICON_URI", browserActionItem.getIconUri());
        }

        return bundle;
    }

    public BrowserActionsIntent build() {
        this.mIntent.setData(this.mUri);
        this.mIntent.putExtra("androidx.browser.browseractions.extra.TYPE", this.mType);
        this.mIntent.putParcelableArrayListExtra("androidx.browser.browseractions.extra.MENU_ITEMS", this.mMenuItems);
        PendingIntent mOnItemSelectedPendingIntent = PendingIntent.getActivity(this.mContext, 0, new Intent(), 0);
        this.mIntent.putExtra("androidx.browser.browseractions.APP_ID", mOnItemSelectedPendingIntent);
        mOnItemSelectedPendingIntent = this.mOnItemSelectedPendingIntent;
        if (mOnItemSelectedPendingIntent != null) {
            this.mIntent.putExtra("androidx.browser.browseractions.extra.SELECTED_ACTION_PENDING_INTENT", mOnItemSelectedPendingIntent);
        }

        BrowserServiceFileProvider.grantReadPermission(this.mIntent, this.mImageUris, this.mContext);
        return new BrowserActionsIntent(this.mIntent);
    }

    public BrowserActionsIntent$Builder setCustomItems(ArrayList arrayList) {
        if (arrayList.size() > 5) {
            throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
        } else {
            for (int index = 0; index < arrayList.size(); index++) {
                if (TextUtils.isEmpty(((BrowserActionItem)arrayList.get(index)).getTitle()) || ((BrowserActionItem)arrayList.get(index)).getAction() == null) {
                    throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
                }

                this.mMenuItems.add(this.getBundleFromItem((BrowserActionItem)arrayList.get(index)));
                if (((BrowserActionItem)arrayList.get(index)).getIconUri() != null) {
                    this.mImageUris.add(((BrowserActionItem)arrayList.get(index)).getIconUri());
                }
            }

            return this;
        }
    }

    public BrowserActionsIntent$Builder setCustomItems(BrowserActionItem... value) {
        return this.setCustomItems(new ArrayList(Arrays.asList(value)));
    }

    public BrowserActionsIntent$Builder setOnItemSelectedAction(PendingIntent mOnItemSelectedPendingIntent) {
        this.mOnItemSelectedPendingIntent = mOnItemSelectedPendingIntent;
        return this;
    }

    public BrowserActionsIntent$Builder setUrlType(int mType) {
        this.mType = mType;
        return this;
    }
}
