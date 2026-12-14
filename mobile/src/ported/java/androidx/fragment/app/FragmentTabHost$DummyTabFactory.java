package androidx.fragment.app;

/** FragmentTabHost.java */
class FragmentTabHost$DummyTabFactory implements android.widget.TabHost.TabContentFactory {
    private final android.content.Context mContext;

    public FragmentTabHost$DummyTabFactory(android.content.Context context) {
        this.mContext = context;
    }

    public android.view.View createTabContent(String text) {
        android.content.Context context = this.mContext;
        android.view.View view = new android.view.View(context);
        view.setMinimumWidth(0);
        view.setMinimumHeight(0);
        return view;
    }
}
