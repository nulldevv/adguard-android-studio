package androidx.appcompat.app;

/** NavItemSelectedListener.java */
class NavItemSelectedListener implements android.widget.AdapterView.OnItemSelectedListener {
    private final androidx.appcompat.app.ActionBar$OnNavigationListener mListener;

    public NavItemSelectedListener(androidx.appcompat.app.ActionBar$OnNavigationListener onNavigationListener) {
        this.mListener = onNavigationListener;
    }

    public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.appcompat.app.ActionBar$OnNavigationListener onNavigationListener = this.mListener;
        if (onNavigationListener == null) {
            return;
        }
        onNavigationListener.onNavigationItemSelected(value, value2);
    }

    public void onNothingSelected(android.widget.AdapterView adapterView) {

    }
}
