import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import com.google.android.material.color.utilities.MathUtils;
import java.util.Arrays;

public class PortedChecks {
    private static int checks;

    private static void require(boolean value, String test) {
        if (!value) throw new AssertionError(test);
        checks++;
    }

    private static void expectArgumentError(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Invalid input accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
    }

    public static void main(String[] args) {
        require(MathUtils.clampInt(-2, 4, -3) == -2, "Lower bound");
        require(MathUtils.clampInt(-2, 4, 5) == 4, "Upper bound");
        require(MathUtils.clampDouble(-2, 4, 2.5) == 2.5, "Within bounds");
        require(MathUtils.sanitizeDegreesDouble(-361.5) == 358.5, "Negative angle");
        require(MathUtils.sanitizeDegreesInt(720) == 0, "Full rotations");
        require(MathUtils.rotationDirection(1, 359) == -1, "Shortest rotation");
        require(MathUtils.differenceDegrees(350, 10) == 20, "Angle across zero");
        require(MathUtils.lerp(4, 12, 0.25) == 6, "Linear interpolation");
        double[][] matrix = {{2, 3, 5}, {7, 11, 13}, {17, 19, 23}};
        double[] result = MathUtils.matrixMultiply(new double[] {1, 2, 3}, matrix);
        require(Arrays.equals(result, new double[] {23, 68, 124}), "Color transform");
        require(ObjectsCompat.equals(null, null), "Two nulls");
        require(!ObjectsCompat.equals("a", null), "One null");
        require(ObjectsCompat.hashCode(null) == 0, "Hash of null");
        require(Preconditions.checkArgumentInRange(7, 0, 7, "limit") == 7, "Inclusive range");
        expectArgumentError(() -> Preconditions.checkArgumentInRange(-1, 0, 7, "limit"));
        expectArgumentError(() -> Preconditions.checkArgumentFinite(Float.NaN, "scale"));
        expectArgumentError(() -> Preconditions.checkFlagsArgument(8, 7));
        var first = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
        var any = TextDirectionHeuristicsCompat.ANYRTL_LTR;
        require(!first.isRtl("A\u05d0", 0, 2), "First character is Latin");
        require(first.isRtl("A\u05d0", 1, 1), "Offset into Hebrew text");
        require(any.isRtl("A\u05d0", 0, 2), "Mixed content includes RTL");
        require(!any.isRtl("A\u05d0", 0, 1), "Ignore content outside range");
        require(first.isRtl("1 \u0627", 0, 3), "Skip neutral characters");
        require(first.isRtl("\u202bA", 0, 2), "Right-to-left embedding");
        require(!first.isRtl("\u202d\u05d0", 0, 2), "Left-to-right override");
        require(TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL.isRtl("", 0, 0), "Default for empty text");
        expectArgumentError(() -> first.isRtl("A", 0, 2));
        expectArgumentError(() -> any.isRtl("A", -1, 1));
        System.out.println(checks + " ported Java checks passed");
    }
}
