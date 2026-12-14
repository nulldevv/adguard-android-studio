package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$2 implements androidx.core.view.MenuProvider {
    final androidx.fragment.app.FragmentManager this$0;

    public FragmentManager$2(androidx.fragment.app.FragmentManager fragmentManager) {
        this.this$0 = fragmentManager;
    }

    public void onCreateMenu(android.view.Menu menu, android.view.MenuInflater menuInflater) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        fragmentManager.dispatchCreateOptionsMenu(menu, menuInflater);
    }

    public void onMenuClosed(android.view.Menu menu) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        fragmentManager.dispatchOptionsMenuClosed(menu);
    }

    public boolean onMenuItemSelected(android.view.MenuItem menuItem) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        return fragmentManager.dispatchOptionsItemSelected(menuItem);
    }

    public void onPrepareMenu(android.view.Menu menu) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        fragmentManager.dispatchPrepareOptionsMenu(menu);
    }
}
