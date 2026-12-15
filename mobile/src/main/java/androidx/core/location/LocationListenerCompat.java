package androidx.core.location;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.List;

public interface LocationListenerCompat extends LocationListener {
    default void onFlushComplete(int number) {
    }

    default void onLocationChanged(List list) {
        int number = list.size();

        for (int index = 0; index < number; index++) {
            this.onLocationChanged((Location)list.get(index));
        }
    }

    default void onProviderDisabled(String text) {
    }

    default void onProviderEnabled(String text) {
    }

    default void onStatusChanged(String text, int number, Bundle bundle) {
    }
}
