.class public final LI2/G$m;
.super Ljava/lang/Object;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "m"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0010\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u000c\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0010\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LI2/G$m;",
        "",
        "LT0/i;",
        "stateInfo",
        "LI2/G$f;",
        "applyingChangesReason",
        "LI2/G$o;",
        "trialStatus",
        "",
        "showHomeBasicLevelText",
        "<init>",
        "(LT0/i;LI2/G$f;LI2/G$o;Z)V",
        "a",
        "LT0/i;",
        "c",
        "()LT0/i;",
        "b",
        "LI2/G$f;",
        "()LI2/G$f;",
        "LI2/G$o;",
        "d",
        "()LI2/G$o;",
        "Z",
        "()Z",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LT0/i;

.field public final b:LI2/G$f;

.field public final c:LI2/G$o;

.field public final d:Z


# direct methods
.method public constructor <init>(LT0/i;LI2/G$f;LI2/G$o;Z)V
    .locals 1

    const-string v0, "stateInfo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "applyingChangesReason"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trialStatus"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI2/G$m;->a:LT0/i;

    .line 3
    iput-object p2, p0, LI2/G$m;->b:LI2/G$f;

    .line 4
    iput-object p3, p0, LI2/G$m;->c:LI2/G$o;

    .line 5
    iput-boolean p4, p0, LI2/G$m;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(LT0/i;LI2/G$f;LI2/G$o;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LI2/G$m;-><init>(LT0/i;LI2/G$f;LI2/G$o;Z)V

    return-void
.end method


# virtual methods
.method public final a()LI2/G$f;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$m;->b:LI2/G$f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI2/G$m;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()LT0/i;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$m;->a:LT0/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LI2/G$o;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$m;->c:LI2/G$o;

    .line 2
    .line 3
    return-object v0
.end method
