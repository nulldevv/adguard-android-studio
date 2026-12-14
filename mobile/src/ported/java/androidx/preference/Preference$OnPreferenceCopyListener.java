package androidx.preference;

/** Preference.java */
class Preference$OnPreferenceCopyListener implements android.view.View.OnCreateContextMenuListener, android.view.MenuItem.OnMenuItemClickListener {
    private final androidx.preference.Preference mPreference;

    public Preference$OnPreferenceCopyListener(androidx.preference.Preference preference) {
        this.mPreference = preference;
    }

    public void onCreateContextMenu(android.view.ContextMenu contextMenu, android.view.View view, android.view.ContextMenu.ContextMenuInfo contextMenuInfo) {
        androidx.preference.Preference preference = this.mPreference;
        CharSequence charSequence = preference.getSummary();
        androidx.preference.Preference preference2 = this.mPreference;
        boolean flag = preference2.isCopyingEnabled();
        if (!flag) {
            return;
        }
        boolean flag2 = android.text.TextUtils.isEmpty(charSequence);
        if (!flag2) {
            contextMenu.setHeaderTitle(charSequence);
            int value = androidx.preference.R.string.copy;
            android.view.MenuItem menuItem = ((android.view.Menu) contextMenu).add(0, 0, 0, value);
            menuItem.setOnMenuItemClickListener((android.view.MenuItem.OnMenuItemClickListener) this);
            return;
        }
    }

    public boolean onMenuItemClick(android.view.MenuItem menuItem) {
        androidx.preference.Preference preference = this.mPreference;
        android.content.Context context = preference.getContext();
        Object object = context.getSystemService("clipboard");
        android.content.ClipboardManager clipboardManager = (android.content.ClipboardManager) object;
        androidx.preference.Preference preference2 = this.mPreference;
        CharSequence charSequence = preference2.getSummary();
        android.content.ClipData clipData = android.content.ClipData.newPlainText((CharSequence) "Preference", charSequence);
        clipboardManager.setPrimaryClip(clipData);
        androidx.preference.Preference preference3 = this.mPreference;
        android.content.Context context2 = preference3.getContext();
        androidx.preference.Preference preference4 = this.mPreference;
        android.content.Context context3 = preference4.getContext();
        int value = androidx.preference.R.string.preference_copied;
        Object[] array = new Object[] {charSequence};
        String text = context3.getString(value, array);
        android.widget.Toast toast = android.widget.Toast.makeText(context2, (CharSequence) text, 0);
        toast.show();
        return true;
    }
}
