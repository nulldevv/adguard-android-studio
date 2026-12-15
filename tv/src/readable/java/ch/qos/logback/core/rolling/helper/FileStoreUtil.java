package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.rolling.RolloverFailure;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Path;

public class FileStoreUtil {
    static final String FILES_CLASS_STR = "java.nio.file.Files";
    static final String PATH_CLASS_STR = "java.nio.file.Path";

    public static boolean areOnSameFileStore(File file, File file2) {
        if (file.exists()) {
            if (file2.exists()) {
                try {
                    Class type = Class.forName("java.nio.file.Files");
                    Method method = File.class.getMethod("toPath", null);
                    Method method2 = type.getMethod("getFileStore", Path.class);
                    Object value = method.invoke(file, null);
                    Object value2 = method.invoke(file2, null);
                    return method2.invoke(null, value).equals(method2.invoke(null, value2));
                } catch (Exception error) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("Failed to check file store equality for [");
                    builder.append(file);
                    builder.append("] and [");
                    builder.append(file2);
                    builder.append("]");
                    throw new RolloverFailure(builder.toString(), error);
                }
            } else {
                StringBuilder builder2 = new StringBuilder();
                builder2.append("File [");
                builder2.append(file2);
                builder2.append("] does not exist.");
                throw new IllegalArgumentException(builder2.toString());
            }
        } else {
            StringBuilder builder3 = new StringBuilder();
            builder3.append("File [");
            builder3.append(file);
            builder3.append("] does not exist.");
            throw new IllegalArgumentException(builder3.toString());
        }
    }
}
