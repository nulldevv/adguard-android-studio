package i;

/** ApkDownloadingProgress.kt */
public enum a$b$a {
    EmptyFilePath,
    FileNotDeleted,
    Canceled,
    EmptyFileUri,
    InvalidApk,
    FileOperationFailed;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return i.a$b$a.$ENTRIES;
    }
}
