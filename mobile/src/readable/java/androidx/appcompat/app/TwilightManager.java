package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.appcompat.app.TwilightManager$TwilightState;
import androidx.core.content.PermissionChecker;
import java.util.Calendar;

class TwilightManager {
    private static final int SUNRISE = 6;
    private static final int SUNSET = 22;
    private static final String TAG = "TwilightManager";
    private static TwilightManager sInstance;
    private final Context mContext;
    private final LocationManager mLocationManager;
    private final TwilightManager$TwilightState mTwilightState = new TwilightManager$TwilightState();

    public TwilightManager(Context mContext, LocationManager mLocationManager) {
        this.mContext = mContext;
        this.mLocationManager = mLocationManager;
    }

    public static TwilightManager getInstance(Context applicationContext) {
        if (sInstance == null) {
            applicationContext = applicationContext.getApplicationContext();
            sInstance = new TwilightManager(applicationContext, (LocationManager)applicationContext.getSystemService("location"));
        }

        return sInstance;
    }

    private Location getLastKnownLocation() {
        int number = PermissionChecker.checkSelfPermission(this.mContext, "android.permission.ACCESS_COARSE_LOCATION");
        Location lastKnownLocationForProvider = null;
        Location lastKnownLocationForProvider2;
        if (number == 0) {
            lastKnownLocationForProvider2 = this.getLastKnownLocationForProvider("network");
        } else {
            lastKnownLocationForProvider2 = null;
        }

        if (PermissionChecker.checkSelfPermission(this.mContext, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            lastKnownLocationForProvider = this.getLastKnownLocationForProvider("gps");
        }

        if (lastKnownLocationForProvider != null && lastKnownLocationForProvider2 != null) {
            Location location = lastKnownLocationForProvider2;
            if (lastKnownLocationForProvider.getTime() > lastKnownLocationForProvider2.getTime()) {
                location = lastKnownLocationForProvider;
            }

            return location;
        } else {
            if (lastKnownLocationForProvider != null) {
                lastKnownLocationForProvider2 = lastKnownLocationForProvider;
            }

            return lastKnownLocationForProvider2;
        }
    }

    private Location getLastKnownLocationForProvider(String text) {
        try {
            if (this.mLocationManager.isProviderEnabled(text)) {
                return this.mLocationManager.getLastKnownLocation(text);
            }
        } catch (Exception error) {
            Log.d("TwilightManager", "Failed to get last known location", error);
        }

        return null;
    }

    private boolean isStateValid() {
        boolean flag = this.mTwilightState.nextUpdate > System.currentTimeMillis();

        return flag;
    }

    public static void setInstance(TwilightManager twilightManager) {
        sInstance = twilightManager;
    }

    private void updateState(Location location) {
        TwilightManager$TwilightState mTwilightState = this.mTwilightState;
        long number = System.currentTimeMillis();
        TwilightCalculator instance = TwilightCalculator.getInstance();
        instance.calculateTwilight(number - 86400000L, location.getLatitude(), location.getLongitude());
        instance.calculateTwilight(number, location.getLatitude(), location.getLongitude());
        int number2 = instance.state;
        boolean flag = true;
        if (number2 != 1) {
            flag = false;
        }

        long number3 = instance.sunrise;
        long number4 = instance.sunset;
        instance.calculateTwilight(number + 86400000L, location.getLatitude(), location.getLongitude());
        long number5 = instance.sunrise;
        if (number3 != -1L && number4 != -1L) {
            if (number <= number4) {
                if (number > number3) {
                    number5 = number4;
                } else {
                    number5 = number3;
                }
            }

            number5 += 60000L;
        } else {
            number5 = number + 43200000L;
        }

        mTwilightState.isNight = flag;
        mTwilightState.nextUpdate = number5;
    }

    public boolean isNight() {
        TwilightManager$TwilightState mTwilightState = this.mTwilightState;
        if (this.isStateValid()) {
            return mTwilightState.isNight;
        } else {
            Location lastKnownLocation = this.getLastKnownLocation();
            if (lastKnownLocation != null) {
                this.updateState(lastKnownLocation);
                return mTwilightState.isNight;
            } else {
                Log.i(
                    "TwilightManager",
                    "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values."
                );
                int instance = Calendar.getInstance().get(11);
                boolean flag;
                if (instance >= 6 && instance < 22) {
                    flag = false;
                } else {
                    flag = true;
                }

                return flag;
            }
        }
    }
}
