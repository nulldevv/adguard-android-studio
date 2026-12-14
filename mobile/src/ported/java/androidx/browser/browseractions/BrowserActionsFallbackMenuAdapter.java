package androidx.browser.browseractions;

/** BrowserActionsFallbackMenuAdapter.java */
class BrowserActionsFallbackMenuAdapter extends android.widget.BaseAdapter {
    private final android.content.Context mContext;
    private final java.util.List mMenuItems;

    public BrowserActionsFallbackMenuAdapter(java.util.List list, android.content.Context context) {
        super();
        this.mMenuItems = list;
        this.mContext = context;
    }

    public int getCount() {
        java.util.List list = this.mMenuItems;
        return list.size();
    }

    public Object getItem(int value) {
        java.util.List list = this.mMenuItems;
        return list.get(value);
    }

    public long getItemId(int value) {
        return (long) value;
    }

    public android.view.View getView(int value, android.view.View view, android.view.ViewGroup viewGroup) {
        java.util.List list = this.mMenuItems;
        Object object = list.get(value);
        androidx.browser.browseractions.BrowserActionItem browserActionItem = (androidx.browser.browseractions.BrowserActionItem) object;
        if (view != null) {
            Object object2 = view.getTag();
            androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem viewHolderItem = (androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem) object2;
            String text = browserActionItem.getTitle();
            android.widget.TextView textView = viewHolderItem.mText;
            textView.setText((CharSequence) text);
            int value2 = browserActionItem.getIconId();
            if (value2 == 0) {
                android.net.Uri uri = browserActionItem.getIconUri();
                if (uri == null) {
                    android.widget.ImageView imageView = viewHolderItem.mIcon;
                    imageView.setImageBitmap((android.graphics.Bitmap) null);
                    android.widget.ImageView imageView2 = viewHolderItem.mIcon;
                    imageView2.setVisibility(4);
                    return view;
                }
                android.content.Context context = this.mContext;
                android.content.ContentResolver contentResolver = context.getContentResolver();
                android.net.Uri uri2 = browserActionItem.getIconUri();
                a6.a item = androidx.browser.browseractions.BrowserServiceFileProvider.loadBitmap(contentResolver, uri2);
                androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1 item2 = new androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1(this, text, viewHolderItem, item);
                androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$2 item3 = new androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$2(this);
                item.addListener((Runnable) item2, (java.util.concurrent.Executor) item3);
                return view;
            }
            android.content.Context context2 = this.mContext;
            android.content.res.Resources resources = context2.getResources();
            int value3 = browserActionItem.getIconId();
            android.graphics.drawable.Drawable drawable = androidx.core.content.res.ResourcesCompat.getDrawable(resources, value3, (android.content.res.Resources.Theme) null);
            android.widget.ImageView imageView3 = viewHolderItem.mIcon;
            imageView3.setImageDrawable(drawable);
            return view;
        }
        android.content.Context context3 = this.mContext;
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context3);
        int value4 = androidx.browser.R.layout.browser_actions_context_menu_row;
        android.view.View view2 = layoutInflater.inflate(value4, (android.view.ViewGroup) null);
        int value5 = androidx.browser.R.id.browser_actions_menu_item_icon;
        android.view.View view3 = view2.findViewById(value5);
        android.widget.ImageView imageView4 = (android.widget.ImageView) view3;
        int value6 = androidx.browser.R.id.browser_actions_menu_item_text;
        android.view.View view4 = view2.findViewById(value6);
        android.widget.TextView textView2 = (android.widget.TextView) view4;
        if (imageView4 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
            throw illegalStateException;
        }
        if (textView2 == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
            throw illegalStateException2;
        }
        androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem viewHolderItem2 = new androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem(imageView4, textView2);
        view2.setTag((Object) viewHolderItem2);
        String text2 = browserActionItem.getTitle();
        android.widget.TextView textView3 = viewHolderItem2.mText;
        textView3.setText((CharSequence) text2);
        int value7 = browserActionItem.getIconId();
        if (value7 == 0) {
            android.net.Uri uri3 = browserActionItem.getIconUri();
            if (uri3 == null) {
                android.widget.ImageView imageView5 = viewHolderItem2.mIcon;
                imageView5.setImageBitmap((android.graphics.Bitmap) null);
                android.widget.ImageView imageView6 = viewHolderItem2.mIcon;
                imageView6.setVisibility(4);
                return view2;
            }
            android.content.Context context4 = this.mContext;
            android.content.ContentResolver contentResolver2 = context4.getContentResolver();
            android.net.Uri uri4 = browserActionItem.getIconUri();
            a6.a item4 = androidx.browser.browseractions.BrowserServiceFileProvider.loadBitmap(contentResolver2, uri4);
            androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1 item5 = new androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1(this, text2, viewHolderItem2, item4);
            androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$2 item6 = new androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$2(this);
            item4.addListener((Runnable) item5, (java.util.concurrent.Executor) item6);
            return view2;
        }
        android.content.Context context5 = this.mContext;
        android.content.res.Resources resources2 = context5.getResources();
        int value8 = browserActionItem.getIconId();
        android.graphics.drawable.Drawable drawable2 = androidx.core.content.res.ResourcesCompat.getDrawable(resources2, value8, (android.content.res.Resources.Theme) null);
        android.widget.ImageView imageView7 = viewHolderItem2.mIcon;
        imageView7.setImageDrawable(drawable2);
        return view2;
    }
}
