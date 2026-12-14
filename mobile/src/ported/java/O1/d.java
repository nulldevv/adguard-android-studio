package O1;

/** ThemedActivity.kt */
public abstract class d extends androidx.appcompat.app.AppCompatActivity {
    public d() {
        super();
    }

    public void attachBaseContext(android.content.Context newBase) {
        kotlin.jvm.internal.p.g((Object) newBase, "newBase");
        O1.a item = O1.a.a;
        android.content.Context context = item.a(newBase);
        super.attachBaseContext(context);
    }

    public void onCreate(android.os.Bundle bundle) {
        int value = this.q();
        this.setTheme(value);
        android.content.Context context = y3.a.a((android.content.Context) this);
        if (context == null) {
            super.onCreate(bundle);
            return;
        }
        int value2 = this.q();
        context.setTheme(value2);
        super.onCreate(bundle);
    }

    public abstract int q();
}
