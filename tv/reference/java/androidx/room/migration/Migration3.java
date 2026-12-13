package androidx.room.migration;

import androidx.sqlite.p247db.SupportSQLiteDatabase;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.room.migration.MigrationKt, reason: use source file name */
/* JADX INFO: compiled from: Migration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"", "startVersion", "endVersion", "Lkotlin/Function1;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "Lm6/E;", "migrate", "Landroidx/room/migration/Migration;", "Migration", "(IILkotlin/jvm/functions/Function1;)Landroidx/room/migration/Migration;", "room-ktx_release"}, m19803k = 2, m19804mv = {1, 7, 1})
public final class Migration3 {
    public static final Migration Migration(int i9, int i10, Function1<? super SupportSQLiteDatabase, Unit> migrate) {
        Intrinsics.m19859f(migrate, "migrate");
        return new Migration2(i9, i10, migrate);
    }
}
