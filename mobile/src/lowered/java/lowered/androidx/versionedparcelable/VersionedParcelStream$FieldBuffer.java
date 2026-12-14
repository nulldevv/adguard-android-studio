package lowered.androidx.versionedparcelable;

/** androidx.versionedparcelable.VersionedParcelStream$FieldBuffer */
public final class VersionedParcelStream$FieldBuffer {
    /** Ljava/io/DataOutputStream; */
    public Object mDataStream;
    public int mFieldId;
    /** Ljava/io/ByteArrayOutputStream; */
    public Object mOutput;
    /** Ljava/io/DataOutputStream; */
    public Object mTarget;

    /** <init>(ILjava/io/DataOutputStream;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.io.ByteArrayOutputStream.$allocate();
        ((api.java.io.ByteArrayOutputStream) o0).$init();
        ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mOutput = o0;
        o1 = api.java.io.DataOutputStream.$allocate();
        ((api.java.io.DataOutputStream) o1).$init(o0);
        ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mDataStream = o1;
        ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mFieldId = arg1;
        ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mTarget = arg2;
        return;
    }

    /** flushField()V */
    public static void flushField(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mDataStream;
                    ((api.java.io.DataOutputStream) o0).flush();
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mOutput;
                    i0 = ((api.java.io.ByteArrayOutputStream) o0).size();
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mFieldId;
                    i1 = i1 << 16;
                    i2 = 65535;
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i3 = i0;
                case 3:
                    i1 = i1 | i3;
                    o3 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mTarget;
                    ((api.java.io.DataOutputStream) o3).writeInt(i1);
                    if (i0 < i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mTarget;
                    ((api.java.io.DataOutputStream) o1).writeInt(i0);
                case 5:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mOutput;
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) self).mTarget;
                    ((api.java.io.ByteArrayOutputStream) o0).writeTo(o1);
                    return;
            }
        }
    }
}
