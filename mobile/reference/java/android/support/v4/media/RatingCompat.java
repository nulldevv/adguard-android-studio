package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.android.core.SentryLogcatAdapter;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C2811a();

    /* JADX INFO: renamed from: e */
    public final int f13096e;

    /* JADX INFO: renamed from: i */
    public final float f13097i;

    /* JADX INFO: renamed from: j */
    public Object f13098j;

    /* JADX INFO: renamed from: android.support.v4.media.RatingCompat$a */
    public class C2811a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RatingCompat[] newArray(int i10) {
            return new RatingCompat[i10];
        }
    }

    public RatingCompat(int i10, float f10) {
        this.f13096e = i10;
        this.f13097i = f10;
    }

    /* JADX INFO: renamed from: a */
    public static RatingCompat m14623a(Object obj) {
        RatingCompat ratingCompatM14628g = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int ratingStyle = rating.getRatingStyle();
            if (rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                        ratingCompatM14628g = m14624b(rating.hasHeart());
                        break;
                    case 2:
                        ratingCompatM14628g = m14627f(rating.isThumbUp());
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingCompatM14628g = m14626e(ratingStyle, rating.getStarRating());
                        break;
                    case 6:
                        ratingCompatM14628g = m14625d(rating.getPercentRating());
                        break;
                    default:
                        return null;
                }
            } else {
                ratingCompatM14628g = m14628g(ratingStyle);
            }
            ratingCompatM14628g.f13098j = obj;
        }
        return ratingCompatM14628g;
    }

    /* JADX INFO: renamed from: b */
    public static RatingCompat m14624b(boolean z9) {
        return new RatingCompat(1, z9 ? 1.0f : 0.0f);
    }

    /* JADX INFO: renamed from: d */
    public static RatingCompat m14625d(float f10) {
        if (f10 >= 0.0f && f10 <= 100.0f) {
            return new RatingCompat(6, f10);
        }
        SentryLogcatAdapter.m31125d("Rating", "Invalid percentage-based rating value");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static RatingCompat m14626e(int i10, float f10) {
        float f11;
        if (i10 == 3) {
            f11 = 3.0f;
        } else if (i10 == 4) {
            f11 = 4.0f;
        } else {
            if (i10 != 5) {
                SentryLogcatAdapter.m31125d("Rating", "Invalid rating style (" + i10 + ") for a star rating");
                return null;
            }
            f11 = 5.0f;
        }
        if (f10 >= 0.0f && f10 <= f11) {
            return new RatingCompat(i10, f10);
        }
        SentryLogcatAdapter.m31125d("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static RatingCompat m14627f(boolean z9) {
        return new RatingCompat(2, z9 ? 1.0f : 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public static RatingCompat m14628g(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new RatingCompat(i10, -1.0f);
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f13096e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rating:style=");
        sb.append(this.f13096e);
        sb.append(" rating=");
        float f10 = this.f13097i;
        sb.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f13096e);
        parcel.writeFloat(this.f13097i);
    }
}
