package androidx.lifecycle;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final androidx.lifecycle.ComputableLiveData e;

    public b(androidx.lifecycle.ComputableLiveData computableLiveData) {
        this.e = computableLiveData;
    }

    public final void run() {
        androidx.lifecycle.ComputableLiveData computableLiveData = this.e;
        androidx.lifecycle.ComputableLiveData.b(computableLiveData);
    }
}
