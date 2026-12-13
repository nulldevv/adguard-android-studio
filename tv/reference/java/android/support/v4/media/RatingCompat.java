package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C2100a();

    /* JADX INFO: renamed from: e */
    public final int f7259e;

    /* JADX INFO: renamed from: i */
    public final float f7260i;

    /* JADX INFO: renamed from: android.support.v4.media.RatingCompat$a */
    public class C2100a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RatingCompat[] newArray(int i9) {
            return new RatingCompat[i9];
        }
    }

    public RatingCompat(int i9, float f9) {
        this.f7259e = i9;
        this.f7260i = f9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f7259e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rating:style=");
        sb.append(this.f7259e);
        sb.append(" rating=");
        float f9 = this.f7260i;
        sb.append(f9 < 0.0f ? "unrated" : String.valueOf(f9));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f7259e);
        parcel.writeFloat(this.f7260i);
    }
}
