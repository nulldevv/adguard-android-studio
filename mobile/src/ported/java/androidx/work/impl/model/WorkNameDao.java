package androidx.work.impl.model;

/** WorkNameDao.kt */
public interface WorkNameDao {
    java.util.List getNamesForWorkSpecId(String text);

    java.util.List getWorkSpecIdsWithName(String text);

    void insert(androidx.work.impl.model.WorkName workName);
}
