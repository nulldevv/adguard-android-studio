package ch.qos.logback.core.rolling.helper;

public interface FileProvider {
    boolean deleteFile(java.io.File file);

    boolean exists(java.io.File file);

    boolean isDirectory(java.io.File file);

    long length(java.io.File file);

    String[] list(java.io.File file, java.io.FilenameFilter filenameFilter);

    java.io.File[] listFiles(java.io.File file, java.io.FilenameFilter filenameFilter);
}
