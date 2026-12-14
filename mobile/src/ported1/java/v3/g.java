package v3;

/** DIRequisite.android.kt */
public class g {
    public final String a;
    public final android.content.Context b;

    public g(String prefsName, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) prefsName, "prefsName");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = prefsName;
        boolean flag = context instanceof android.app.Application;
        if (!flag) {
            if (0 == 0) {
                android.content.Context context2 = context.getApplicationContext();
                kotlin.jvm.internal.p.f((Object) context2, "getApplicationContext(...)");
                this.b = context2;
                return;
            }
            this.b = null;
            return;
        }
        android.app.Application application = (android.app.Application) context;
        if (application == null) {
            android.content.Context context3 = context.getApplicationContext();
            kotlin.jvm.internal.p.f((Object) context3, "getApplicationContext(...)");
            this.b = context3;
            return;
        }
        this.b = application;
    }

    public final android.content.Context a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
