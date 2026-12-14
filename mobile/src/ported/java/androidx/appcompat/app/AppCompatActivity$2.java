package androidx.appcompat.app;

/** AppCompatActivity.java */
class AppCompatActivity$2 implements androidx.activity.contextaware.OnContextAvailableListener {
    final androidx.appcompat.app.AppCompatActivity this$0;

    public AppCompatActivity$2(androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        this.this$0 = appCompatActivity;
    }

    public void onContextAvailable(android.content.Context context) {
        androidx.appcompat.app.AppCompatActivity appCompatActivity = this.this$0;
        androidx.appcompat.app.AppCompatDelegate appCompatDelegate = appCompatActivity.getDelegate();
        appCompatDelegate.installViewFactory();
        androidx.appcompat.app.AppCompatActivity appCompatActivity2 = this.this$0;
        androidx.savedstate.SavedStateRegistry savedStateRegistry = ((androidx.activity.ComponentActivity) appCompatActivity2).getSavedStateRegistry();
        android.os.Bundle bundle = savedStateRegistry.consumeRestoredStateForKey("androidx:appcompat");
        appCompatDelegate.onCreate(bundle);
    }
}
