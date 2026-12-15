package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;
import androidx.versionedparcelable.VersionedParcel;

class VersionedParcelParcel extends VersionedParcel {
    private static final boolean DEBUG = false;
    private static final String TAG = "VersionedParcelParcel";
    private int mCurrentField = -1;
    private final int mEnd;
    private int mFieldId = -1;
    private int mNextRead;
    private final int mOffset;
    private final Parcel mParcel;
    private final SparseIntArray mPositionLookup = new SparseIntArray();
    private final String mPrefix;

    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelParcel(Parcel parcel, int n2, int n3, String string2, ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.mParcel = parcel;
        this.mOffset = n2;
        this.mEnd = n3;
        this.mNextRead = n2;
        this.mPrefix = string2;
    }

    public void closeField() {
        int n2 = this.mCurrentField;
        if (n2 >= 0) {
            int n3 = this.mPositionLookup.get(n2);
            n2 = this.mParcel.dataPosition();
            this.mParcel.setDataPosition(n3);
            this.mParcel.writeInt(n2 - n3);
            this.mParcel.setDataPosition(n2);
        }
    }

    public VersionedParcel createSubParcel() {
        int n2;
        Parcel parcel = this.mParcel;
        int n3 = parcel.dataPosition();
        int n4 = n2 = this.mNextRead;
        if (n2 == this.mOffset) {
            n4 = this.mEnd;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mPrefix);
        stringBuilder.append("  ");
        return new VersionedParcelParcel(parcel, n3, n4, stringBuilder.toString(), this.mReadCache, this.mWriteCache, this.mParcelizerCache);
    }

    public boolean readBoolean() {
        boolean bl = this.mParcel.readInt() != 0;
        return bl;
    }

    public Bundle readBundle() {
        return this.mParcel.readBundle(this.getClass().getClassLoader());
    }

    public byte[] readByteArray() {
        int n2 = this.mParcel.readInt();
        if (n2 < 0) {
            return null;
        }
        byte[] byArray = new byte[n2];
        this.mParcel.readByteArray(byArray);
        return byArray;
    }

    public CharSequence readCharSequence() {
        return (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.mParcel);
    }

    public double readDouble() {
        return this.mParcel.readDouble();
    }

    public boolean readField(int n2) {
        boolean bl;
        while (true) {
            int n3 = this.mNextRead;
            int n4 = this.mEnd;
            bl = false;
            if (n3 >= n4) break;
            n4 = this.mFieldId;
            if (n4 == n2) {
                return true;
            }
            if (String.valueOf(n4).compareTo(String.valueOf(n2)) > 0) {
                return false;
            }
            this.mParcel.setDataPosition(this.mNextRead);
            n4 = this.mParcel.readInt();
            this.mFieldId = this.mParcel.readInt();
            this.mNextRead += n4;
        }
        if (this.mFieldId == n2) {
            bl = true;
        }
        return bl;
    }

    public float readFloat() {
        return this.mParcel.readFloat();
    }

    public int readInt() {
        return this.mParcel.readInt();
    }

    public long readLong() {
        return this.mParcel.readLong();
    }

    public Parcelable readParcelable() {
        return this.mParcel.readParcelable(this.getClass().getClassLoader());
    }

    public String readString() {
        return this.mParcel.readString();
    }

    public IBinder readStrongBinder() {
        return this.mParcel.readStrongBinder();
    }

    public void setOutputField(int n2) {
        this.closeField();
        this.mCurrentField = n2;
        this.mPositionLookup.put(n2, this.mParcel.dataPosition());
        this.writeInt(0);
        this.writeInt(n2);
    }

    public void writeBoolean(boolean bl) {
        this.mParcel.writeInt(bl ? 1 : 0);
    }

    public void writeBundle(Bundle bundle) {
        this.mParcel.writeBundle(bundle);
    }

    public void writeByteArray(byte[] byArray) {
        if (byArray != null) {
            this.mParcel.writeInt(byArray.length);
            this.mParcel.writeByteArray(byArray);
        } else {
            this.mParcel.writeInt(-1);
        }
    }

    public void writeByteArray(byte[] byArray, int n2, int n3) {
        if (byArray != null) {
            this.mParcel.writeInt(byArray.length);
            this.mParcel.writeByteArray(byArray, n2, n3);
        } else {
            this.mParcel.writeInt(-1);
        }
    }

    public void writeCharSequence(CharSequence charSequence) {
        TextUtils.writeToParcel((CharSequence)charSequence, (Parcel)this.mParcel, (int)0);
    }

    public void writeDouble(double d4) {
        this.mParcel.writeDouble(d4);
    }

    public void writeFloat(float f3) {
        this.mParcel.writeFloat(f3);
    }

    public void writeInt(int n2) {
        this.mParcel.writeInt(n2);
    }

    public void writeLong(long l2) {
        this.mParcel.writeLong(l2);
    }

    public void writeParcelable(Parcelable parcelable) {
        this.mParcel.writeParcelable(parcelable, 0);
    }

    public void writeString(String string2) {
        this.mParcel.writeString(string2);
    }

    public void writeStrongBinder(IBinder iBinder) {
        this.mParcel.writeStrongBinder(iBinder);
    }

    public void writeStrongInterface(IInterface iInterface) {
        this.mParcel.writeStrongInterface(iInterface);
    }
}
