package ch.qos.logback.core.rolling.helper;

public class DefaultFileProvider implements ch.qos.logback.core.rolling.helper.FileProvider {
    public DefaultFileProvider() {}

    public boolean deleteFile(java.io.File file) {
        return file.delete();
    }

    public boolean exists(java.io.File file) {
        return file.exists();
    }

    public boolean isDirectory(java.io.File file) {
        return file.isDirectory();
    }

    public long length(java.io.File file) {
        return file.length();
    }

    public String[] list(java.io.File file, java.io.FilenameFilter filenameFilter) {
        return file.list(filenameFilter);
    }

    public java.io.File[] listFiles(java.io.File file, java.io.FilenameFilter filenameFilter) {
        return file.listFiles(filenameFilter);
    }
}
