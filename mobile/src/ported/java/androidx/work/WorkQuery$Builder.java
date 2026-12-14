package androidx.work;

/** WorkQuery.java */
public final class WorkQuery$Builder {
    java.util.List mIds;
    java.util.List mStates;
    java.util.List mTags;
    java.util.List mUniqueWorkNames;

    private WorkQuery$Builder() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.mIds = arrayList;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.mUniqueWorkNames = arrayList2;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        this.mTags = arrayList3;
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        this.mStates = arrayList4;
    }

    public static androidx.work.WorkQuery$Builder fromIds(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = new androidx.work.WorkQuery$Builder();
        builder.addIds(list);
        return builder;
    }

    public static androidx.work.WorkQuery$Builder fromStates(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = new androidx.work.WorkQuery$Builder();
        builder.addStates(list);
        return builder;
    }

    public static androidx.work.WorkQuery$Builder fromTags(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = new androidx.work.WorkQuery$Builder();
        builder.addTags(list);
        return builder;
    }

    public static androidx.work.WorkQuery$Builder fromUniqueWorkNames(java.util.List list) {
        androidx.work.WorkQuery$Builder builder = new androidx.work.WorkQuery$Builder();
        builder.addUniqueWorkNames(list);
        return builder;
    }

    public androidx.work.WorkQuery$Builder addIds(java.util.List list) {
        java.util.List list2 = this.mIds;
        list2.addAll((java.util.Collection) list);
        return this;
    }

    public androidx.work.WorkQuery$Builder addStates(java.util.List list) {
        java.util.List list2 = this.mStates;
        list2.addAll((java.util.Collection) list);
        return this;
    }

    public androidx.work.WorkQuery$Builder addTags(java.util.List list) {
        java.util.List list2 = this.mTags;
        list2.addAll((java.util.Collection) list);
        return this;
    }

    public androidx.work.WorkQuery$Builder addUniqueWorkNames(java.util.List list) {
        java.util.List list2 = this.mUniqueWorkNames;
        list2.addAll((java.util.Collection) list);
        return this;
    }

    public androidx.work.WorkQuery build() {
        java.util.List list = this.mIds;
        boolean flag = list.isEmpty();
        if (!flag) {
            return new androidx.work.WorkQuery(this);
        }
        java.util.List list2 = this.mUniqueWorkNames;
        boolean flag2 = list2.isEmpty();
        if (!flag2) {
            return new androidx.work.WorkQuery(this);
        }
        java.util.List list3 = this.mTags;
        boolean flag3 = list3.isEmpty();
        if (!flag3) {
            return new androidx.work.WorkQuery(this);
        }
        java.util.List list4 = this.mStates;
        boolean flag4 = list4.isEmpty();
        if (flag4) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            throw illegalArgumentException;
        }
        return new androidx.work.WorkQuery(this);
    }
}
