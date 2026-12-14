package androidx.work.impl.model;

/** WorkProgressDao.kt */
public interface WorkProgressDao {
    void delete(String text);

    void deleteAll();

    androidx.work.Data getProgressForWorkSpecId(String text);

    void insert(androidx.work.impl.model.WorkProgress workProgress);
}
