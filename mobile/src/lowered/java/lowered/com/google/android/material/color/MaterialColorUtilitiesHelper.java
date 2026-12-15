package lowered.com.google.android.material.color;

/** MaterialColorUtilitiesHelper.java (com.google.android.material.color.MaterialColorUtilitiesHelper) */
public final class MaterialColorUtilitiesHelper {
    /** Ljava/util/Map; */
    public static Object colorResourceIdToColorValue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        i1 = api.com.google.android.material.R$color.material_personalized_color_primary;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.primary;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_primary;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onPrimary;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_primary_inverse;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.primaryInverse;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_primary_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.primaryContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_primary_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onPrimaryContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_secondary;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.secondary;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_secondary;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onSecondary;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_secondary_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.secondaryContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_secondary_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onSecondaryContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_tertiary;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.tertiary;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_tertiary;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onTertiary;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_tertiary_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_tertiary_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onTertiaryContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_background;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.background;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_background;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onBackground;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surface;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_surface;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onSurface;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_variant;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceVariant;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_surface_variant;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onSurfaceVariant;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_inverse;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceInverse;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_surface_inverse;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onSurfaceInverse;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_bright;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceBright;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_dim;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceDim;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_container_low;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceSub1;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_container_high;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceAdd1;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_container_lowest;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceSub2;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_surface_container_highest;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.surfaceAdd2;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_outline;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.outline;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_outline_variant;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.outlineVariant;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_error;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.error;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_error;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onError;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_error_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.errorContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_on_error_container;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.onErrorContainer;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_control_activated;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.controlActivated;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_control_normal;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.controlNormal;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_control_highlight;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.controlHighlight;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_text_primary_inverse;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.textPrimaryInverse;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_text_secondary_and_tertiary_inverse;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.textSecondaryAndTertiaryInverse;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_text_secondary_and_tertiary_inverse_disabled;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.textSecondaryAndTertiaryInverseDisabled;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_text_primary_inverse_disable_only;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.textPrimaryInverseDisableOnly;
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = api.com.google.android.material.R$color.material_personalized_color_text_hint_foreground_inverse;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.com.google.android.material.color.utilities.MaterialDynamicColors.textHintInverse;
        ((api.java.util.Map) o0).put(o1, o2);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        api.com.google.android.material.color.MaterialColorUtilitiesHelper.colorResourceIdToColorValue = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createColorResourcesIdsToColorValues(Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/util/Map; */
    public static Object createColorResourcesIdsToColorValues(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.com.google.android.material.color.MaterialColorUtilitiesHelper.colorResourceIdToColorValue;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.utilities.DynamicColor.class);
                    i2 = ((api.com.google.android.material.color.utilities.DynamicColor) o2).getArgb(arg1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.HashMap) o0).put(o3, o2);
                    block = 1; continue;
                case 3:
                    arg1 = api.java.util.Collections.unmodifiableMap(o0);
                    return arg1;
            }
        }
    }
}
