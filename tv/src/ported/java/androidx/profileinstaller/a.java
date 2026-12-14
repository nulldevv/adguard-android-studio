package androidx.profileinstaller;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.profileinstaller.DeviceProfileWriter e;
    public final int i;
    public final Object j;

    public a(androidx.profileinstaller.DeviceProfileWriter deviceProfileWriter, int value, Object object) {
        this.e = deviceProfileWriter;
        this.i = value;
        this.j = object;
    }

    public final void run() {
        androidx.profileinstaller.DeviceProfileWriter deviceProfileWriter = this.e;
        int value = this.i;
        Object object = this.j;
        androidx.profileinstaller.DeviceProfileWriter.a(deviceProfileWriter, value, object);
    }
}
