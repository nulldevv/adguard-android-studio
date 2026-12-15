package lowered.com.google.android.material.stateful;

/** ExtendableSavedState.java (com.google.android.material.stateful.ExtendableSavedState) */
public final class ExtendableSavedState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object extendableStates;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.stateful.ExtendableSavedState$1.$allocate();
        ((api.com.google.android.material.stateful.ExtendableSavedState$1) o0).$init();
        api.com.google.android.material.stateful.ExtendableSavedState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.customview.view.AbsSavedState) self).$init(arg1, arg2);
                    iA2 = ((api.android.os.Parcel) arg1).readInt();
                    o0 = new api.java.lang.String[iA2];
                    ((api.android.os.Parcel) arg1).readStringArray(o0);
                    o1 = new api.android.os.Bundle[iA2];
                    o2 = api.android.os.Bundle.CREATOR;
                    ((api.android.os.Parcel) arg1).readTypedArray(o1, o2);
                    arg1 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) arg1).$init(iA2);
                    ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates = arg1;
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    if (iA1 >= iA2) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates;
                    o3 = ((Object[]) o0)[iA1];
                    o4 = ((Object[]) o1)[iA1];
                    ((api.androidx.collection.SimpleArrayMap) o2).put(o3, o4);
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;Lcom/google/android/material/stateful/ExtendableSavedState$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.stateful.ExtendableSavedState) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/os/Parcelable;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.androidx.customview.view.AbsSavedState) self).$init(arg1);
        arg1 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) arg1).$init();
        ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ExtendableSavedState{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = api.java.lang.System.identityHashCode(self);
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " states=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.customview.view.AbsSavedState) self).$parent$writeToParcel(arg1, arg2);
                    oA2 = ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates;
                    arg2 = ((api.androidx.collection.SimpleArrayMap) oA2).size();
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    o0 = new api.java.lang.String[arg2];
                    o1 = new api.android.os.Bundle[arg2];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= arg2) { block = 3; continue; }
                case 2:
                    o4 = ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates;
                    o4 = ((api.androidx.collection.SimpleArrayMap) o4).keyAt(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((Object[]) o0)[i3] = o4;
                    o4 = ((api.com.google.android.material.stateful.ExtendableSavedState) self).extendableStates;
                    o4 = ((api.androidx.collection.SimpleArrayMap) o4).valueAt(i3);
                    o4 = bridge.Runtime.cast(o4, api.android.os.Bundle.class);
                    ((Object[]) o1)[i3] = o4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.os.Parcel) arg1).writeStringArray(o0);
                    ((api.android.os.Parcel) arg1).writeTypedArray(o1, i2);
                    return;
            }
        }
    }
}
