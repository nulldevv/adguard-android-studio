package kotlinx.datetime.format;

/** DateTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class DateTimeFormatKt$WhenMappings {
    private DateTimeFormatKt$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[Padding.values().length];

        try {
            caseByOrdinal[Padding.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Padding.ZERO.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Padding.SPACE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
