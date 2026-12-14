package androidx.fragment.app;

/** FragmentTabHost.java */
final class FragmentTabHost$TabInfo {
    final android.os.Bundle args;
    final Class clss;
    androidx.fragment.app.Fragment fragment;
    final String tag;

    public FragmentTabHost$TabInfo(String text, Class type, android.os.Bundle bundle) {
        this.tag = text;
        this.clss = type;
        this.args = bundle;
    }
}
