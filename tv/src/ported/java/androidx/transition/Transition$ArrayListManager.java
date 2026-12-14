package androidx.transition;

/** Transition.java */
class Transition$ArrayListManager {
    private Transition$ArrayListManager() {}

    public static java.util.ArrayList add(java.util.ArrayList arrayList, Object object) {
        if (arrayList != null) {
            boolean flag = arrayList.contains(object);
            if (flag) {
                return arrayList;
            }
            arrayList.add(object);
            return arrayList;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        boolean flag2 = arrayList2.contains(object);
        if (flag2) {
            return arrayList2;
        }
        arrayList2.add(object);
        return arrayList2;
    }

    public static java.util.ArrayList remove(java.util.ArrayList arrayList, Object object) {
        if (arrayList == null) {
            return arrayList;
        }
        arrayList.remove(object);
        boolean flag = arrayList.isEmpty();
        if (!flag) {
            return arrayList;
        }
        return null;
    }
}
