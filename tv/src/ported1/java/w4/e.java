package w4;

/** NumberDegreeUnit.kt */
public enum e implements u4.c {
    Units,
    Thousands,
    TenThousands,
    HundredThousands,
    Millions,
    TenMillions,
    HundredMillions,
    Billions;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return w4.e.$ENTRIES;
    }
}
