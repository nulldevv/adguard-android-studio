.class public final Lio/sentry/android/sqlite/c$e;
.super Lkotlin/jvm/internal/r;
.source "SentrySupportSQLiteDatabase.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/android/sqlite/c;->query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Landroid/database/Cursor;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroid/database/Cursor;",
        "a",
        "()Landroid/database/Cursor;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lio/sentry/android/sqlite/c;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:[Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lio/sentry/android/sqlite/c;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/sqlite/c$e;->e:Lio/sentry/android/sqlite/c;

    .line 2
    .line 3
    iput-object p2, p0, Lio/sentry/android/sqlite/c$e;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lio/sentry/android/sqlite/c$e;->j:[Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Landroid/database/Cursor;
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/sqlite/c$e;->e:Lio/sentry/android/sqlite/c;

    .line 2
    .line 3
    invoke-static {v0}, Lio/sentry/android/sqlite/c;->f(Lio/sentry/android/sqlite/c;)Landroidx/sqlite/db/SupportSQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lio/sentry/android/sqlite/c$e;->i:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lio/sentry/android/sqlite/c$e;->j:[Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, Landroidx/sqlite/db/SupportSQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/sqlite/c$e;->a()Landroid/database/Cursor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
