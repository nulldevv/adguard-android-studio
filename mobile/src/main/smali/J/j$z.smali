.class public final LJ/j$z;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/j;->B6(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LJ/j;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJ/j;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ/j;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LJ/j$z;->e:LJ/j;

    .line 2
    .line 3
    iput-object p2, p0, LJ/j$z;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LJ/j$z;->j:Lkotlin/jvm/functions/Function1;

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
    invoke-virtual {p0}, LJ/j$z;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LJ/j$z;->e:LJ/j;

    invoke-static {v0}, LJ/j;->c2(LJ/j;)LF/b;

    move-result-object v0

    new-instance v1, LJ/j$z$a;

    iget-object v2, p0, LJ/j$z;->i:Ljava/util/List;

    iget-object v3, p0, LJ/j$z;->e:LJ/j;

    iget-object v4, p0, LJ/j$z;->j:Lkotlin/jvm/functions/Function1;

    invoke-direct {v1, v2, v3, v4}, LJ/j$z$a;-><init>(Ljava/util/List;LJ/j;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0, v1}, LF/b;->y(Lkotlin/jvm/functions/Function1;)V

    .line 3
    iget-object v0, p0, LJ/j$z;->e:LJ/j;

    invoke-static {v0}, LJ/j;->c2(LJ/j;)LF/b;

    move-result-object v0

    invoke-virtual {v0}, LF/b;->w()V

    return-void
.end method
