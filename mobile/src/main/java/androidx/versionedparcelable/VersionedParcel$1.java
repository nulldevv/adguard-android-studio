package androidx.versionedparcelable;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

/** VersionedParcel.java */
class VersionedParcel$1 extends ObjectInputStream {
    final VersionedParcel this$0;

    public VersionedParcel$1(VersionedParcel this$0, InputStream inputStream) throws java.io.IOException {
        super(inputStream);
        this.this$0 = this$0;
    }

    public Class resolveClass(ObjectStreamClass objectStreamClass) throws java.io.IOException, java.lang.ClassNotFoundException {
        Class type = Class.forName(objectStreamClass.getName(), false, this.getClass().getClassLoader());
        return type != null ? type : super.resolveClass(objectStreamClass);
    }
}
