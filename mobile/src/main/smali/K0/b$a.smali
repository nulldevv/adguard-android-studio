.class public final LK0/b$a;
.super Ljava/lang/Object;
.source "PlusManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LK0/b$a;",
        "",
        "LN0/k;",
        "defaultCachedPlusState",
        "<init>",
        "(LN0/k;)V",
        "a",
        "LN0/k;",
        "()LN0/k;",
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
.field public final a:LN0/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, LK0/b$a;-><init>(LN0/k;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(LN0/k;)V
    .locals 1

    const-string v0, "defaultCachedPlusState"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LK0/b$a;->a:LN0/k;

    return-void
.end method

.method public synthetic constructor <init>(LN0/k;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 4
    sget-object p1, LN0/k$t;->e:LN0/k$t;

    .line 5
    :cond_0
    invoke-direct {p0, p1}, LK0/b$a;-><init>(LN0/k;)V

    return-void
.end method


# virtual methods
.method public final a()LN0/k;
    .locals 1

    .line 1
    iget-object v0, p0, LK0/b$a;->a:LN0/k;

    .line 2
    .line 3
    return-object v0
.end method
