.class public LL3/i;
.super LL3/u;
.source "CustomSettingsHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL3/i$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0016\u0018\u00002\u00020\u0001:\u0001\u0005B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u0013\u001a\u0004\u0008\u0019\u0010\u0015\"\u0004\u0008\u001a\u0010\u0017R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u0013\u001a\u0004\u0008\u0005\u0010\u0015\"\u0004\u0008\u001c\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0013\u001a\u0004\u0008\u000b\u0010\u0015\"\u0004\u0008\u001e\u0010\u0017\u00a8\u0006 "
    }
    d2 = {
        "LL3/i;",
        "LL3/u;",
        "<init>",
        "()V",
        "LL3/i$a;",
        "a",
        "LL3/i$a;",
        "e",
        "()LL3/i$a;",
        "searchHandler",
        "LM3/b;",
        "b",
        "LM3/b;",
        "c",
        "()LM3/b;",
        "setPrimaryTransformStrategy",
        "(LM3/b;)V",
        "primaryTransformStrategy",
        "",
        "Z",
        "f",
        "()Z",
        "setSynchronizationAllowed",
        "(Z)V",
        "synchronizationAllowed",
        "d",
        "setResetCacheWhenSpaceBecomeInactive",
        "resetCacheWhenSpaceBecomeInactive",
        "setAddAnchor",
        "addAnchor",
        "g",
        "immediateScrollOnFocus",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LL3/i$a;

.field public b:LM3/b;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LL3/u;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LL3/i$a;

    .line 5
    .line 6
    invoke-direct {v0}, LL3/i$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LL3/i;->a:LL3/i$a;

    .line 10
    .line 11
    sget-object v0, LM3/b;->GetActual:LM3/b;

    .line 12
    .line 13
    iput-object v0, p0, LL3/i;->b:LM3/b;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, LL3/i;->c:Z

    .line 17
    .line 18
    iput-boolean v0, p0, LL3/i;->e:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/i;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/i;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public c()LM3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->b:LM3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/i;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final e()LL3/i$a;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->a:LL3/i$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/i;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public final g(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LL3/i;->f:Z

    .line 2
    .line 3
    return-void
.end method
