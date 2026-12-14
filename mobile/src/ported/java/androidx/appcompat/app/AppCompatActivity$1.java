package androidx.appcompat.app;

/** AppCompatActivity.java */
class AppCompatActivity$1 implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    final androidx.appcompat.app.AppCompatActivity this$0;

    public AppCompatActivity$1(androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        this.this$0 = appCompatActivity;
    }

    public android.os.Bundle saveState() {
        android.os.Bundle bundle = new android.os.Bundle();
        androidx.appcompat.app.AppCompatActivity appCompatActivity = this.this$0;
        androidx.appcompat.app.AppCompatDelegate appCompatDelegate = appCompatActivity.getDelegate();
        appCompatDelegate.onSaveInstanceState(bundle);
        return bundle;
    }
}
