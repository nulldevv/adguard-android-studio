package androidx.media;

/** AudioAttributesImpl.java */
public interface AudioAttributesImpl extends androidx.versionedparcelable.VersionedParcelable {
    Object getAudioAttributes();

    int getContentType();

    int getFlags();

    int getLegacyStreamType();

    int getRawLegacyStreamType();

    int getUsage();

    int getVolumeControlStream();
}
