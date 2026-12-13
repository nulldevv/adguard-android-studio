.class public final Lq3/i$b$b;
.super Lq3/i$b;
.source "MigrationManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq3/i$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lq3/i$b$b;",
        "Lq3/i$b;",
        "Lq3/k$a;",
        "finished",
        "<init>",
        "(Lq3/k$a;)V",
        "a",
        "Lq3/k$a;",
        "()Lq3/k$a;",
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
.field public final a:Lq3/k$a;


# direct methods
.method public constructor <init>(Lq3/k$a;)V
    .locals 1

    .line 1
    const-string v0, "finished"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lq3/i$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lq3/i$b$b;->a:Lq3/k$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lq3/k$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lq3/i$b$b;->a:Lq3/k$a;

    .line 2
    .line 3
    return-object v0
.end method
