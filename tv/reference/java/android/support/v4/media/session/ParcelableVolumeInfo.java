package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C2108a();

    /* JADX INFO: renamed from: e */
    public int f7288e;

    /* JADX INFO: renamed from: i */
    public int f7289i;

    /* JADX INFO: renamed from: j */
    public int f7290j;

    /* JADX INFO: renamed from: k */
    public int f7291k;

    /* JADX INFO: renamed from: l */
    public int f7292l;

    /* JADX INFO: renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    public class C2108a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i9) {
            return new ParcelableVolumeInfo[i9];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f7288e = parcel.readInt();
        this.f7290j = parcel.readInt();
        this.f7291k = parcel.readInt();
        this.f7292l = parcel.readInt();
        this.f7289i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f7288e);
        parcel.writeInt(this.f7290j);
        parcel.writeInt(this.f7291k);
        parcel.writeInt(this.f7292l);
        parcel.writeInt(this.f7289i);
    }
}
