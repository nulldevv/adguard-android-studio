package androidx.room;

import androidx.sqlite.p274db.SupportSQLiteDatabase;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "obj", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "invoke"}, m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
public final class C3778x4ec8cd3b extends Lambda implements Function1<SupportSQLiteDatabase, String> {
    public static final C3778x4ec8cd3b INSTANCE = new C3778x4ec8cd3b();

    public C3778x4ec8cd3b() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final String invoke(SupportSQLiteDatabase obj) {
        Intrinsics3.m34267g(obj, "obj");
        return obj.getPath();
    }
}
