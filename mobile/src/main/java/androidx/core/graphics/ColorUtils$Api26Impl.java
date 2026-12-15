package androidx.core.graphics;

import android.graphics.Color;
import java.util.Objects;

/** ColorUtils.java */
class ColorUtils$Api26Impl {
    private ColorUtils$Api26Impl() {
    }

    public static Color compositeColors(Color color, Color color2) {
        if (!Objects.equals(color.getModel(), color2.getModel())) {
            StringBuilder builder = new StringBuilder();
            builder.append("Color models must match (");
            builder.append(color.getModel());
            builder.append(" vs. ");
            builder.append(color2.getModel());
            builder.append(")");
            throw new IllegalArgumentException(builder.toString());
        } else {
            if (!Objects.equals(color2.getColorSpace(), color.getColorSpace())) {
                color = color.convert(color2.getColorSpace());
            }

            float[] components = color.getComponents();
            float[] components2 = color2.getComponents();
            float amount = color.alpha();
            float amount2 = color2.alpha() * (1.0F - amount);
            int componentCount = color2.getComponentCount() - 1;
            float amount3 = amount + amount2;
            components2[componentCount] = amount3;
            float amount4 = amount2;
            float amount5 = amount;
            if (amount3 > 0.0F) {
                amount5 = amount / amount3;
                amount4 = amount2 / amount3;
            }

            for (int index = 0; index < componentCount; index++) {
                components2[index] = components[index] * amount5 + components2[index] * amount4;
            }

            return Color.valueOf(components2, color2.getColorSpace());
        }
    }
}
