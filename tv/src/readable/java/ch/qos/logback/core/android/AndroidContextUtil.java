package ch.qos.logback.core.android;

import android.content.ContextWrapper;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Environment;
import ch.qos.logback.classic.LoggerContext;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

public class AndroidContextUtil {
    private ContextWrapper context;

    public AndroidContextUtil() {
        this(getContext());
    }

    public AndroidContextUtil(ContextWrapper context) {
        this.context = context;
    }

    private String absPath(File file) {
        String absolutePath;
        if (file != null) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = "";
        }

        return absolutePath;
    }

    private static ContextWrapper getContext() {
        try {
            Class type = Class.forName("android.app.AppGlobals");
            return (ContextWrapper)type.getDeclaredMethod("getInitialApplication", null).invoke(type, null);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | ClassNotFoundException classNotFoundException) {
            return null;
        }
    }

    public String getCacheDirectoryPath() {
        ContextWrapper context = this.context;
        String text;
        if (context != null) {
            text = this.absPath(context.getCacheDir());
        } else {
            text = "";
        }

        return text;
    }

    public String getDatabaseDirectoryPath() {
        ContextWrapper context = this.context;
        String databasePath;
        if (context != null && context.getDatabasePath("x") != null) {
            databasePath = this.context.getDatabasePath("x").getParent();
        } else {
            databasePath = "";
        }

        return databasePath;
    }

    public String getDatabasePath(String text) {
        ContextWrapper context = this.context;
        if (context != null) {
            text = this.absPath(context.getDatabasePath(text));
        } else {
            text = "";
        }

        return text;
    }

    public String getExternalCacheDirectoryPath() {
        ContextWrapper context = this.context;
        String text;
        if (context != null) {
            text = this.absPath(context.getExternalCacheDir());
        } else {
            text = "";
        }

        return text;
    }

    public String getExternalFilesDirectoryPath() {
        ContextWrapper context = this.context;
        String text;
        if (context != null) {
            text = this.absPath(context.getExternalFilesDir(null));
        } else {
            text = "";
        }

        return text;
    }

    public String getExternalStorageDirectoryPath() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public String getFilesDirectoryPath() {
        ContextWrapper context = this.context;
        String text;
        if (context != null) {
            text = this.absPath(context.getFilesDir());
        } else {
            text = "";
        }

        return text;
    }

    public String getMountedExternalStorageDirectoryPath() {
        String externalStorageState = Environment.getExternalStorageState();
        if (!externalStorageState.equals("mounted") && !externalStorageState.equals("mounted_ro")) {
            externalStorageState = null;
        } else {
            externalStorageState = this.absPath(Environment.getExternalStorageDirectory());
        }

        return externalStorageState;
    }

    public String getNoBackupFilesDirectoryPath() {
        ContextWrapper context = this.context;
        String text;
        if (context != null) {
            text = this.absPath(context.getNoBackupFilesDir());
        } else {
            text = "";
        }

        return text;
    }

    public String getPackageName() {
        ContextWrapper context = this.context;
        String packageName;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = "";
        }

        return packageName;
    }

    public String getVersionCode() {
        ContextWrapper context = this.context;
        String text = "";
        String text2 = text;
        if (context != null) {
            try {
                PackageInfo packageManager = context.getPackageManager().getPackageInfo(this.getPackageName(), 0);
                StringBuilder builder = new StringBuilder();
                builder.append("");
                builder.append(packageManager.versionCode);
                text2 = builder.toString();
            } catch (NameNotFoundException nameNotFoundException) {
                text2 = text;
            }
        }

        return text2;
    }

    public String getVersionName() {
        String text;
        String packageManager;
        label20: {
            ContextWrapper context = this.context;
            text = "";
            if (context != null) {
                try {
                    packageManager = context.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionName;
                    break label20;
                } catch (NameNotFoundException nameNotFoundException) {
                }
            }

            packageManager = "";
        }

        if (packageManager != null) {
            text = packageManager;
        }

        return text;
    }

    public void setupProperties(LoggerContext loggerContext) {
        Properties properties = new Properties();
        properties.setProperty("DATA_DIR", this.getFilesDirectoryPath());
        String mountedExternalStorageDirectoryPath = this.getMountedExternalStorageDirectoryPath();
        if (mountedExternalStorageDirectoryPath != null) {
            properties.setProperty("EXT_DIR", mountedExternalStorageDirectoryPath);
        }

        properties.setProperty("PACKAGE_NAME", this.getPackageName());
        properties.setProperty("VERSION_CODE", this.getVersionCode());
        properties.setProperty("VERSION_NAME", this.getVersionName());
        loggerContext.putProperties(properties);
    }
}
