package D1;

/** ThemedActivity.kt */
public abstract class c extends androidx.appcompat.app.AppCompatActivity {
    public c() {
        super();
    }

    public void attachBaseContext(android.content.Context newBase) {
        kotlin.jvm.internal.p.f((Object) newBase, "newBase");
        D1.a item = D1.a.a;
        android.content.Context context = item.a(newBase);
        super.attachBaseContext(context);
    }

    public abstract int j();

    public void onCreate(android.os.Bundle bundle) {
        int value = this.j();
        this.setTheme(value);
        android.content.Context context = B2.a.a((android.content.Context) this);
        if (context == null) {
            super.onCreate(bundle);
            return;
        }
        int value2 = this.j();
        context.setTheme(value2);
        super.onCreate(bundle);
    }
}
