package s2;

/** R8$$SyntheticClass */
public final class a implements androidx.activity.result.ActivityResultCallback {
    public final s2.c a;

    public a(s2.c item) {
        this.a = item;
    }

    public final void onActivityResult(Object object) {
        s2.c item = this.a;
        androidx.activity.result.ActivityResult activityResult = (androidx.activity.result.ActivityResult) object;
        s2.c.x(item, activityResult);
    }
}
