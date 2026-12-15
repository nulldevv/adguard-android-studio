package androidx.versionedparcelable;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/** VersionedParcelStream.java */
class VersionedParcelStream$1 extends FilterInputStream {
    final VersionedParcelStream this$0;

    public VersionedParcelStream$1(VersionedParcelStream this$0, InputStream inputStream) {
        super(inputStream);
        this.this$0 = this$0;
    }

    public int read() throws java.io.IOException {
        VersionedParcelStream versionedParcelStream = this.this$0;
        int number = versionedParcelStream.mFieldSize;
        if (number != -1 && versionedParcelStream.mCount >= number) {
            throw new IOException();
        } else {
            number = super.read();
            versionedParcelStream = this.this$0;
            versionedParcelStream.mCount++;
            return number;
        }
    }

    public int read(byte[] bytes, int number, int number2) throws java.io.IOException {
        VersionedParcelStream versionedParcelStream = this.this$0;
        int number3 = versionedParcelStream.mFieldSize;
        if (number3 != -1 && versionedParcelStream.mCount >= number3) {
            throw new IOException();
        } else {
            number = super.read(bytes, number, number2);
            if (number > 0) {
                VersionedParcelStream versionedParcelStream2 = this.this$0;
                versionedParcelStream2.mCount += number;
            }

            return number;
        }
    }

    public long skip(long number) throws java.io.IOException {
        VersionedParcelStream versionedParcelStream = this.this$0;
        int number2 = versionedParcelStream.mFieldSize;
        if (number2 != -1 && versionedParcelStream.mCount >= number2) {
            throw new IOException();
        } else {
            number = super.skip(number);
            if (number > 0L) {
                versionedParcelStream = this.this$0;
                versionedParcelStream.mCount += (int)number;
            }

            return number;
        }
    }
}
