package androidx.work.impl.model;

/** PreferenceDao.kt */
public interface PreferenceDao {
    Long getLongValue(String text);

    androidx.lifecycle.LiveData getObservableLongValue(String text);

    void insertPreference(androidx.work.impl.model.Preference preference);
}
