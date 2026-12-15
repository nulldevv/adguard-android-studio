package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion) */
public final class ActivityResultContracts$GetMultipleContents$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion) self).$init();
        return;
    }

    /** getClipDataUris$activity_release(Landroid/content/Intent;)Ljava/util/List; */
    public static Object getClipDataUris(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    o1 = ((api.android.content.Intent) arg1).getData();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    arg1 = ((api.android.content.Intent) arg1).getClipData();
                    if (arg1 != null) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.AbstractCollection) o0).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 5:
                    if (arg1 == null) { block = 11; continue; }
                case 6:
                    i1 = ((api.android.content.ClipData) arg1).getItemCount();
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (i2 >= i1) { block = 11; continue; }
                case 8:
                    o3 = ((api.android.content.ClipData) arg1).getItemAt(i2);
                    o3 = ((api.android.content.ClipData$Item) o3).getUri();
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    ((api.java.util.AbstractCollection) o0).add(o3);
                case 10:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 11:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(o0);
                    return arg1;
            }
        }
    }
}
