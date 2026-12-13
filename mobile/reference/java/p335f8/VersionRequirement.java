package p335f8;

import java.util.List;
import p313d8.C7978v;
import p313d8.C7979w;
import p334f7.Collections4;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.h, reason: use source file name */
/* JADX INFO: compiled from: VersionRequirement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class VersionRequirement {

    /* JADX INFO: renamed from: b */
    public static final a f31995b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final VersionRequirement f31996c = new VersionRequirement(Collections4.m28624m());

    /* JADX INFO: renamed from: a */
    public final List<C7978v> f31997a;

    /* JADX INFO: renamed from: f8.h$a */
    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final VersionRequirement m28709a(C7979w table) {
            Intrinsics3.m34267g(table, "table");
            if (table.m27508v() == 0) {
                return m28710b();
            }
            List<C7978v> listM27509w = table.m27509w();
            Intrinsics3.m34266f(listM27509w, "getRequirementList(...)");
            return new VersionRequirement(listM27509w, null);
        }

        /* JADX INFO: renamed from: b */
        public final VersionRequirement m28710b() {
            return VersionRequirement.f31996c;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ VersionRequirement(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public VersionRequirement(List<C7978v> list) {
        this.f31997a = list;
    }
}
