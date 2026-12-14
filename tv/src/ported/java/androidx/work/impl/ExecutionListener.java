package androidx.work.impl;

/** ExecutionListener.java */
public interface ExecutionListener {
    void onExecuted(androidx.work.impl.model.WorkGenerationalId workGenerationalId, boolean flag);
}
