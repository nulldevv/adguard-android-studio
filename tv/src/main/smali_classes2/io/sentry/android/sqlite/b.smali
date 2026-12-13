.class public final Lio/sentry/android/sqlite/b;
.super Ljava/lang/Object;
.source "SentryCrossProcessCursor.kt"

# interfaces
.implements Landroid/database/CrossProcessCursor;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0002\u0008\t\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\n\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\n\u001a\u00020\tH\u0096\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000bJ(\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000c2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tH\u0097\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ \u0010\u0015\u001a\n \u000f*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\u000c2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005H\u0096\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u000c2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005H\u0096\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ \u0010\u001c\u001a\n \u000f*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ6\u0010\u001f\u001a(\u0012\u000c\u0012\n \u000f*\u0004\u0018\u00010\u00050\u0005 \u000f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u000f*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u001e0\u001eH\u0096\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0018\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008\"\u0010#J\u0018\u0010%\u001a\n \u000f*\u0004\u0018\u00010$0$H\u0096\u0001\u00a2\u0006\u0004\u0008%\u0010&J\u0018\u0010(\u001a\u00020\'2\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008(\u0010)J\u0018\u0010*\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008*\u0010+J\u0018\u0010-\u001a\u00020,2\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u0018\u00100\u001a\n \u000f*\u0004\u0018\u00010/0/H\u0096\u0001\u00a2\u0006\u0004\u00080\u00101J\u0010\u00102\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u00082\u0010\u0018J\u0018\u00104\u001a\u0002032\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u00084\u00105J \u00106\u001a\n \u000f*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u00086\u0010\u001dJ\u0018\u00107\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u00087\u0010+J\u0010\u00109\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u00089\u0010:J\u0018\u0010<\u001a\n \u000f*\u0004\u0018\u00010;0;H\u0096\u0001\u00a2\u0006\u0004\u0008<\u0010=J\u0010\u0010>\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008>\u0010:J\u0010\u0010?\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008?\u0010:J\u0010\u0010@\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008@\u0010:J\u0010\u0010A\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008A\u0010:J\u0010\u0010B\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008B\u0010:J\u0018\u0010C\u001a\u0002082\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008C\u0010DJ\u0018\u0010E\u001a\u0002082\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008E\u0010DJ\u0010\u0010F\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008F\u0010:J\u0010\u0010G\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008G\u0010:J\u0010\u0010H\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008H\u0010:J\u0018\u0010I\u001a\u0002082\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0001\u00a2\u0006\u0004\u0008I\u0010DJ\u0010\u0010J\u001a\u000208H\u0096\u0001\u00a2\u0006\u0004\u0008J\u0010:J \u0010L\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010K0KH\u0096\u0001\u00a2\u0006\u0004\u0008L\u0010MJ \u0010O\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010N0NH\u0096\u0001\u00a2\u0006\u0004\u0008O\u0010PJ\u0010\u0010Q\u001a\u000208H\u0097\u0001\u00a2\u0006\u0004\u0008Q\u0010:J(\u0010R\u001a\n \u000f*\u0004\u0018\u00010$0$2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010$0$H\u0096\u0001\u00a2\u0006\u0004\u0008R\u0010SJ \u0010T\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010$0$H\u0096\u0001\u00a2\u0006\u0004\u0008T\u0010UJ0\u0010W\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010V0V2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010/0/H\u0096\u0001\u00a2\u0006\u0004\u0008W\u0010XJ \u0010Y\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010K0KH\u0096\u0001\u00a2\u0006\u0004\u0008Y\u0010MJ \u0010Z\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010N0NH\u0096\u0001\u00a2\u0006\u0004\u0008Z\u0010PJ\u000f\u0010[\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008[\u0010\u0018J\u001f\u0010^\u001a\u0002082\u0006\u0010\\\u001a\u00020\u000c2\u0006\u0010]\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008^\u0010_J!\u0010b\u001a\u00020\t2\u0006\u0010`\u001a\u00020\u000c2\u0008\u0010a\u001a\u0004\u0018\u00010;H\u0016\u00a2\u0006\u0004\u0008b\u0010cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\u0016\u0010l\u001a\u0002088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010k\u00a8\u0006m"
    }
    d2 = {
        "Lio/sentry/android/sqlite/b;",
        "Landroid/database/CrossProcessCursor;",
        "delegate",
        "Lio/sentry/android/sqlite/a;",
        "spanManager",
        "",
        "sql",
        "<init>",
        "(Landroid/database/CrossProcessCursor;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V",
        "Lm6/E;",
        "close",
        "()V",
        "",
        "p0",
        "Landroid/database/CharArrayBuffer;",
        "kotlin.jvm.PlatformType",
        "p1",
        "copyStringToBuffer",
        "(ILandroid/database/CharArrayBuffer;)V",
        "deactivate",
        "",
        "getBlob",
        "(I)[B",
        "getColumnCount",
        "()I",
        "getColumnIndex",
        "(Ljava/lang/String;)I",
        "getColumnIndexOrThrow",
        "getColumnName",
        "(I)Ljava/lang/String;",
        "",
        "getColumnNames",
        "()[Ljava/lang/String;",
        "",
        "getDouble",
        "(I)D",
        "Landroid/os/Bundle;",
        "getExtras",
        "()Landroid/os/Bundle;",
        "",
        "getFloat",
        "(I)F",
        "getInt",
        "(I)I",
        "",
        "getLong",
        "(I)J",
        "Landroid/net/Uri;",
        "getNotificationUri",
        "()Landroid/net/Uri;",
        "getPosition",
        "",
        "getShort",
        "(I)S",
        "getString",
        "getType",
        "",
        "getWantsAllOnMoveCalls",
        "()Z",
        "Landroid/database/CursorWindow;",
        "getWindow",
        "()Landroid/database/CursorWindow;",
        "isAfterLast",
        "isBeforeFirst",
        "isClosed",
        "isFirst",
        "isLast",
        "isNull",
        "(I)Z",
        "move",
        "moveToFirst",
        "moveToLast",
        "moveToNext",
        "moveToPosition",
        "moveToPrevious",
        "Landroid/database/ContentObserver;",
        "registerContentObserver",
        "(Landroid/database/ContentObserver;)V",
        "Landroid/database/DataSetObserver;",
        "registerDataSetObserver",
        "(Landroid/database/DataSetObserver;)V",
        "requery",
        "respond",
        "(Landroid/os/Bundle;)Landroid/os/Bundle;",
        "setExtras",
        "(Landroid/os/Bundle;)V",
        "Landroid/content/ContentResolver;",
        "setNotificationUri",
        "(Landroid/content/ContentResolver;Landroid/net/Uri;)V",
        "unregisterContentObserver",
        "unregisterDataSetObserver",
        "getCount",
        "oldPosition",
        "newPosition",
        "onMove",
        "(II)Z",
        "position",
        "window",
        "fillWindow",
        "(ILandroid/database/CursorWindow;)V",
        "e",
        "Landroid/database/CrossProcessCursor;",
        "i",
        "Lio/sentry/android/sqlite/a;",
        "j",
        "Ljava/lang/String;",
        "k",
        "Z",
        "isSpanStarted",
        "sentry-android-sqlite_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final e:Landroid/database/CrossProcessCursor;

.field public final i:Lio/sentry/android/sqlite/a;

.field public final j:Ljava/lang/String;

.field public k:Z


# direct methods
.method public constructor <init>(Landroid/database/CrossProcessCursor;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "spanManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "sql"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 20
    .line 21
    iput-object p2, p0, Lio/sentry/android/sqlite/b;->i:Lio/sentry/android/sqlite/a;

    .line 22
    .line 23
    iput-object p3, p0, Lio/sentry/android/sqlite/b;->j:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic f(Lio/sentry/android/sqlite/b;)Landroid/database/CrossProcessCursor;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public copyStringToBuffer(ILandroid/database/CharArrayBuffer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Landroid/database/Cursor;->copyStringToBuffer(ILandroid/database/CharArrayBuffer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public deactivate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->deactivate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public fillWindow(ILandroid/database/CursorWindow;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lio/sentry/android/sqlite/b;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Landroid/database/CrossProcessCursor;->fillWindow(ILandroid/database/CursorWindow;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lio/sentry/android/sqlite/b;->k:Z

    .line 13
    .line 14
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->i:Lio/sentry/android/sqlite/a;

    .line 15
    .line 16
    iget-object v1, p0, Lio/sentry/android/sqlite/b;->j:Ljava/lang/String;

    .line 17
    .line 18
    new-instance v2, Lio/sentry/android/sqlite/b$a;

    .line 19
    .line 20
    invoke-direct {v2, p0, p1, p2}, Lio/sentry/android/sqlite/b$a;-><init>(Lio/sentry/android/sqlite/b;ILandroid/database/CursorWindow;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Lio/sentry/android/sqlite/a;->a(Ljava/lang/String;LB6/a;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getBlob(I)[B
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getColumnCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getColumnIndex(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getColumnIndexOrThrow(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getColumnName(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getColumnName(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getColumnNames()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnNames()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCount()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lio/sentry/android/sqlite/b;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 6
    .line 7
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lio/sentry/android/sqlite/b;->k:Z

    .line 14
    .line 15
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->i:Lio/sentry/android/sqlite/a;

    .line 16
    .line 17
    iget-object v1, p0, Lio/sentry/android/sqlite/b;->j:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v2, Lio/sentry/android/sqlite/b$b;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lio/sentry/android/sqlite/b$b;-><init>(Lio/sentry/android/sqlite/b;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lio/sentry/android/sqlite/a;->a(Ljava/lang/String;LB6/a;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    return v0
.end method

.method public getDouble(I)D
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getDouble(I)D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getExtras()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->getExtras()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getFloat(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getFloat(I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getInt(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getNotificationUri()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->getNotificationUri()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getShort(I)S
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getShort(I)S

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getString(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getType(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getType(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getWantsAllOnMoveCalls()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->getWantsAllOnMoveCalls()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getWindow()Landroid/database/CursorWindow;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/CrossProcessCursor;->getWindow()Landroid/database/CursorWindow;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isAfterLast()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isBeforeFirst()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isFirst()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->isFirst()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isLast()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->isLast()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isNull(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->isNull(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public move(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->move(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public moveToFirst()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public moveToLast()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->moveToLast()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public moveToNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public moveToPosition(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public moveToPrevious()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->moveToPrevious()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onMove(II)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lio/sentry/android/sqlite/b;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Landroid/database/CrossProcessCursor;->onMove(II)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lio/sentry/android/sqlite/b;->k:Z

    .line 14
    .line 15
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->i:Lio/sentry/android/sqlite/a;

    .line 16
    .line 17
    iget-object v1, p0, Lio/sentry/android/sqlite/b;->j:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v2, Lio/sentry/android/sqlite/b$c;

    .line 20
    .line 21
    invoke-direct {v2, p0, p1, p2}, Lio/sentry/android/sqlite/b$c;-><init>(Lio/sentry/android/sqlite/b;II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lio/sentry/android/sqlite/a;->a(Ljava/lang/String;LB6/a;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public registerContentObserver(Landroid/database/ContentObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->registerContentObserver(Landroid/database/ContentObserver;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public registerDataSetObserver(Landroid/database/DataSetObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public requery()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/database/Cursor;->requery()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public respond(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->respond(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public setExtras(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->setExtras(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setNotificationUri(Landroid/content/ContentResolver;Landroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Landroid/database/Cursor;->setNotificationUri(Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public unregisterContentObserver(Landroid/database/ContentObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public unregisterDataSetObserver(Landroid/database/DataSetObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/b;->e:Landroid/database/CrossProcessCursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->unregisterDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
