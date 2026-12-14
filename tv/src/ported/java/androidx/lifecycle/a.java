package androidx.lifecycle;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.lifecycle.ComputableLiveData e;

    public a(androidx.lifecycle.ComputableLiveData computableLiveData) {
        this.e = computableLiveData;
    }

    public final void run() {
        androidx.lifecycle.ComputableLiveData computableLiveData = this.e;
        androidx.lifecycle.ComputableLiveData.a(computableLiveData);
    }
}
