package p010B0;

import p289e.C5315j;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p512P3.ChannelInfo2;
import p512P3.Group2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: B0.a, reason: use source file name */
/* JADX INFO: compiled from: ChannelInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0015\b\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m19802d2 = {"LB0/a;", "", "LP3/c;", "LP3/d;", "group", "<init>", "(Ljava/lang/String;ILP3/d;)V", "LP3/d;", "getGroup", "()LP3/d;", "Protection", "ApplicationUpdate", "Firewall", "AppConflict", "Media", "License", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum ChannelInfo implements ChannelInfo2 {
    Protection { // from class: B0.a.f

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "Protection";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C5315j.f12699g1;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C5315j.f12663a1;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    ApplicationUpdate { // from class: B0.a.b

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "App Updates";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C5315j.f12675c1;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C5315j.f12642W0;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public boolean getShowBadge() {
            return true;
        }
    },
    Firewall { // from class: B0.a.c

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance;

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    AppConflict { // from class: B0.a.a

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance;

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    Media { // from class: B0.a.e

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "Media";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C5315j.f12693f1;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C5315j.f12657Z0;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    },
    License { // from class: B0.a.d

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String id = "License";

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int nameId = C5315j.f12687e1;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int descriptionId = C5315j.f12652Y0;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int importance = 3;

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getDescriptionId() {
            return this.descriptionId;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public String getId() {
            return this.id;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getImportance() {
            return this.importance;
        }

        @Override // p010B0.ChannelInfo, p512P3.ChannelInfo2
        public int getNameId() {
            return this.nameId;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final Group2 group;

    /* synthetic */ ChannelInfo(Group2 group2, DefaultConstructorMarker defaultConstructorMarker) {
        this(group2);
    }

    public static EnumEntries<ChannelInfo> getEntries() {
        return $ENTRIES;
    }

    @Override // p512P3.ChannelInfo2
    public abstract /* synthetic */ int getDescriptionId();

    @Override // p512P3.ChannelInfo2
    public Group2 getGroup() {
        return this.group;
    }

    @Override // p512P3.ChannelInfo2
    public abstract /* synthetic */ String getId();

    @Override // p512P3.ChannelInfo2
    public abstract /* synthetic */ int getImportance();

    @Override // p512P3.ChannelInfo2
    public abstract /* synthetic */ int getNameId();

    @Override // p512P3.ChannelInfo2
    public boolean getShowBadge() {
        return ChannelInfo2.a.m5115a(this);
    }

    ChannelInfo(Group2 group2) {
        this.group = group2;
    }

    /* synthetic */ ChannelInfo(Group2 group2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : group2);
    }
}
