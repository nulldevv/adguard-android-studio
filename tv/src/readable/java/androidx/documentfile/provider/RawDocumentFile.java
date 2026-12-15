package androidx.documentfile.provider;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import io.sentry.android.core.w0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

class RawDocumentFile extends DocumentFile {
    private File mFile;

    public RawDocumentFile(DocumentFile documentFile, File mFile) {
        super(documentFile);
        this.mFile = mFile;
    }

    private static boolean deleteContents(File file) {
        File[] values = file.listFiles();
        boolean flag = true;
        boolean flag2 = true;
        if (values != null) {
            int number = values.length;
            int number2 = 0;

            while (true) {
                flag = flag2;
                if (number2 >= number) {
                    break;
                }

                File file2 = values[number2];
                flag = flag2;
                if (file2.isDirectory()) {
                    flag = flag2 & deleteContents(file2);
                }

                flag2 = flag;
                if (!file2.delete()) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("Failed to delete ");
                    builder.append(file2);
                    w0.f("DocumentFile", builder.toString());
                    flag2 = false;
                }

                number2++;
            }
        }

        return flag;
    }

    private static String getTypeForName(String singleton) {
        int number = singleton.lastIndexOf(46);
        if (number >= 0) {
            singleton = singleton.substring(number + 1).toLowerCase();
            singleton = MimeTypeMap.getSingleton().getMimeTypeFromExtension(singleton);
            if (singleton != null) {
                return singleton;
            }
        }

        return "application/octet-stream";
    }

    public boolean canRead() {
        return this.mFile.canRead();
    }

    public boolean canWrite() {
        return this.mFile.canWrite();
    }

    public DocumentFile createDirectory(String text) {
        File file = new File(this.mFile, text);
        return !file.isDirectory() && !file.mkdir() ? null : new RawDocumentFile(this, file);
    }

    public DocumentFile createFile(String text, String text2) {
        String singleton = MimeTypeMap.getSingleton().getExtensionFromMimeType(text);
        text = text2;
        if (singleton != null) {
            StringBuilder builder = new StringBuilder();
            builder.append(text2);
            builder.append(".");
            builder.append(singleton);
            text = builder.toString();
        }

        File file = new File(this.mFile, text);

        try {
            file.createNewFile();
            return new RawDocumentFile(this, file);
        } catch (IOException iOException) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("Failed to createFile: ");
            builder2.append(iOException);
            w0.f("DocumentFile", builder2.toString());
            return null;
        }
    }

    public boolean delete() {
        deleteContents(this.mFile);
        return this.mFile.delete();
    }

    public boolean exists() {
        return this.mFile.exists();
    }

    public String getName() {
        return this.mFile.getName();
    }

    public String getType() {
        return this.mFile.isDirectory() ? null : getTypeForName(this.mFile.getName());
    }

    public Uri getUri() {
        return Uri.fromFile(this.mFile);
    }

    public boolean isDirectory() {
        return this.mFile.isDirectory();
    }

    public boolean isFile() {
        return this.mFile.isFile();
    }

    public boolean isVirtual() {
        return false;
    }

    public long lastModified() {
        return this.mFile.lastModified();
    }

    public long length() {
        return this.mFile.length();
    }

    public DocumentFile[] listFiles() {
        ArrayList arrayList = new ArrayList();
        File[] values = this.mFile.listFiles();
        if (values != null) {
            int number = values.length;

            for (int index = 0; index < number; index++) {
                arrayList.add(new RawDocumentFile(this, values[index]));
            }
        }

        return (DocumentFile[])arrayList.toArray(new DocumentFile[arrayList.size()]);
    }

    public boolean renameTo(String text) {
        File file = new File(this.mFile.getParentFile(), text);
        if (this.mFile.renameTo(file)) {
            this.mFile = file;
            return true;
        } else {
            return false;
        }
    }
}
