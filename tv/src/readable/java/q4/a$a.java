package q4;

import com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity;

/** AbstractTextBlockWrapper.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$a {
    private a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[TextBlockGravity.values().length];

        try {
            caseByOrdinal[TextBlockGravity.Top.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[TextBlockGravity.Center.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[TextBlockGravity.Bottom.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[TextBlockGravity.TopOrSingleTitleCenter.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
