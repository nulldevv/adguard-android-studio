package com.google.android.material.internal;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowCompat;
import com.google.android.material.color.MaterialColors;

public class EdgeToEdgeUtils {
    private static final int EDGE_TO_EDGE_BAR_ALPHA = 128;

    private EdgeToEdgeUtils() {
    }

    public static void applyEdgeToEdge(Window window, boolean bl) {
        EdgeToEdgeUtils.applyEdgeToEdge(window, bl, null, null);
    }

    public static void applyEdgeToEdge(Window window, boolean bl, Integer n3, Integer n4) {
        Integer n5;
        Integer n6;
        int n7;
        int n8;
        block7: {
            block6: {
                n8 = 0;
                n7 = n3 != null && n3 != 0 ? 0 : 1;
                if (n4 == null || n4 == 0) {
                    n8 = 1;
                }
                if (n7 != 0) break block6;
                n6 = n3;
                n5 = n4;
                if (n8 == 0) break block7;
            }
            int n9 = MaterialColors.getColor((Context)window.getContext(), (int)0x1010031, (int)-16777216);
            if (n7 != 0) {
                n3 = n9;
            }
            n6 = n3;
            n5 = n4;
            if (n8 != 0) {
                n5 = n9;
                n6 = n3;
            }
        }
        WindowCompat.setDecorFitsSystemWindows((Window)window, (boolean)(bl ^ true));
        n7 = EdgeToEdgeUtils.getStatusBarColor(window.getContext(), bl);
        n8 = EdgeToEdgeUtils.getNavigationBarColor(window.getContext(), bl);
        window.setStatusBarColor(n7);
        window.setNavigationBarColor(n8);
        EdgeToEdgeUtils.setLightStatusBar(window, EdgeToEdgeUtils.isUsingLightSystemBar(n7, MaterialColors.isColorLight((int)n6)));
        EdgeToEdgeUtils.setLightNavigationBar(window, EdgeToEdgeUtils.isUsingLightSystemBar(n8, MaterialColors.isColorLight((int)n5)));
    }

    private static int getNavigationBarColor(Context context, boolean bl) {
        if (bl) {
            return 0;
        }
        return MaterialColors.getColor((Context)context, (int)16843858, (int)-16777216);
    }

    private static int getStatusBarColor(Context context, boolean bl) {
        if (bl) {
            return 0;
        }
        return MaterialColors.getColor((Context)context, (int)16843857, (int)-16777216);
    }

    private static boolean isUsingLightSystemBar(int n3, boolean bl) {
        bl = MaterialColors.isColorLight((int)n3) || n3 == 0 && bl;
        return bl;
    }

    public static void setLightNavigationBar(Window window, boolean bl) {
        WindowCompat.getInsetsController((Window)window, (View)window.getDecorView()).setAppearanceLightNavigationBars(bl);
    }

    public static void setLightStatusBar(Window window, boolean bl) {
        WindowCompat.getInsetsController((Window)window, (View)window.getDecorView()).setAppearanceLightStatusBars(bl);
    }
}
