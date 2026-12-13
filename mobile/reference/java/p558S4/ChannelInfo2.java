package p558S4;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: S4.c, reason: use source file name */
/* JADX INFO: compiled from: ChannelInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00068&X¦\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\bR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"LS4/c;", "", "", "getId", "()Ljava/lang/String;", "id", "", "getNameId", "()I", "nameId", "getDescriptionId", "descriptionId", "getImportance", "getImportance$annotations", "()V", "importance", "LS4/d;", "getGroup", "()LS4/d;", "group", "", "getShowBadge", "()Z", "showBadge", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ChannelInfo2 {

    /* JADX INFO: renamed from: S4.c$a */
    /* JADX INFO: compiled from: ChannelInfo.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m10811a(ChannelInfo2 channelInfo2) {
            return false;
        }
    }

    int getDescriptionId();

    Group2 getGroup();

    String getId();

    int getImportance();

    int getNameId();

    boolean getShowBadge();
}
