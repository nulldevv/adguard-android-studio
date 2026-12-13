.class public final Lio/sentry/android/sqlite/d;
.super Ljava/lang/Object;
.source "SentrySupportSQLiteOpenHelper.kt"

# interfaces
.implements Landroidx/sqlite/db/SupportSQLiteOpenHelper;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/android/sqlite/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\n\u0018\u0000 #2\u00020\u0001:\u0001$B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0014\u001a\u0004\u0008\u0019\u0010\u0016R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\u0016R\u0014\u0010\"\u001a\u00020\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010\u0016\u00a8\u0006%"
    }
    d2 = {
        "Lio/sentry/android/sqlite/d;",
        "Landroidx/sqlite/db/SupportSQLiteOpenHelper;",
        "delegate",
        "<init>",
        "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V",
        "Lm6/E;",
        "close",
        "()V",
        "",
        "enabled",
        "setWriteAheadLoggingEnabled",
        "(Z)V",
        "e",
        "Landroidx/sqlite/db/SupportSQLiteOpenHelper;",
        "Lio/sentry/android/sqlite/a;",
        "i",
        "Lio/sentry/android/sqlite/a;",
        "sqLiteSpanManager",
        "Landroidx/sqlite/db/SupportSQLiteDatabase;",
        "j",
        "Lm6/g;",
        "u",
        "()Landroidx/sqlite/db/SupportSQLiteDatabase;",
        "sentryWritableDatabase",
        "k",
        "o",
        "sentryReadableDatabase",
        "",
        "getDatabaseName",
        "()Ljava/lang/String;",
        "databaseName",
        "getWritableDatabase",
        "writableDatabase",
        "getReadableDatabase",
        "readableDatabase",
        "l",
        "a",
        "sentry-android-sqlite_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final l:Lio/sentry/android/sqlite/d$a;


# instance fields
.field public final e:Landroidx/sqlite/db/SupportSQLiteOpenHelper;

.field public final i:Lio/sentry/android/sqlite/a;

.field public final j:Lm6/g;

.field public final k:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lio/sentry/android/sqlite/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lio/sentry/android/sqlite/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lio/sentry/android/sqlite/d;->l:Lio/sentry/android/sqlite/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lio/sentry/android/sqlite/d;->e:Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 4
    new-instance v0, Lio/sentry/android/sqlite/a;

    invoke-interface {p1}, Landroidx/sqlite/db/SupportSQLiteOpenHelper;->getDatabaseName()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v2, p1, v1, v2}, Lio/sentry/android/sqlite/a;-><init>(Lio/sentry/O;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    iput-object v0, p0, Lio/sentry/android/sqlite/d;->i:Lio/sentry/android/sqlite/a;

    .line 5
    new-instance p1, Lio/sentry/android/sqlite/d$c;

    invoke-direct {p1, p0}, Lio/sentry/android/sqlite/d$c;-><init>(Lio/sentry/android/sqlite/d;)V

    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/sqlite/d;->j:Lm6/g;

    .line 6
    new-instance p1, Lio/sentry/android/sqlite/d$b;

    invoke-direct {p1, p0}, Lio/sentry/android/sqlite/d$b;-><init>(Lio/sentry/android/sqlite/d;)V

    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/sqlite/d;->k:Lm6/g;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lio/sentry/android/sqlite/d;-><init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V

    return-void
.end method

.method public static final synthetic f(Lio/sentry/android/sqlite/d;)Landroidx/sqlite/db/SupportSQLiteOpenHelper;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/sqlite/d;->e:Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(Lio/sentry/android/sqlite/d;)Lio/sentry/android/sqlite/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/sqlite/d;->i:Lio/sentry/android/sqlite/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final m(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper;
    .locals 1
    .annotation runtime LA6/b;
    .end annotation

    .line 1
    sget-object v0, Lio/sentry/android/sqlite/d;->l:Lio/sentry/android/sqlite/d$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lio/sentry/android/sqlite/d$a;->a(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/d;->e:Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/sqlite/db/SupportSQLiteOpenHelper;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/d;->e:Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/sqlite/db/SupportSQLiteOpenHelper;->getDatabaseName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getReadableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/sqlite/d;->o()Landroidx/sqlite/db/SupportSQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getWritableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/sqlite/d;->u()Landroidx/sqlite/db/SupportSQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final o()Landroidx/sqlite/db/SupportSQLiteDatabase;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/d;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/sqlite/db/SupportSQLiteDatabase;

    .line 8
    .line 9
    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1
    .annotation build Landroidx/annotation/RequiresApi;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/d;->e:Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroidx/sqlite/db/SupportSQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u()Landroidx/sqlite/db/SupportSQLiteDatabase;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/d;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/sqlite/db/SupportSQLiteDatabase;

    .line 8
    .line 9
    return-object v0
.end method
