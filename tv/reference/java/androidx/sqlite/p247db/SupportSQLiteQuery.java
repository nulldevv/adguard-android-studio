package androidx.sqlite.p247db;

import p522kotlin.Metadata;

/* JADX INFO: compiled from: SupportSQLiteQuery.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m19802d2 = {"Landroidx/sqlite/db/SupportSQLiteQuery;", "", "Landroidx/sqlite/db/SupportSQLiteProgram;", "statement", "Lm6/E;", "bindTo", "(Landroidx/sqlite/db/SupportSQLiteProgram;)V", "", "getSql", "()Ljava/lang/String;", "sql", "", "getArgCount", "()I", "argCount", "sqlite_release"}, m19803k = 1, m19804mv = {1, 7, 1})
public interface SupportSQLiteQuery {
    void bindTo(SupportSQLiteProgram statement);

    int getArgCount();

    String getSql();
}
