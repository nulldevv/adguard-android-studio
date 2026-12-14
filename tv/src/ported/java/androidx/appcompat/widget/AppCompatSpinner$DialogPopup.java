package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$DialogPopup implements androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup, android.content.DialogInterface.OnClickListener {
    private android.widget.ListAdapter mListAdapter;
    androidx.appcompat.app.AlertDialog mPopup;
    private CharSequence mPrompt;
    final androidx.appcompat.widget.AppCompatSpinner this$0;

    public AppCompatSpinner$DialogPopup(androidx.appcompat.widget.AppCompatSpinner appCompatSpinner) {
        this.this$0 = appCompatSpinner;
    }

    public void dismiss() {
        androidx.appcompat.app.AlertDialog alertDialog = this.mPopup;
        if (alertDialog == null) {
            return;
        }
        ((androidx.appcompat.app.AppCompatDialog) alertDialog).dismiss();
        this.mPopup = null;
    }

    public android.graphics.drawable.Drawable getBackground() {
        return null;
    }

    public CharSequence getHintText() {
        return this.mPrompt;
    }

    public int getHorizontalOffset() {
        return 0;
    }

    public int getHorizontalOriginalOffset() {
        return 0;
    }

    public int getVerticalOffset() {
        return 0;
    }

    public boolean isShowing() {
        androidx.appcompat.app.AlertDialog alertDialog = this.mPopup;
        if (alertDialog == null) {
            return false;
        }
        boolean flag = ((android.app.Dialog) alertDialog).isShowing();
        return flag;
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value) {
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner = this.this$0;
        ((android.widget.AdapterView) appCompatSpinner).setSelection(value);
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner2 = this.this$0;
        android.widget.AdapterView.OnItemClickListener onItemClickListener = ((android.widget.AdapterView) appCompatSpinner2).getOnItemClickListener();
        if (onItemClickListener == null) {
            this.dismiss();
            return;
        }
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner3 = this.this$0;
        android.widget.ListAdapter listAdapter = this.mListAdapter;
        long value2 = ((android.widget.Adapter) listAdapter).getItemId(value);
        ((android.widget.AdapterView) appCompatSpinner3).performItemClick((android.view.View) null, value, value2);
        this.dismiss();
    }

    public void setAdapter(android.widget.ListAdapter listAdapter) {
        this.mListAdapter = listAdapter;
    }

    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
        io.sentry.android.core.w0.d("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    public void setHorizontalOffset(int value) {
        io.sentry.android.core.w0.d("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    public void setHorizontalOriginalOffset(int value) {
        io.sentry.android.core.w0.d("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    public void setPromptText(CharSequence charSequence) {
        this.mPrompt = charSequence;
    }

    public void setVerticalOffset(int value) {
        io.sentry.android.core.w0.d("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    public void show(int value, int value2) {
        android.widget.ListAdapter listAdapter = this.mListAdapter;
        if (listAdapter != null) {
            androidx.appcompat.widget.AppCompatSpinner appCompatSpinner = this.this$0;
            android.content.Context context = appCompatSpinner.getPopupContext();
            androidx.appcompat.app.AlertDialog$Builder builder = new androidx.appcompat.app.AlertDialog$Builder(context);
            CharSequence charSequence = this.mPrompt;
            if (charSequence == null) {
                android.widget.ListAdapter listAdapter2 = this.mListAdapter;
                androidx.appcompat.widget.AppCompatSpinner appCompatSpinner2 = this.this$0;
                int value3 = ((android.widget.AdapterView) appCompatSpinner2).getSelectedItemPosition();
                androidx.appcompat.app.AlertDialog$Builder builder2 = builder.setSingleChoiceItems(listAdapter2, value3, (android.content.DialogInterface.OnClickListener) this);
                androidx.appcompat.app.AlertDialog alertDialog = builder2.create();
                this.mPopup = alertDialog;
                android.widget.ListView listView = alertDialog.getListView();
                ((android.view.View) listView).setTextDirection(value);
                ((android.view.View) listView).setTextAlignment(value2);
                androidx.appcompat.app.AlertDialog alertDialog2 = this.mPopup;
                ((android.app.Dialog) alertDialog2).show();
                return;
            }
            builder.setTitle(charSequence);
            android.widget.ListAdapter listAdapter3 = this.mListAdapter;
            androidx.appcompat.widget.AppCompatSpinner appCompatSpinner3 = this.this$0;
            int value4 = ((android.widget.AdapterView) appCompatSpinner3).getSelectedItemPosition();
            androidx.appcompat.app.AlertDialog$Builder builder3 = builder.setSingleChoiceItems(listAdapter3, value4, (android.content.DialogInterface.OnClickListener) this);
            androidx.appcompat.app.AlertDialog alertDialog3 = builder3.create();
            this.mPopup = alertDialog3;
            android.widget.ListView listView2 = alertDialog3.getListView();
            ((android.view.View) listView2).setTextDirection(value);
            ((android.view.View) listView2).setTextAlignment(value2);
            androidx.appcompat.app.AlertDialog alertDialog4 = this.mPopup;
            ((android.app.Dialog) alertDialog4).show();
            return;
        }
    }
}
