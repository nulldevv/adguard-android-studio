package androidx.recyclerview.widget;

/** GapWorker.java */
final class GapWorker$1 implements java.util.Comparator {
    public GapWorker$1() {}

    public int compare(androidx.recyclerview.widget.GapWorker$Task task, androidx.recyclerview.widget.GapWorker$Task task2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = task.view;
        if (recyclerView != null) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = task2.view;
            if (recyclerView2 != null) {
                if (0 == 0) {
                    boolean flag = task.immediate;
                    boolean flag2 = task2.immediate;
                    if (flag == flag2) {
                        int value = task2.viewVelocity;
                        int value2 = task.viewVelocity;
                        int value3 = (value - value2);
                        if (value3 == 0) {
                            int value4 = task.distanceToItem;
                            int value5 = task2.distanceToItem;
                            int value6 = (value4 - value5);
                            if (value6 == 0) {
                                return 0;
                            }
                            return value6;
                        }
                        return value3;
                    }
                    if (!flag) {
                        return 1;
                    }
                    return -1;
                }
                if (recyclerView != null) {
                    return -1;
                }
                return 1;
            }
            if (0 == 1) {
                boolean flag3 = task.immediate;
                boolean flag4 = task2.immediate;
                if (flag3 == flag4) {
                    int value7 = task2.viewVelocity;
                    int value8 = task.viewVelocity;
                    int value9 = (value7 - value8);
                    if (value9 == 0) {
                        int value10 = task.distanceToItem;
                        int value11 = task2.distanceToItem;
                        int value12 = (value10 - value11);
                        if (value12 == 0) {
                            return 0;
                        }
                        return value12;
                    }
                    return value9;
                }
                if (!flag3) {
                    return 1;
                }
                return -1;
            }
            if (recyclerView != null) {
                return -1;
            }
            return 1;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView3 = task2.view;
        if (recyclerView3 != null) {
            if (1 == 0) {
                boolean flag5 = task.immediate;
                boolean flag6 = task2.immediate;
                if (flag5 == flag6) {
                    int value13 = task2.viewVelocity;
                    int value14 = task.viewVelocity;
                    int value15 = (value13 - value14);
                    if (value15 == 0) {
                        int value16 = task.distanceToItem;
                        int value17 = task2.distanceToItem;
                        int value18 = (value16 - value17);
                        if (value18 == 0) {
                            return 0;
                        }
                        return value18;
                    }
                    return value15;
                }
                if (!flag5) {
                    return 1;
                }
                return -1;
            }
            if (recyclerView != null) {
                return -1;
            }
            return 1;
        }
        if (1 == 1) {
            boolean flag7 = task.immediate;
            boolean flag8 = task2.immediate;
            if (flag7 == flag8) {
                int value19 = task2.viewVelocity;
                int value20 = task.viewVelocity;
                int value21 = (value19 - value20);
                if (value21 == 0) {
                    int value22 = task.distanceToItem;
                    int value23 = task2.distanceToItem;
                    int value24 = (value22 - value23);
                    if (value24 == 0) {
                        return 0;
                    }
                    return value24;
                }
                return value21;
            }
            if (!flag7) {
                return 1;
            }
            return -1;
        }
        if (recyclerView != null) {
            return -1;
        }
        return 1;
    }

    public int compare(Object object, Object object2) {
        androidx.recyclerview.widget.GapWorker$Task task = (androidx.recyclerview.widget.GapWorker$Task) object;
        androidx.recyclerview.widget.GapWorker$Task task2 = (androidx.recyclerview.widget.GapWorker$Task) object2;
        return this.compare(task, task2);
    }
}
