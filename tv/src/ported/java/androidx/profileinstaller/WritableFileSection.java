package androidx.profileinstaller;

/** WritableFileSection.java */
class WritableFileSection {
    final byte[] mContents;
    final int mExpectedInflateSize;
    final boolean mNeedsCompression;
    final androidx.profileinstaller.FileSectionType mType;

    public WritableFileSection(androidx.profileinstaller.FileSectionType fileSectionType, int value, byte[] array, boolean flag) {
        this.mType = fileSectionType;
        this.mExpectedInflateSize = value;
        this.mContents = array;
        this.mNeedsCompression = flag;
    }
}
