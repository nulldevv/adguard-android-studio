package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C2826a();

    /* JADX INFO: renamed from: e */
    public int f13153e;

    /* JADX INFO: renamed from: i */
    public int f13154i;

    /* JADX INFO: renamed from: j */
    public int f13155j;

    /* JADX INFO: renamed from: k */
    public int f13156k;

    /* JADX INFO: renamed from: l */
    public int f13157l;

    /* JADX INFO: renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    public class C2826a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f13153e = parcel.readInt();
        this.f13155j = parcel.readInt();
        this.f13156k = parcel.readInt();
        this.f13157l = parcel.readInt();
        this.f13154i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f13153e);
        parcel.writeInt(this.f13155j);
        parcel.writeInt(this.f13156k);
        parcel.writeInt(this.f13157l);
        parcel.writeInt(this.f13154i);
    }
}
