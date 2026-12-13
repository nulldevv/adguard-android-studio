package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C2113a();

    /* JADX INFO: renamed from: e */
    public final boolean f7313e = false;

    /* JADX INFO: renamed from: i */
    public final Handler f7314i = null;

    /* JADX INFO: renamed from: j */
    public IResultReceiver f7315j;

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$a */
    public class C2113a implements Parcelable.Creator<ResultReceiver> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i9) {
            return new ResultReceiver[i9];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$b */
    public class BinderC2114b extends IResultReceiver.a {
        public BinderC2114b() {
        }

        @Override // android.support.v4.os.IResultReceiver
        /* JADX INFO: renamed from: l0 */
        public void mo9154l0(int i9, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f7314i;
            if (handler != null) {
                handler.post(resultReceiver.new RunnableC2115c(i9, bundle));
            } else {
                resultReceiver.mo9000a(i9, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$c */
    public class RunnableC2115c implements Runnable {

        /* JADX INFO: renamed from: e */
        public final int f7317e;

        /* JADX INFO: renamed from: i */
        public final Bundle f7318i;

        public RunnableC2115c(int i9, Bundle bundle) {
            this.f7317e = i9;
            this.f7318i = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.mo9000a(this.f7317e, this.f7318i);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.f7315j = IResultReceiver.a.m9155n0(parcel.readStrongBinder());
    }

    /* JADX INFO: renamed from: b */
    public void m9151b(int i9, Bundle bundle) {
        if (this.f7313e) {
            Handler handler = this.f7314i;
            if (handler != null) {
                handler.post(new RunnableC2115c(i9, bundle));
                return;
            } else {
                mo9000a(i9, bundle);
                return;
            }
        }
        IResultReceiver iResultReceiver = this.f7315j;
        if (iResultReceiver != null) {
            try {
                iResultReceiver.mo9154l0(i9, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i9) {
        synchronized (this) {
            try {
                if (this.f7315j == null) {
                    this.f7315j = new BinderC2114b();
                }
                parcel.writeStrongBinder(this.f7315j.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo9000a(int i9, Bundle bundle) {
    }
}
