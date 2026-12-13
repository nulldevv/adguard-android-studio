.class public final Lio/sentry/android/sqlite/b$a;
.super Lkotlin/jvm/internal/r;
.source "SentryCrossProcessCursor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/android/sqlite/b;->fillWindow(ILandroid/database/CursorWindow;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lio/sentry/android/sqlite/b;

.field public final synthetic i:I

.field public final synthetic j:Landroid/database/CursorWindow;


# direct methods
.method public constructor <init>(Lio/sentry/android/sqlite/b;ILandroid/database/CursorWindow;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/sqlite/b$a;->e:Lio/sentry/android/sqlite/b;

    .line 2
    .line 3
    iput p2, p0, Lio/sentry/android/sqlite/b$a;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lio/sentry/android/sqlite/b$a;->j:Landroid/database/CursorWindow;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/sqlite/b$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lio/sentry/android/sqlite/b$a;->e:Lio/sentry/android/sqlite/b;

    invoke-static {v0}, Lio/sentry/android/sqlite/b;->f(Lio/sentry/android/sqlite/b;)Landroid/database/CrossProcessCursor;

    move-result-object v0

    iget v1, p0, Lio/sentry/android/sqlite/b$a;->i:I

    iget-object v2, p0, Lio/sentry/android/sqlite/b$a;->j:Landroid/database/CursorWindow;

    invoke-interface {v0, v1, v2}, Landroid/database/CrossProcessCursor;->fillWindow(ILandroid/database/CursorWindow;)V

    return-void
.end method
