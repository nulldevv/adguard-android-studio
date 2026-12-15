package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class UtcOffsetFormatKt$WhenMappings {
    private UtcOffsetFormatKt$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[WhenToOutput.values().length];

        try {
            caseByOrdinal[WhenToOutput.NEVER.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[WhenToOutput.IF_NONZERO.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[WhenToOutput.ALWAYS.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
