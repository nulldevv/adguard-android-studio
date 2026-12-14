package C;

/** ExtensionDownloader.kt */
public enum b$b {
    LocalFileNotFound,
    LocalFileNotAllowedToOpen,
    FileNotDownloaded,
    AllOkay,
    DownloadedFileTooLarge;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return C.b$b.$ENTRIES;
    }
}
