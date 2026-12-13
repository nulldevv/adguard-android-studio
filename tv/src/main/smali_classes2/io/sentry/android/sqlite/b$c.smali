.class public final Lio/sentry/android/sqlite/b$c;
.super Lkotlin/jvm/internal/r;
.source "SentryCrossProcessCursor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/android/sqlite/b;->onMove(II)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Lio/sentry/android/sqlite/b;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lio/sentry/android/sqlite/b;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/sqlite/b$c;->e:Lio/sentry/android/sqlite/b;

    .line 2
    .line 3
    iput p2, p0, Lio/sentry/android/sqlite/b$c;->i:I

    .line 4
    .line 5
    iput p3, p0, Lio/sentry/android/sqlite/b$c;->j:I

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 3

    .line 2
    iget-object v0, p0, Lio/sentry/android/sqlite/b$c;->e:Lio/sentry/android/sqlite/b;

    invoke-static {v0}, Lio/sentry/android/sqlite/b;->f(Lio/sentry/android/sqlite/b;)Landroid/database/CrossProcessCursor;

    move-result-object v0

    iget v1, p0, Lio/sentry/android/sqlite/b$c;->i:I

    iget v2, p0, Lio/sentry/android/sqlite/b$c;->j:I

    invoke-interface {v0, v1, v2}, Landroid/database/CrossProcessCursor;->onMove(II)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/sqlite/b$c;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
