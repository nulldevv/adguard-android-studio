.class public final LC/b;
.super Ljava/lang/Object;
.source "FlmBootstrapAfterMigration.kt"

# interfaces
.implements LC/a;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LC/b;",
        "LC/a;",
        "Lq3/h;",
        "migrationManager",
        "bootstrap",
        "<init>",
        "(Lq3/h;LC/a;)V",
        "Lm6/E;",
        "a",
        "()V",
        "Lq3/h;",
        "b",
        "LC/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lq3/h;

.field public final b:LC/a;


# direct methods
.method public constructor <init>(Lq3/h;LC/a;)V
    .locals 1

    .line 1
    const-string v0, "migrationManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bootstrap"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LC/b;->a:Lq3/h;

    .line 15
    .line 16
    iput-object p2, p0, LC/b;->b:LC/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LC/b;->a:Lq3/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lq3/h;->a()Lq3/k$a;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC/b;->b:LC/a;

    .line 7
    .line 8
    invoke-interface {v0}, LC/a;->a()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
