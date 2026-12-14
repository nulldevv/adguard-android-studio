package androidx.preference;

/** Preference.java */
class Preference$1 implements android.view.View.OnClickListener {
    final androidx.preference.Preference this$0;

    public Preference$1(androidx.preference.Preference preference) {
        this.this$0 = preference;
    }

    public void onClick(android.view.View view) {
        androidx.preference.Preference preference = this.this$0;
        preference.performClick(view);
    }
}
