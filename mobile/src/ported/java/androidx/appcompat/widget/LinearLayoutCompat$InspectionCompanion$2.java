package androidx.appcompat.widget;

/** LinearLayoutCompat$InspectionCompanion.java */
class LinearLayoutCompat$InspectionCompanion$2 implements java.util.function.IntFunction {
    final androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion this$0;

    public LinearLayoutCompat$InspectionCompanion$2(androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion inspectionCompanion) {
        this.this$0 = inspectionCompanion;
    }

    public Object apply(int value) {
        java.util.Set set = this.applyTyped(value);
        return set;
    }

    public java.util.Set applyTyped(int value) {
        java.util.HashSet hashSet = new java.util.HashSet();
        if (value != 0) {
            if (value != 1) {
                if (value != 2) {
                    if (value != 4) {
                        return hashSet;
                    }
                    ((java.util.Set) hashSet).add((Object) "end");
                    return hashSet;
                }
                ((java.util.Set) hashSet).add((Object) "middle");
                if (value != 4) {
                    return hashSet;
                }
                ((java.util.Set) hashSet).add((Object) "end");
                return hashSet;
            }
            ((java.util.Set) hashSet).add((Object) "beginning");
            if (value != 2) {
                if (value != 4) {
                    return hashSet;
                }
                ((java.util.Set) hashSet).add((Object) "end");
                return hashSet;
            }
            ((java.util.Set) hashSet).add((Object) "middle");
            if (value != 4) {
                return hashSet;
            }
            ((java.util.Set) hashSet).add((Object) "end");
            return hashSet;
        }
        ((java.util.Set) hashSet).add((Object) "none");
        if (value != 1) {
            if (value != 2) {
                if (value != 4) {
                    return hashSet;
                }
                ((java.util.Set) hashSet).add((Object) "end");
                return hashSet;
            }
            ((java.util.Set) hashSet).add((Object) "middle");
            if (value != 4) {
                return hashSet;
            }
            ((java.util.Set) hashSet).add((Object) "end");
            return hashSet;
        }
        ((java.util.Set) hashSet).add((Object) "beginning");
        if (value != 2) {
            if (value != 4) {
                return hashSet;
            }
            ((java.util.Set) hashSet).add((Object) "end");
            return hashSet;
        }
        ((java.util.Set) hashSet).add((Object) "middle");
        if (value != 4) {
            return hashSet;
        }
        ((java.util.Set) hashSet).add((Object) "end");
        return hashSet;
    }
}
