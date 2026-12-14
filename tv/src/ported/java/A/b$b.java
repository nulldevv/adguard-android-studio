package A;

/** ExtensionDownloader.kt */
public enum b$b {
    LocalFileNotFound,
    LocalFileNotAllowedToOpen,
    FileNotDownloaded,
    AllOkay,
    DownloadedFileTooLarge;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return A.b$b.$ENTRIES;
    }
}
