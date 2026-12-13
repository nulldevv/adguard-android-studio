package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.rolling.RolloverFailure;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes.dex */
public class FileStoreUtil {
    static final String FILES_CLASS_STR = "java.nio.file.Files";
    static final String PATH_CLASS_STR = "java.nio.file.Path";

    public static boolean areOnSameFileStore(File file, File file2) {
        if (!file.exists()) {
            throw new IllegalArgumentException("File [" + file + "] does not exist.");
        }
        if (!file2.exists()) {
            throw new IllegalArgumentException("File [" + file2 + "] does not exist.");
        }
        try {
            Class<?> cls = Class.forName(FILES_CLASS_STR);
            Method method = File.class.getMethod("toPath", null);
            Method method2 = cls.getMethod("getFileStore", Path.class);
            return method2.invoke(null, method.invoke(file, null)).equals(method2.invoke(null, method.invoke(file2, null)));
        } catch (Exception e10) {
            throw new RolloverFailure("Failed to check file store equality for [" + file + "] and [" + file2 + "]", e10);
        }
    }
}
