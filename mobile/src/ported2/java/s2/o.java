package s2;

/** StoriesViewedTracker.kt */
public final class o {
    public final java.util.List a;
    public final java.util.List b;

    public o(java.util.List strategies, java.util.List pageCounts) {
        kotlin.jvm.internal.p.g((Object) strategies, "strategies");
        kotlin.jvm.internal.p.g((Object) pageCounts, "pageCounts");
        this.a = strategies;
        this.b = pageCounts;
    }

    public final com.adguard.android.model.Card a(int value, int value2) {
        java.util.List list = this.a;
        Object object = f7.q.o0(list, value);
        s2.n item = (s2.n) object;
        if (item != null) {
            java.util.List list2 = this.b;
            Object object2 = f7.q.o0(list2, value);
            Integer integer = (Integer) object2;
            if (integer == null) {
                return null;
            }
            int value3 = integer.intValue();
            int value4 = (value3 + -1);
            if (value2 == value4) {
                return this.b(item);
            }
            return null;
        }
        return null;
    }

    public final com.adguard.android.model.Card b(s2.n item) {
        int[] array = s2.o$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                return com.adguard.android.model.Card.BackgroundWork;
            }
            case 2:
            {
                com.adguard.android.model.Card card = com.adguard.android.model.Card.UnlockAdvancedFeatures;
                return card;
            }
            case 3:
            {
                com.adguard.android.model.Card card2 = com.adguard.android.model.Card.MorePrivacyTools;
                return card2;
            }
            case 4:
            {
                com.adguard.android.model.Card card3 = com.adguard.android.model.Card.WatchVideosAdFree;
                return card3;
            }
            case 5:
            case 6:
            case 7:
            {
                return null;
            }
        }
        e7.l item2 = new e7.l();
        throw item2;
    }
}
