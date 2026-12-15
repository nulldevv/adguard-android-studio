package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo;
import androidx.appcompat.widget.ActivityChooserModel$ActivitySorter;
import androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** ActivityChooserModel.java */
final class ActivityChooserModel$DefaultSorter implements ActivityChooserModel$ActivitySorter {
    private static final float WEIGHT_DECAY_COEFFICIENT = 0.95F;
    private final Map mPackageNameToActivityMap = new HashMap();

    public ActivityChooserModel$DefaultSorter() {
    }

    public void sort(Intent intent, List list, List list2) {
        Map mPackageNameToActivityMap = this.mPackageNameToActivityMap;
        mPackageNameToActivityMap.clear();
        int number = list.size();

        for (int index = 0; index < number; index++) {
            ActivityChooserModel$ActivityResolveInfo activityResolveInfo = (ActivityChooserModel$ActivityResolveInfo)list.get(index);
            activityResolveInfo.weight = 0.0F;
            ActivityInfo activityInfo = activityResolveInfo.resolveInfo.activityInfo;
            mPackageNameToActivityMap.put(new ComponentName(activityInfo.packageName, activityInfo.name), activityResolveInfo);
        }

        int number2 = list2.size() - 1;
        float amount = 1.0F;

        while (number2 >= 0) {
            ActivityChooserModel$HistoricalRecord historicalRecord = (ActivityChooserModel$HistoricalRecord)list2.get(number2);
            ActivityChooserModel$ActivityResolveInfo activityResolveInfo2 = (ActivityChooserModel$ActivityResolveInfo)mPackageNameToActivityMap.get(historicalRecord.activity);
            float amount2 = amount;
            if (activityResolveInfo2 != null) {
                activityResolveInfo2.weight = activityResolveInfo2.weight + historicalRecord.weight * amount;
                amount2 = amount * 0.95F;
            }

            number2--;
            amount = amount2;
        }

        Collections.sort(list);
    }
}
