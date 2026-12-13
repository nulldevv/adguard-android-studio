.class public final Lc1/n$u;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc1/n;->V(LL5/l;Ljava/lang/String;)Lc1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lc1/h;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lc1/h;",
        "a",
        "()Lc1/h;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lc1/n;

.field public final synthetic i:LL5/l;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc1/n;LL5/l;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/n$u;->e:Lc1/n;

    .line 2
    .line 3
    iput-object p2, p0, Lc1/n$u;->i:LL5/l;

    .line 4
    .line 5
    iput-object p3, p0, Lc1/n$u;->j:Ljava/lang/String;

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
.method public final a()Lc1/h;
    .locals 3

    .line 1
    iget-object v0, p0, Lc1/n$u;->e:Lc1/n;

    .line 2
    .line 3
    invoke-static {v0}, Lc1/n;->g(Lc1/n;)Ld1/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lc1/n$u;->i:LL5/l;

    .line 8
    .line 9
    iget-object v2, p0, Lc1/n$u;->j:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Ld1/f;->c(LL5/l;Ljava/lang/String;)Lc1/h;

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
    invoke-virtual {p0}, Lc1/n$u;->a()Lc1/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
