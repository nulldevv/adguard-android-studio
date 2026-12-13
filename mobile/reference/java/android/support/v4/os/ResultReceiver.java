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
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C2834a();

    /* JADX INFO: renamed from: e */
    public final boolean f13194e = false;

    /* JADX INFO: renamed from: i */
    public final Handler f13195i = null;

    /* JADX INFO: renamed from: j */
    public IResultReceiver f13196j;

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$a */
    public class C2834a implements Parcelable.Creator<ResultReceiver> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i10) {
            return new ResultReceiver[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$b */
    public class BinderC2835b extends IResultReceiver.a {
        public BinderC2835b() {
        }

        @Override // android.support.v4.os.IResultReceiver
        /* JADX INFO: renamed from: l0 */
        public void mo14804l0(int i10, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f13195i;
            if (handler != null) {
                handler.post(resultReceiver.new RunnableC2836c(i10, bundle));
            } else {
                resultReceiver.mo14566a(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$c */
    public class RunnableC2836c implements Runnable {

        /* JADX INFO: renamed from: e */
        public final int f13198e;

        /* JADX INFO: renamed from: i */
        public final Bundle f13199i;

        public RunnableC2836c(int i10, Bundle bundle) {
            this.f13198e = i10;
            this.f13199i = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.mo14566a(this.f13198e, this.f13199i);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.f13196j = IResultReceiver.a.m14805n0(parcel.readStrongBinder());
    }

    /* JADX INFO: renamed from: b */
    public void m14801b(int i10, Bundle bundle) {
        if (this.f13194e) {
            Handler handler = this.f13195i;
            if (handler != null) {
                handler.post(new RunnableC2836c(i10, bundle));
                return;
            } else {
                mo14566a(i10, bundle);
                return;
            }
        }
        IResultReceiver iResultReceiver = this.f13196j;
        if (iResultReceiver != null) {
            try {
                iResultReceiver.mo14804l0(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f13196j == null) {
                    this.f13196j = new BinderC2835b();
                }
                parcel.writeStrongBinder(this.f13196j.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo14566a(int i10, Bundle bundle) {
    }
}
