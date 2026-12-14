package androidx.navigation;

/** ActionOnlyNavDirections.kt */
public final class ActionOnlyNavDirections implements androidx.navigation.NavDirections {
    private final int actionId;
    private final android.os.Bundle arguments;

    public ActionOnlyNavDirections(int value) {
        this.actionId = value;
        android.os.Bundle bundle = new android.os.Bundle();
        this.arguments = bundle;
    }

    public static androidx.navigation.ActionOnlyNavDirections copy$default(androidx.navigation.ActionOnlyNavDirections actionOnlyNavDirections, int value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            return actionOnlyNavDirections.copy(value);
        }
        int value4 = actionOnlyNavDirections.actionId;
        return actionOnlyNavDirections.copy(value4);
    }

    public final int component1() {
        return this.actionId;
    }

    public final androidx.navigation.ActionOnlyNavDirections copy(int value) {
        return new androidx.navigation.ActionOnlyNavDirections(value);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.navigation.ActionOnlyNavDirections.class;
            boolean flag = kotlin.jvm.internal.p.b((Object) type2, (Object) type);
            if (flag) {
                androidx.navigation.ActionOnlyNavDirections actionOnlyNavDirections = (androidx.navigation.ActionOnlyNavDirections) object;
                int value = this.getActionId();
                int value2 = actionOnlyNavDirections.getActionId();
                if (value != value2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int getActionId() {
        return this.actionId;
    }

    public android.os.Bundle getArguments() {
        return this.arguments;
    }

    public int hashCode() {
        int value = this.getActionId();
        return (31 + value);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActionOnlyNavDirections(actionId=");
        int value = this.getActionId();
        stringBuilder.append(value);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
