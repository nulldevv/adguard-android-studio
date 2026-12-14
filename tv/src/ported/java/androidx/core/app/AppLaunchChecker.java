package androidx.core.app;

/** AppLaunchChecker.java */
public class AppLaunchChecker {
    private static final String KEY_STARTED_FROM_LAUNCHER = "startedFromLauncher";
    private static final String SHARED_PREFS_NAME = "android.support.AppLaunchChecker";

    public AppLaunchChecker() {}

    public static boolean hasStartedFromLauncher(android.content.Context context) {
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("android.support.AppLaunchChecker", 0);
        return sharedPreferences.getBoolean("startedFromLauncher", false);
    }

    public static void onActivityCreate(android.app.Activity activity) {
        android.content.SharedPreferences sharedPreferences = ((android.content.Context) activity).getSharedPreferences("android.support.AppLaunchChecker", 0);
        boolean flag = sharedPreferences.getBoolean("startedFromLauncher", false);
        if (!flag) {
            android.content.Intent intent = activity.getIntent();
            if (intent != null) {
                String text = intent.getAction();
                boolean flag2 = "android.intent.action.MAIN".equals((Object) text);
                if (!flag2) {
                    return;
                }
                boolean flag3 = intent.hasCategory("android.intent.category.LAUNCHER");
                if (flag3) {
                    android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
                    android.content.SharedPreferences.Editor editor2 = editor.putBoolean("startedFromLauncher", true);
                    editor2.apply();
                    return;
                }
                boolean flag4 = intent.hasCategory("android.intent.category.LEANBACK_LAUNCHER");
                if (!flag4) {
                    return;
                }
                android.content.SharedPreferences.Editor editor3 = sharedPreferences.edit();
                android.content.SharedPreferences.Editor editor4 = editor3.putBoolean("startedFromLauncher", true);
                editor4.apply();
                return;
            }
            return;
        }
    }
}
