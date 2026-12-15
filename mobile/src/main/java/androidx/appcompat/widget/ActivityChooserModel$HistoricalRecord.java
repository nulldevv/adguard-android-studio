package androidx.appcompat.widget;

import android.content.ComponentName;
import java.math.BigDecimal;

/** ActivityChooserModel.java */
public final class ActivityChooserModel$HistoricalRecord {
    public final ComponentName activity;
    public final long time;
    public final float weight;

    public ActivityChooserModel$HistoricalRecord(ComponentName componentName, long l2, float f3) {
        this.activity = componentName;
        this.time = l2;
        this.weight = f3;
    }

    public ActivityChooserModel$HistoricalRecord(String string2, long l2, float f3) {
        this(ComponentName.unflattenFromString((String)string2), l2, f3);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (ActivityChooserModel$HistoricalRecord.class != object.getClass()) {
            return false;
        }
        object = (ActivityChooserModel$HistoricalRecord)object;
        ComponentName componentName = this.activity;
        if (componentName == null ? ((ActivityChooserModel$HistoricalRecord)object).activity != null : !componentName.equals((Object)((ActivityChooserModel$HistoricalRecord)object).activity)) {
            return false;
        }
        if (this.time != ((ActivityChooserModel$HistoricalRecord)object).time) {
            return false;
        }
        return Float.floatToIntBits(this.weight) == Float.floatToIntBits(((ActivityChooserModel$HistoricalRecord)object).weight);
    }

    public int hashCode() {
        ComponentName componentName = this.activity;
        int n2 = componentName == null ? 0 : componentName.hashCode();
        long l2 = this.time;
        return ((n2 + 31) * 31 + (int)(l2 ^ l2 >>> 32)) * 31 + Float.floatToIntBits(this.weight);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append("; activity:");
        stringBuilder.append(this.activity);
        stringBuilder.append("; time:");
        stringBuilder.append(this.time);
        stringBuilder.append("; weight:");
        stringBuilder.append(new BigDecimal(this.weight));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
