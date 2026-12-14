package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$DropDownAdapter implements android.widget.ListAdapter, android.widget.SpinnerAdapter {
    private android.widget.SpinnerAdapter mAdapter;
    private android.widget.ListAdapter mListAdapter;

    public AppCompatSpinner$DropDownAdapter(android.widget.SpinnerAdapter spinnerAdapter, android.content.res.Resources.Theme theme) {
        this.mAdapter = spinnerAdapter;
        boolean flag = spinnerAdapter instanceof android.widget.ListAdapter;
        if (!flag) {
            if (theme == null) {
                return;
            }
            boolean flag2 = spinnerAdapter instanceof android.widget.ThemedSpinnerAdapter;
            if (!flag2) {
                boolean flag3 = spinnerAdapter instanceof androidx.appcompat.widget.ThemedSpinnerAdapter;
                if (!flag3) {
                    return;
                }
                androidx.appcompat.widget.ThemedSpinnerAdapter themedSpinnerAdapter = (androidx.appcompat.widget.ThemedSpinnerAdapter) spinnerAdapter;
                android.content.res.Resources.Theme theme2 = themedSpinnerAdapter.getDropDownViewTheme();
                if (theme2 != null) {
                    return;
                }
                themedSpinnerAdapter.setDropDownViewTheme(theme);
                return;
            }
            android.widget.ThemedSpinnerAdapter themedSpinnerAdapter2 = (android.widget.ThemedSpinnerAdapter) spinnerAdapter;
            androidx.appcompat.widget.AppCompatSpinner$Api23Impl.setDropDownViewTheme(themedSpinnerAdapter2, theme);
            return;
        }
        android.widget.ListAdapter listAdapter = (android.widget.ListAdapter) spinnerAdapter;
        this.mListAdapter = listAdapter;
        if (theme == null) {
            return;
        }
        boolean flag4 = spinnerAdapter instanceof android.widget.ThemedSpinnerAdapter;
        if (!flag4) {
            boolean flag5 = spinnerAdapter instanceof androidx.appcompat.widget.ThemedSpinnerAdapter;
            if (!flag5) {
                return;
            }
            androidx.appcompat.widget.ThemedSpinnerAdapter themedSpinnerAdapter3 = (androidx.appcompat.widget.ThemedSpinnerAdapter) spinnerAdapter;
            android.content.res.Resources.Theme theme3 = themedSpinnerAdapter3.getDropDownViewTheme();
            if (theme3 != null) {
                return;
            }
            themedSpinnerAdapter3.setDropDownViewTheme(theme);
            return;
        }
        android.widget.ThemedSpinnerAdapter themedSpinnerAdapter4 = (android.widget.ThemedSpinnerAdapter) spinnerAdapter;
        androidx.appcompat.widget.AppCompatSpinner$Api23Impl.setDropDownViewTheme(themedSpinnerAdapter4, theme);
    }

    public boolean areAllItemsEnabled() {
        android.widget.ListAdapter listAdapter = this.mListAdapter;
        if (listAdapter == null) {
            return true;
        }
        return listAdapter.areAllItemsEnabled();
    }

    public int getCount() {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter != null) {
            return ((android.widget.Adapter) spinnerAdapter).getCount();
        }
        return 0;
    }

    public android.view.View getDropDownView(int value, android.view.View view, android.view.ViewGroup viewGroup) {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter != null) {
            return spinnerAdapter.getDropDownView(value, view, viewGroup);
        }
        return null;
    }

    public Object getItem(int value) {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter != null) {
            return ((android.widget.Adapter) spinnerAdapter).getItem(value);
        }
        return null;
    }

    public long getItemId(int value) {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter != null) {
            return ((android.widget.Adapter) spinnerAdapter).getItemId(value);
        }
        return -1L;
    }

    public int getItemViewType(int value) {
        return 0;
    }

    public android.view.View getView(int value, android.view.View view, android.view.ViewGroup viewGroup) {
        return this.getDropDownView(value, view, viewGroup);
    }

    public int getViewTypeCount() {
        return 1;
    }

    public boolean hasStableIds() {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter == null) {
            return false;
        }
        boolean flag = ((android.widget.Adapter) spinnerAdapter).hasStableIds();
        if (!flag) {
            return false;
        }
        return true;
    }

    public boolean isEmpty() {
        int value = this.getCount();
        if (value != 0) {
            return false;
        }
        return true;
    }

    public boolean isEnabled(int value) {
        android.widget.ListAdapter listAdapter = this.mListAdapter;
        if (listAdapter == null) {
            return true;
        }
        return listAdapter.isEnabled(value);
    }

    public void registerDataSetObserver(android.database.DataSetObserver dataSetObserver) {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter == null) {
            return;
        }
        ((android.widget.Adapter) spinnerAdapter).registerDataSetObserver(dataSetObserver);
    }

    public void unregisterDataSetObserver(android.database.DataSetObserver dataSetObserver) {
        android.widget.SpinnerAdapter spinnerAdapter = this.mAdapter;
        if (spinnerAdapter == null) {
            return;
        }
        ((android.widget.Adapter) spinnerAdapter).unregisterDataSetObserver(dataSetObserver);
    }
}
