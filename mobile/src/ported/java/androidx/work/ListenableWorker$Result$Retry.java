package androidx.work;

/** ListenableWorker.java */
public final class ListenableWorker$Result$Retry extends androidx.work.ListenableWorker$Result {
    public ListenableWorker$Result$Retry() {
        super();
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.work.ListenableWorker$Result$Retry.class;
            if (type2 != type) {
                return false;
            }
            return true;
        }
        return true;
    }

    public androidx.work.Data getOutputData() {
        return androidx.work.Data.EMPTY;
    }

    public int hashCode() {
        Class type = androidx.work.ListenableWorker$Result$Retry.class;
        String text = type.getName();
        return text.hashCode();
    }

    public String toString() {
        return "Retry";
    }
}
