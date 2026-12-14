package androidx.navigation;

/** NavBackStackEntryState.kt */
public final class NavBackStackEntryState$Companion$CREATOR$1 implements android.os.Parcelable.Creator {
    public NavBackStackEntryState$Companion$CREATOR$1() {}

    public androidx.navigation.NavBackStackEntryState createFromParcelTyped(android.os.Parcel inParcel) {
        kotlin.jvm.internal.p.g((Object) inParcel, "inParcel");
        return new androidx.navigation.NavBackStackEntryState(inParcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.navigation.NavBackStackEntryState navBackStackEntryState = this.createFromParcelTyped(parcel);
        return navBackStackEntryState;
    }

    public androidx.navigation.NavBackStackEntryState[] newArrayTyped(int value) {
        return new androidx.navigation.NavBackStackEntryState[value];
    }

    public Object[] newArray(int value) {
        androidx.navigation.NavBackStackEntryState[] array = this.newArrayTyped(value);
        return array;
    }
}
