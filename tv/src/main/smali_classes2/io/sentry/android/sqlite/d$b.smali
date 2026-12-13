.class public final Lio/sentry/android/sqlite/d$b;
.super Lkotlin/jvm/internal/r;
.source "SentrySupportSQLiteOpenHelper.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/android/sqlite/d;-><init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lio/sentry/android/sqlite/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lio/sentry/android/sqlite/c;",
        "a",
        "()Lio/sentry/android/sqlite/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lio/sentry/android/sqlite/d;


# direct methods
.method public constructor <init>(Lio/sentry/android/sqlite/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/sqlite/d$b;->e:Lio/sentry/android/sqlite/d;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lio/sentry/android/sqlite/c;
    .locals 3

    .line 1
    new-instance v0, Lio/sentry/android/sqlite/c;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/sqlite/d$b;->e:Lio/sentry/android/sqlite/d;

    .line 4
    .line 5
    invoke-static {v1}, Lio/sentry/android/sqlite/d;->f(Lio/sentry/android/sqlite/d;)Landroidx/sqlite/db/SupportSQLiteOpenHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Landroidx/sqlite/db/SupportSQLiteOpenHelper;->getReadableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lio/sentry/android/sqlite/d$b;->e:Lio/sentry/android/sqlite/d;

    .line 14
    .line 15
    invoke-static {v2}, Lio/sentry/android/sqlite/d;->i(Lio/sentry/android/sqlite/d;)Lio/sentry/android/sqlite/a;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v0, v1, v2}, Lio/sentry/android/sqlite/c;-><init>(Landroidx/sqlite/db/SupportSQLiteDatabase;Lio/sentry/android/sqlite/a;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/sqlite/d$b;->a()Lio/sentry/android/sqlite/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
