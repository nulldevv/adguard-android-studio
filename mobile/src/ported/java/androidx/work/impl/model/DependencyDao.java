package androidx.work.impl.model;

/** DependencyDao.kt */
public interface DependencyDao {
    java.util.List getDependentWorkIds(String text);

    java.util.List getPrerequisites(String text);

    boolean hasCompletedAllPrerequisites(String text);

    boolean hasDependents(String text);

    void insertDependency(androidx.work.impl.model.Dependency dependency);
}
