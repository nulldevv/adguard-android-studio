package p061G0;

import p315e.C7996l;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p558S4.ChannelInfo2;
import p558S4.Group2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: G0.a, reason: use source file name */
/* JADX INFO: compiled from: ChannelInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0015\b\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"LG0/a;", "", "LS4/c;", "LS4/d;", "group", "<init>", "(Ljava/lang/String;ILS4/d;)V", "LS4/d;", "getGroup", "()LS4/d;", "Protection", "ApplicationUpdate", "Firewall", "AppConflict", "Media", "License", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum ChannelInfo implements ChannelInfo2 {
    Protection { // from class: G0.a.f

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "Protection";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C7996l.f29957hg;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C7996l.f29700bg;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    ApplicationUpdate { // from class: G0.a.b

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "App Updates";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C7996l.f29785dg;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C7996l.f29529Xf;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public boolean getShowBadge() {
            return true;
        }
    },
    Firewall { // from class: G0.a.c

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance;

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    AppConflict { // from class: G0.a.a

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance;

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    Media { // from class: G0.a.e

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "Media";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C7996l.f29914gg;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C7996l.f29657ag;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    License { // from class: G0.a.d

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "License";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C7996l.f29871fg;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C7996l.f29613Zf;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p061G0.ChannelInfo, p558S4.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final Group2 group;

    /* synthetic */ ChannelInfo(Group2 group2, DefaultConstructorMarker defaultConstructorMarker) {
        this(group2);
    }

    public static EnumEntries<ChannelInfo> getEntries() {
        return $ENTRIES;
    }

    @Override // p558S4.ChannelInfo2
    public abstract /* synthetic */ int getDescriptionId();

    @Override // p558S4.ChannelInfo2
    public Group2 getGroup() {
        return this.group;
    }

    @Override // p558S4.ChannelInfo2
    public abstract /* synthetic */ String getId();

    @Override // p558S4.ChannelInfo2
    public abstract /* synthetic */ int getImportance();

    @Override // p558S4.ChannelInfo2
    public abstract /* synthetic */ int getNameId();

    @Override // p558S4.ChannelInfo2
    public boolean getShowBadge() {
        return ChannelInfo2.a.m10811a(this);
    }

    ChannelInfo(Group2 group2) {
        this.group = group2;
    }

    /* synthetic */ ChannelInfo(Group2 group2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : group2);
    }
}
