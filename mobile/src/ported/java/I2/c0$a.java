package I2;

/** UpdateChannelViewModel.kt */
public final class c0$a {
    public final com.adguard.android.storage.UpdateChannel a;
    public final boolean b;

    public c0$a(com.adguard.android.storage.UpdateChannel selectedChannel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) selectedChannel, "selectedChannel");
        this.a = selectedChannel;
        this.b = flag;
    }

    public final com.adguard.android.storage.UpdateChannel a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.c0$a;
            if (flag) {
                I2.c0$a item = (I2.c0$a) object;
                com.adguard.android.storage.UpdateChannel updateChannel = this.a;
                com.adguard.android.storage.UpdateChannel updateChannel2 = item.a;
                if (updateChannel == updateChannel2) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.adguard.android.storage.UpdateChannel updateChannel = this.a;
        int value = updateChannel.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        com.adguard.android.storage.UpdateChannel updateChannel = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(selectedChannel=");
        stringBuilder.append((Object) updateChannel);
        stringBuilder.append(", showBackupDialog=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
