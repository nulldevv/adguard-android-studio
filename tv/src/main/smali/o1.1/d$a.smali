.class public final Lo1/d$a;
.super Lkotlin/jvm/internal/r;
.source "CompaniesDataProvider.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/d;-><init>(Lo1/e;LW0/b;La3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "+",
        "Lk1/c;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "",
        "Lk1/c;",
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
.field public final synthetic e:Lo1/d;


# direct methods
.method public constructor <init>(Lo1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/d$a;->e:Lo1/d;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo1/d$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lk1/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lo1/d$a;->e:Lo1/d;

    invoke-static {v0}, Lo1/d;->a(Lo1/d;)Lo1/c;

    move-result-object v0

    .line 3
    sget-object v1, Lt4/b;->a:Lt4/b;

    sget-object v2, Lk1/b;->l:Lk1/b$a;

    iget-object v3, p0, Lo1/d$a;->e:Lo1/d;

    invoke-static {v3}, Lo1/d;->b(Lo1/d;)La3/c;

    move-result-object v3

    .line 4
    const-string v4, "/preset/trackers.json"

    invoke-virtual {v1, v4}, Lt4/b;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {v3, v1, v2}, La3/c;->a(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    move-result-object v1

    :goto_0
    check-cast v1, Lk1/b;

    .line 6
    invoke-virtual {v0, v1}, Lo1/c;->b(Lk1/b;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
