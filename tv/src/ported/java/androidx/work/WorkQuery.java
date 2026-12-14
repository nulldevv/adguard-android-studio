package androidx.work;

/** WorkQuery.java */
public final class WorkQuery {
    private final java.util.List mIds;
    private final java.util.List mStates;
    private final java.util.List mTags;
    private final java.util.List mUniqueWorkNames;

    public WorkQuery(androidx.work.WorkQuery$Builder builder) {
        java.util.List list = builder.mIds;
        this.mIds = list;
        java.util.List list2 = builder.mUniqueWorkNames;
        this.mUniqueWorkNames = list2;
        java.util.List list3 = builder.mTags;
        this.mTags = list3;
        java.util.List list4 = builder.mStates;
        this.mStates = list4;
    }

    public static androidx.work.WorkQuery fromIds(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = androidx.work.WorkQuery$Builder.fromIds(list);
        return builder.build();
    }

    public static androidx.work.WorkQuery fromIds(java.util.UUID[] array) {
        java.util.List list = java.util.Arrays.asList((Object[]) array);
        return androidx.work.WorkQuery.fromIds(list);
    }

    public static androidx.work.WorkQuery fromStates(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = androidx.work.WorkQuery$Builder.fromStates(list);
        return builder.build();
    }

    public static androidx.work.WorkQuery fromStates(androidx.work.WorkInfo$State[] array) {
        java.util.List list = java.util.Arrays.asList((Object[]) array);
        androidx.work.WorkQuery$Builder builder = androidx.work.WorkQuery$Builder.fromStates(list);
        return builder.build();
    }

    public static androidx.work.WorkQuery fromTags(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = androidx.work.WorkQuery$Builder.fromTags(list);
        return builder.build();
    }

    public static androidx.work.WorkQuery fromTags(String[] array) {
        java.util.List list = java.util.Arrays.asList((Object[]) array);
        return androidx.work.WorkQuery.fromTags(list);
    }

    public static androidx.work.WorkQuery fromUniqueWorkNames(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = androidx.work.WorkQuery$Builder.fromUniqueWorkNames(list);
        return builder.build();
    }

    public static androidx.work.WorkQuery fromUniqueWorkNames(String[] array) {
        java.util.List list = java.util.Arrays.asList((Object[]) array);
        androidx.work.WorkQuery$Builder builder = androidx.work.WorkQuery$Builder.fromUniqueWorkNames(list);
        return builder.build();
    }

    public java.util.List getIds() {
        return this.mIds;
    }

    public java.util.List getStates() {
        return this.mStates;
    }

    public java.util.List getTags() {
        return this.mTags;
    }

    public java.util.List getUniqueWorkNames() {
        return this.mUniqueWorkNames;
    }
}
