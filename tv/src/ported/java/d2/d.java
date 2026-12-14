package d2;

/** AppStoreDetectorImpl.kt */
public final class d implements d2.c {
    public static final d2.d$a b;
    public final android.content.Context a;

    static {
        d2.d$a item = new d2.d$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public d(android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.a = context;
    }

    public boolean a() {
        boolean flag = this.c();
        if (!flag) {
            return false;
        }
        boolean flag2 = this.b();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        android.content.Context context = this.a;
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        android.content.Intent intent = packageManager.getLaunchIntentForPackage("com.android.vending");
        if (intent != null) {
            android.content.pm.ResolveInfo resolveInfo = packageManager.resolveActivity(intent, 0);
            if (resolveInfo != null) {
                android.content.pm.ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo == null) {
                    return false;
                }
                boolean flag = activityInfo.enabled;
                if (flag != true) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c() {
        W2.c item = W2.c.a;
        android.content.Context context = this.a;
        return item.j(context, "com.android.vending");
    }
}
