.class public final LL3/i$a;
.super LL3/u;
.source "CustomSettingsHandler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL3/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "LL3/i$a;",
        "LL3/u;",
        "<init>",
        "()V",
        "LM3/b;",
        "a",
        "LM3/b;",
        "()LM3/b;",
        "setPrimaryTransformStrategy",
        "(LM3/b;)V",
        "primaryTransformStrategy",
        "",
        "b",
        "Z",
        "()Z",
        "setSynchronizationAllowed",
        "(Z)V",
        "synchronizationAllowed",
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
.field public a:LM3/b;

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LL3/u;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LM3/b;->GetActual:LM3/b;

    .line 5
    .line 6
    iput-object v0, p0, LL3/i$a;->a:LM3/b;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LL3/i$a;->b:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()LM3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i$a;->a:LM3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/i$a;->b:Z

    .line 2
    .line 3
    return v0
.end method
