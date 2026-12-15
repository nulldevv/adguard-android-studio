package lowered.androidx.core.app;

/** RemoteInput.java (androidx.core.app.RemoteInput$Api20Impl) */
public final class RemoteInput$Api20Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addResultsToIntent(Ljava/lang/Object;Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void addResultsToIntent(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.app.RemoteInput[].class);
        api.android.app.RemoteInput.addResultsToIntent(arg1, arg2, arg3);
        return;
    }

    /** fromCompat(Landroidx/core/app/RemoteInput;)Landroid/app/RemoteInput; */
    public static Object fromCompat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.app.RemoteInput$Builder.$allocate();
                    o1 = ((api.androidx.core.app.RemoteInput) arg1).getResultKey();
                    ((api.android.app.RemoteInput$Builder) o0).$init(o1);
                    o1 = ((api.androidx.core.app.RemoteInput) arg1).getLabel();
                    o0 = ((api.android.app.RemoteInput$Builder) o0).setLabel(o1);
                    o1 = ((api.androidx.core.app.RemoteInput) arg1).getChoices();
                    o0 = ((api.android.app.RemoteInput$Builder) o0).setChoices(o1);
                    i1 = ((api.androidx.core.app.RemoteInput) arg1).getAllowFreeFormInput();
                    o0 = ((api.android.app.RemoteInput$Builder) o0).setAllowFreeFormInput(i1);
                    o1 = ((api.androidx.core.app.RemoteInput) arg1).getExtras();
                    o0 = ((api.android.app.RemoteInput$Builder) o0).addExtras(o1);
                    o1 = ((api.androidx.core.app.RemoteInput) arg1).getAllowedDataTypes();
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.java.util.Set) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    api.androidx.core.app.RemoteInput$Api26Impl.setAllowDataType(o0, o2, i3);
                    block = 2; continue;
                case 4:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    iA0 = ((api.androidx.core.app.RemoteInput) arg1).getEditChoicesBeforeSending();
                    api.androidx.core.app.RemoteInput$Api29Impl.setEditChoicesBeforeSending(o0, iA0);
                case 6:
                    arg1 = ((api.android.app.RemoteInput$Builder) o0).build();
                    return arg1;
            }
        }
    }

    /** fromPlatform(Ljava/lang/Object;)Landroidx/core/app/RemoteInput; */
    public static Object fromPlatform(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.RemoteInput.class);
                    o0 = api.androidx.core.app.RemoteInput$Builder.$allocate();
                    o1 = ((api.android.app.RemoteInput) arg1).getResultKey();
                    ((api.androidx.core.app.RemoteInput$Builder) o0).$init(o1);
                    o1 = ((api.android.app.RemoteInput) arg1).getLabel();
                    o0 = ((api.androidx.core.app.RemoteInput$Builder) o0).setLabel(o1);
                    o1 = ((api.android.app.RemoteInput) arg1).getChoices();
                    o0 = ((api.androidx.core.app.RemoteInput$Builder) o0).setChoices(o1);
                    i1 = ((api.android.app.RemoteInput) arg1).getAllowFreeFormInput();
                    o0 = ((api.androidx.core.app.RemoteInput$Builder) o0).setAllowFreeFormInput(i1);
                    o1 = ((api.android.app.RemoteInput) arg1).getExtras();
                    o0 = ((api.androidx.core.app.RemoteInput$Builder) o0).addExtras(o1);
                    o1 = api.androidx.core.app.RemoteInput$Api26Impl.getAllowedDataTypes(arg1);
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.java.util.Set) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    ((api.androidx.core.app.RemoteInput$Builder) o0).setAllowDataType(o2, i3);
                    block = 2; continue;
                case 4:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    iA0 = api.androidx.core.app.RemoteInput$Api29Impl.getEditChoicesBeforeSending(arg1);
                    ((api.androidx.core.app.RemoteInput$Builder) o0).setEditChoicesBeforeSending(iA0);
                case 6:
                    arg1 = ((api.androidx.core.app.RemoteInput$Builder) o0).build();
                    return arg1;
            }
        }
    }

    /** getResultsFromIntent(Landroid/content/Intent;)Landroid/os/Bundle; */
    public static Object getResultsFromIntent(Object arg1) throws Throwable {
        arg1 = api.android.app.RemoteInput.getResultsFromIntent(arg1);
        return arg1;
    }
}
