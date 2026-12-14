package v4;

/** InformationQuantityUnit.kt */
public enum c implements u4.c {
    Bytes,
    Kilobytes,
    Megabytes,
    Gigabytes,
    Terabytes,
    Petabytes;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return v4.c.$ENTRIES;
    }
}
