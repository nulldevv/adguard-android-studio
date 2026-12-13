package p208X0;

import p237a2.AppsAndCompaniesStatisticsAssistant;
import p353k3.Row2;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X0.b, reason: use source file name */
/* JADX INFO: compiled from: AggregatedCompaniesStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00102\u00020\u0001:\u0001\fB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LX0/b;", "", "La2/a;", "appsAndCompaniesStatisticsAssistant", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lk3/e;", "Lm6/E;", "databaseCursorAccess", "<init>", "(La2/a;Lkotlin/jvm/functions/Function2;)V", "a", "La2/a;", "b", "Lkotlin/jvm/functions/Function2;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AggregatedCompaniesStatisticsAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f6167d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AggregatedCompaniesStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseCursorAccess;

    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedCompaniesStatisticsAssistant(AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant, Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseCursorAccess) {
        Intrinsics.m19859f(appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        Intrinsics.m19859f(databaseCursorAccess, "databaseCursorAccess");
        this.appsAndCompaniesStatisticsAssistant = appsAndCompaniesStatisticsAssistant;
        this.databaseCursorAccess = databaseCursorAccess;
    }
}
