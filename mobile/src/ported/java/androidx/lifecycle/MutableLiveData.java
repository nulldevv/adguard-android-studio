package androidx.lifecycle;

/** MutableLiveData.java */
public class MutableLiveData extends androidx.lifecycle.LiveData {
    public MutableLiveData() {
        super();
    }

    public MutableLiveData(Object object) {
        super(object);
    }

    public void postValue(Object object) {
        super.postValue(object);
    }

    public void setValue(Object object) {
        super.setValue(object);
    }
}
