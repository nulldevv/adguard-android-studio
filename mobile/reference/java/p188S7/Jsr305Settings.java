package p188S7;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p368i8.FqName;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.z, reason: use source file name */
/* JADX INFO: compiled from: Jsr305Settings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Jsr305Settings {

    /* JADX INFO: renamed from: a */
    public final ReportLevel f9540a;

    /* JADX INFO: renamed from: b */
    public final ReportLevel f9541b;

    /* JADX INFO: renamed from: c */
    public final Map<FqName, ReportLevel> f9542c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f9543d;

    /* JADX INFO: renamed from: e */
    public final boolean f9544e;

    /* JADX INFO: renamed from: S7.z$a */
    /* JADX INFO: compiled from: Jsr305Settings.kt */
    public static final class a extends Lambda implements InterfaceC10177a<String[]> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String[] invoke() {
            Jsr305Settings jsr305Settings = Jsr305Settings.this;
            List listM28614c = CollectionsJVM.m28614c();
            listM28614c.add(jsr305Settings.m11026a().getDescription());
            ReportLevel reportLevelM11027b = jsr305Settings.m11027b();
            if (reportLevelM11027b != null) {
                listM28614c.add("under-migration:" + reportLevelM11027b.getDescription());
            }
            for (Map.Entry<FqName, ReportLevel> entry : jsr305Settings.m11028c().entrySet()) {
                listM28614c.add('@' + entry.getKey() + CoreConstants.COLON_CHAR + entry.getValue().getDescription());
            }
            return (String[]) CollectionsJVM.m28612a(listM28614c).toArray(new String[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Jsr305Settings(ReportLevel globalLevel, ReportLevel reportLevel, Map<FqName, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        Intrinsics3.m34267g(globalLevel, "globalLevel");
        Intrinsics3.m34267g(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f9540a = globalLevel;
        this.f9541b = reportLevel;
        this.f9542c = userDefinedLevelForSpecificAnnotation;
        this.f9543d = LazyJVM.m27662b(new a());
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f9544e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public final ReportLevel m11026a() {
        return this.f9540a;
    }

    /* JADX INFO: renamed from: b */
    public final ReportLevel m11027b() {
        return this.f9541b;
    }

    /* JADX INFO: renamed from: c */
    public final Map<FqName, ReportLevel> m11028c() {
        return this.f9542c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11029d() {
        return this.f9544e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f9540a == jsr305Settings.f9540a && this.f9541b == jsr305Settings.f9541b && Intrinsics3.m34262b(this.f9542c, jsr305Settings.f9542c);
    }

    public int hashCode() {
        int iHashCode = this.f9540a.hashCode() * 31;
        ReportLevel reportLevel = this.f9541b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f9542c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f9540a + ", migrationLevel=" + this.f9541b + ", userDefinedLevelForSpecificAnnotation=" + this.f9542c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i10 & 2) != 0 ? null : reportLevel2, (i10 & 4) != 0 ? Maps2.m28278h() : map);
    }
}
