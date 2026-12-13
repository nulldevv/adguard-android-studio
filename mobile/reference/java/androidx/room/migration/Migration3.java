package androidx.room.migration;

import androidx.sqlite.p274db.SupportSQLiteDatabase;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.room.migration.MigrationKt, reason: use source file name */
/* JADX INFO: compiled from: Migration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"", "startVersion", "endVersion", "Lkotlin/Function1;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "Le7/E;", "migrate", "Landroidx/room/migration/Migration;", "Migration", "(IILkotlin/jvm/functions/Function1;)Landroidx/room/migration/Migration;", "room-ktx_release"}, m34210k = 2, m34211mv = {1, 7, 1})
public final class Migration3 {
    public static final Migration Migration(int i10, int i11, Function1<? super SupportSQLiteDatabase, Unit> migrate) {
        Intrinsics3.m34267g(migrate, "migrate");
        return new Migration2(i10, i11, migrate);
    }
}
