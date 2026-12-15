package lowered.androidx.activity.result;

/** ActivityResultCaller.java (androidx.activity.result.ActivityResultCaller) */
public abstract class ActivityResultCaller {

    /** registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public abstract Object registerForActivityResult(Object arg1, Object arg2);

    /** registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultRegistry;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public abstract Object registerForActivityResult$(Object arg1, Object arg2, Object arg3);
}
