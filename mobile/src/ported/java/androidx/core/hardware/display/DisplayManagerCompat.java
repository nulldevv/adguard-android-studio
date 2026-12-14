package androidx.core.hardware.display;

/** DisplayManagerCompat.java */
public final class DisplayManagerCompat {
    public static final String DISPLAY_CATEGORY_PRESENTATION = "android.hardware.display.category.PRESENTATION";
    private final android.content.Context mContext;

    private DisplayManagerCompat(android.content.Context context) {
        this.mContext = context;
    }

    public static androidx.core.hardware.display.DisplayManagerCompat getInstance(android.content.Context context) {
        return new androidx.core.hardware.display.DisplayManagerCompat(context);
    }

    public android.view.Display getDisplay(int value) {
        android.content.Context context = this.mContext;
        Object object = context.getSystemService("display");
        android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) object;
        return displayManager.getDisplay(value);
    }

    public android.view.Display[] getDisplays() {
        android.content.Context context = this.mContext;
        Object object = context.getSystemService("display");
        android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) object;
        return displayManager.getDisplays();
    }

    public android.view.Display[] getDisplays(String text) {
        android.content.Context context = this.mContext;
        Object object = context.getSystemService("display");
        android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) object;
        return displayManager.getDisplays();
    }
}
