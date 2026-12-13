.class public final Lc1/n$x;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc1/n;->Y(LL5/l;Ljava/lang/String;)Ljava/util/Map;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Lc1/g;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "",
        "Lc1/g;",
        "invoke",
        "()Ljava/util/Map;",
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

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc1/n;LL5/l;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/n$x;->e:Lc1/n;

    .line 2
    .line 3
    iput-object p2, p0, Lc1/n$x;->i:LL5/l;

    .line 4
    .line 5
    iput-object p3, p0, Lc1/n$x;->j:Ljava/lang/String;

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
    invoke-virtual {p0}, Lc1/n$x;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc1/g;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lc1/n$x;->e:Lc1/n;

    invoke-static {v0}, Lc1/n;->p(Lc1/n;)Ld1/k;

    move-result-object v0

    iget-object v1, p0, Lc1/n$x;->i:LL5/l;

    iget-object v2, p0, Lc1/n$x;->j:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ld1/k;->c(LL5/l;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
