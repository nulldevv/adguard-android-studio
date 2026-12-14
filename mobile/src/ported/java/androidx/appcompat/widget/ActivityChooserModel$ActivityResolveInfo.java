package androidx.appcompat.widget;

/** ActivityChooserModel.java */
public final class ActivityChooserModel$ActivityResolveInfo implements Comparable {
    public final android.content.pm.ResolveInfo resolveInfo;
    public float weight;

    public ActivityChooserModel$ActivityResolveInfo(android.content.pm.ResolveInfo resolveInfo) {
        this.resolveInfo = resolveInfo;
    }

    public int compareTo(androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo activityResolveInfo) {
        float value = activityResolveInfo.weight;
        int value2 = Float.floatToIntBits(value);
        float value3 = this.weight;
        int value4 = Float.floatToIntBits(value3);
        return (value2 - value4);
    }

    public int compareTo(Object object) {
        androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo activityResolveInfo = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) object;
        return this.compareTo(activityResolveInfo);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class;
                if (type2 == type) {
                    androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo activityResolveInfo = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) object;
                    float value = this.weight;
                    int value2 = Float.floatToIntBits(value);
                    float value3 = activityResolveInfo.weight;
                    int value4 = Float.floatToIntBits(value3);
                    if (value2 == value4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        float value = this.weight;
        int value2 = Float.floatToIntBits(value);
        return (value2 + 31);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append("resolveInfo:");
        android.content.pm.ResolveInfo resolveInfo2 = this.resolveInfo;
        String text = resolveInfo2.toString();
        stringBuilder.append(text);
        stringBuilder.append("; weight:");
        float value = this.weight;
        double value2 = (double) value;
        java.math.BigDecimal bigDecimal = new java.math.BigDecimal(value2);
        stringBuilder.append((Object) bigDecimal);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
