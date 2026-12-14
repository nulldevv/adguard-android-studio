package com.adguard.mobile.multikit.common.ui.stories;

/** StoryPlaybackState.kt */
public final class c$d implements com.adguard.mobile.multikit.common.ui.stories.c {
    public final java.util.Set a;

    public c$d(java.util.Set reasons) {
        kotlin.jvm.internal.p.g((Object) reasons, "reasons");
        this.a = reasons;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.mobile.multikit.common.ui.stories.c$d;
            if (flag) {
                com.adguard.mobile.multikit.common.ui.stories.c$d item = (com.adguard.mobile.multikit.common.ui.stories.c$d) object;
                java.util.Set set = this.a;
                java.util.Set set2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) set, (Object) set2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.Set set = this.a;
        return set.hashCode();
    }

    public String toString() {
        java.util.Set set = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Paused(reasons=");
        stringBuilder.append((Object) set);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
