package androidx.core.service.quicksettings;

/** TileServiceCompat.java */
public class TileServiceCompat {
    private static androidx.core.service.quicksettings.TileServiceCompat$TileServiceWrapper sTileServiceWrapper;

    private TileServiceCompat() {}

    public static void clearTileServiceWrapper() {
        androidx.core.service.quicksettings.TileServiceCompat.sTileServiceWrapper = null;
    }

    public static void setTileServiceWrapper(androidx.core.service.quicksettings.TileServiceCompat$TileServiceWrapper tileServiceWrapper) {
        androidx.core.service.quicksettings.TileServiceCompat.sTileServiceWrapper = tileServiceWrapper;
    }

    public static void startActivityAndCollapse(android.service.quicksettings.TileService tileService, androidx.core.service.quicksettings.PendingIntentActivityWrapper pendingIntentActivityWrapper) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            androidx.core.service.quicksettings.TileServiceCompat$TileServiceWrapper tileServiceWrapper = androidx.core.service.quicksettings.TileServiceCompat.sTileServiceWrapper;
            if (tileServiceWrapper == null) {
                android.content.Intent intent = pendingIntentActivityWrapper.getIntent();
                androidx.core.service.quicksettings.TileServiceCompat$Api24Impl.startActivityAndCollapse(tileService, intent);
                return;
            }
            android.content.Intent intent2 = pendingIntentActivityWrapper.getIntent();
            tileServiceWrapper.startActivityAndCollapse(intent2);
            return;
        }
        androidx.core.service.quicksettings.TileServiceCompat$TileServiceWrapper tileServiceWrapper2 = androidx.core.service.quicksettings.TileServiceCompat.sTileServiceWrapper;
        if (tileServiceWrapper2 == null) {
            android.app.PendingIntent pendingIntent = pendingIntentActivityWrapper.getPendingIntent();
            androidx.core.service.quicksettings.TileServiceCompat$Api34Impl.startActivityAndCollapse(tileService, pendingIntent);
            return;
        }
        android.app.PendingIntent pendingIntent2 = pendingIntentActivityWrapper.getPendingIntent();
        tileServiceWrapper2.startActivityAndCollapse(pendingIntent2);
    }
}
