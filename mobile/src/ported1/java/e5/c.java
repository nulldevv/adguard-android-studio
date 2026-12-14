package e5;

/** StoryPlaybackSnapshot.kt */
public final class c {
    public final c5.p a;
    public final com.adguard.mobile.multikit.common.ui.stories.c b;

    public c(c5.p item, com.adguard.mobile.multikit.common.ui.stories.c state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        this.a = item;
        this.b = state;
    }

    public final c5.p a() {
        return this.a;
    }

    public final com.adguard.mobile.multikit.common.ui.stories.c b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof e5.c;
            if (flag) {
                e5.c item = (e5.c) object;
                c5.p item2 = this.a;
                c5.p item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    com.adguard.mobile.multikit.common.ui.stories.c item4 = this.b;
                    com.adguard.mobile.multikit.common.ui.stories.c item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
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
        c5.p item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            com.adguard.mobile.multikit.common.ui.stories.c item2 = this.b;
            int value3 = item2.hashCode();
            return (value2 + value3);
        }
        int value4 = (0 * 31);
        com.adguard.mobile.multikit.common.ui.stories.c item3 = this.b;
        int value5 = item3.hashCode();
        return (value4 + value5);
    }

    public String toString() {
        c5.p item = this.a;
        com.adguard.mobile.multikit.common.ui.stories.c item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StoryPlaybackSnapshot(position=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", state=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
