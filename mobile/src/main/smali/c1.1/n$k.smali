.class public final Lc1/n$k;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc1/n;->D(LL5/l;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/List<",
        "+",
        "Lc1/a;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "",
        "Lc1/a;",
        "invoke",
        "()Ljava/util/List;",
        "<anonymous>"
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


# direct methods
.method public constructor <init>(Lc1/n;LL5/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/n$k;->e:Lc1/n;

    .line 2
    .line 3
    iput-object p2, p0, Lc1/n$k;->i:LL5/l;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc1/n$k;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc1/a;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lc1/n$k;->e:Lc1/n;

    invoke-static {v0}, Lc1/n;->b(Lc1/n;)Ld1/a;

    move-result-object v0

    iget-object v1, p0, Lc1/n$k;->i:LL5/l;

    invoke-virtual {v0, v1}, Ld1/a;->d(LL5/l;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
