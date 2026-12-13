package p242a7;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.CollectionsJVM;
import p386n6.Maps2;
import p417q7.FqName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.z, reason: use source file name */
/* JADX INFO: compiled from: Jsr305Settings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Jsr305Settings {

    /* JADX INFO: renamed from: a */
    public final ReportLevel f7104a;

    /* JADX INFO: renamed from: b */
    public final ReportLevel f7105b;

    /* JADX INFO: renamed from: c */
    public final Map<FqName, ReportLevel> f7106c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f7107d;

    /* JADX INFO: renamed from: e */
    public final boolean f7108e;

    /* JADX INFO: renamed from: a7.z$a */
    /* JADX INFO: compiled from: Jsr305Settings.kt */
    public static final class a extends Lambda implements InterfaceC0107a<String[]> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String[] invoke() {
            Jsr305Settings jsr305Settings = Jsr305Settings.this;
            List listM22315c = CollectionsJVM.m22315c();
            listM22315c.add(jsr305Settings.m8897a().getDescription());
            ReportLevel reportLevelM8898b = jsr305Settings.m8898b();
            if (reportLevelM8898b != null) {
                listM22315c.add("under-migration:" + reportLevelM8898b.getDescription());
            }
            for (Map.Entry<FqName, ReportLevel> entry : jsr305Settings.m8899c().entrySet()) {
                listM22315c.add('@' + entry.getKey() + CoreConstants.COLON_CHAR + entry.getValue().getDescription());
            }
            return (String[]) CollectionsJVM.m22313a(listM22315c).toArray(new String[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Jsr305Settings(ReportLevel globalLevel, ReportLevel reportLevel, Map<FqName, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        Intrinsics.m19859f(globalLevel, "globalLevel");
        Intrinsics.m19859f(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f7104a = globalLevel;
        this.f7105b = reportLevel;
        this.f7106c = userDefinedLevelForSpecificAnnotation;
        this.f7107d = LazyJVM.m21605a(new a());
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f7108e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public final ReportLevel m8897a() {
        return this.f7104a;
    }

    /* JADX INFO: renamed from: b */
    public final ReportLevel m8898b() {
        return this.f7105b;
    }

    /* JADX INFO: renamed from: c */
    public final Map<FqName, ReportLevel> m8899c() {
        return this.f7106c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8900d() {
        return this.f7108e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f7104a == jsr305Settings.f7104a && this.f7105b == jsr305Settings.f7105b && Intrinsics.m19854a(this.f7106c, jsr305Settings.f7106c);
    }

    public int hashCode() {
        int iHashCode = this.f7104a.hashCode() * 31;
        ReportLevel reportLevel = this.f7105b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f7106c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f7104a + ", migrationLevel=" + this.f7105b + ", userDefinedLevelForSpecificAnnotation=" + this.f7106c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i9 & 2) != 0 ? null : reportLevel2, (i9 & 4) != 0 ? Maps2.m21986h() : map);
    }
}
