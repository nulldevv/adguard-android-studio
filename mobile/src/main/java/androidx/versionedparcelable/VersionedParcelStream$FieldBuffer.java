package androidx.versionedparcelable;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

/** VersionedParcelStream.java */
class VersionedParcelStream$FieldBuffer {
    final DataOutputStream mDataStream;
    private final int mFieldId;
    final ByteArrayOutputStream mOutput;
    private final DataOutputStream mTarget;

    public VersionedParcelStream$FieldBuffer(int mFieldId, DataOutputStream mTarget) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mOutput = byteArrayOutputStream;
        this.mDataStream = new DataOutputStream(byteArrayOutputStream);
        this.mFieldId = mFieldId;
        this.mTarget = mTarget;
    }

    public void flushField() throws java.io.IOException {
        this.mDataStream.flush();
        int number = this.mOutput.size();
        int mFieldId = this.mFieldId;
        int number2;
        if (number >= 65535) {
            number2 = 65535;
        } else {
            number2 = number;
        }

        this.mTarget.writeInt(mFieldId << 16 | number2);
        if (number >= 65535) {
            this.mTarget.writeInt(number);
        }

        this.mOutput.writeTo(this.mTarget);
    }
}
