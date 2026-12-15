package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.appcompat.R.attr;
import androidx.appcompat.R.bool;
import androidx.appcompat.R.dimen;
import androidx.appcompat.R.styleable;

public class ActionBarPolicy {
    private Context mContext;

    private ActionBarPolicy(Context mContext) {
        this.mContext = mContext;
    }

    public static ActionBarPolicy get(Context context) {
        return new ActionBarPolicy(context);
    }

    public boolean enableHomeButtonByDefault() {
        boolean flag = this.mContext.getApplicationInfo().targetSdkVersion < 14;

        return flag;
    }

    public int getEmbeddedMenuWidthLimit() {
        return this.mContext.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int getMaxActionButtons() {
        Configuration resources = this.mContext.getResources().getConfiguration();
        int number = resources.screenWidthDp;
        int number2 = resources.screenHeightDp;
        if (resources.smallestScreenWidthDp <= 600 && number <= 600 && (number <= 960 || number2 <= 720) && (number <= 720 || number2 <= 960)) {
            if (number < 500 && (number <= 640 || number2 <= 480) && (number <= 480 || number2 <= 640)) {
                return number >= 360 ? 3 : 2;
            } else {
                return 4;
            }
        } else {
            return 5;
        }
    }

    public int getStackedTabMaxWidth() {
        return this.mContext.getResources().getDimensionPixelSize(dimen.abc_action_bar_stacked_tab_max_width);
    }

    public int getTabContainerHeight() {
        TypedArray typedArray = this.mContext.obtainStyledAttributes(null, styleable.ActionBar, attr.actionBarStyle, 0);
        int layoutDimension = typedArray.getLayoutDimension(styleable.ActionBar_height, 0);
        Resources resources = this.mContext.getResources();
        int number = layoutDimension;
        if (!this.hasEmbeddedTabs()) {
            number = Math.min(layoutDimension, resources.getDimensionPixelSize(dimen.abc_action_bar_stacked_max_height));
        }

        typedArray.recycle();
        return number;
    }

    public boolean hasEmbeddedTabs() {
        return this.mContext.getResources().getBoolean(bool.abc_action_bar_embed_tabs);
    }

    public boolean showsOverflowMenuButton() {
        return true;
    }
}
