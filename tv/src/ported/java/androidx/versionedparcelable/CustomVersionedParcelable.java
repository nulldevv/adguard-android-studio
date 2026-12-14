package androidx.versionedparcelable;

/** CustomVersionedParcelable.java */
public abstract class CustomVersionedParcelable implements androidx.versionedparcelable.VersionedParcelable {
    public CustomVersionedParcelable() {}

    public void onPostParceling() {

    }

    public void onPreParceling(boolean flag) {

    }
}
