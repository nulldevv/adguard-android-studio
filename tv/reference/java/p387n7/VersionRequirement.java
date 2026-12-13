package p387n7;

import java.util.List;
import p367l7.C6548v;
import p367l7.C6549w;
import p386n6.Collections5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.h, reason: use source file name */
/* JADX INFO: compiled from: VersionRequirement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class VersionRequirement {

    /* JADX INFO: renamed from: b */
    public static final a f18885b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final VersionRequirement f18886c = new VersionRequirement(Collections5.m22325m());

    /* JADX INFO: renamed from: a */
    public final List<C6548v> f18887a;

    /* JADX INFO: renamed from: n7.h$a */
    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final VersionRequirement m22410a(C6549w table) {
            Intrinsics.m19859f(table, "table");
            if (table.m21121v() == 0) {
                return m22411b();
            }
            List<C6548v> listM21122w = table.m21122w();
            Intrinsics.m19858e(listM21122w, "getRequirementList(...)");
            return new VersionRequirement(listM21122w, null);
        }

        /* JADX INFO: renamed from: b */
        public final VersionRequirement m22411b() {
            return VersionRequirement.f18886c;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ VersionRequirement(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public VersionRequirement(List<C6548v> list) {
        this.f18887a = list;
    }
}
