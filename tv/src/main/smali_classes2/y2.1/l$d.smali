.class public final Ly2/l$d;
.super Lkotlin/jvm/internal/r;
.source "DIScope.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly2/l;->h(Ljava/util/HashMap;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:Z

.field public final synthetic i:Ly2/l;

.field public final synthetic j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LB6/a<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLy2/l;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ly2/l;",
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LB6/a<",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Ly2/l$d;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Ly2/l$d;->i:Ly2/l;

    .line 4
    .line 5
    iput-object p3, p0, Ly2/l$d;->j:Ljava/util/HashMap;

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
    invoke-virtual {p0}, Ly2/l$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-boolean v0, p0, Ly2/l$d;->e:Z

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Ly2/l$d;->i:Ly2/l;

    invoke-static {v0}, Ly2/l;->b(Ly2/l;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, Ly2/l$d;->j:Ljava/util/HashMap;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v2, v3}, Ly2/m;->c(Ljava/util/Map;Ljava/util/Map;LB6/o;ILjava/lang/Object;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Ly2/l$d;->i:Ly2/l;

    invoke-static {v0}, Ly2/l;->b(Ly2/l;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, Ly2/l$d;->j:Ljava/util/HashMap;

    sget-object v2, Ly2/l$d$a;->e:Ly2/l$d$a;

    invoke-static {v0, v1, v2}, Ly2/m;->a(Ljava/util/Map;Ljava/util/Map;LB6/o;)V

    :goto_0
    return-void
.end method
