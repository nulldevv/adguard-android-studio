.class public final Li/d$k;
.super Lkotlin/jvm/internal/r;
.source "ApplicationUpdateManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li/d;->O0()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/n<",
        "+",
        "Ljava/lang/Object;",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lm6/n;",
        "",
        "",
        "invoke",
        "()Lm6/n;",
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
.field public final synthetic e:Li/d;


# direct methods
.method public constructor <init>(Li/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li/d$k;->e:Li/d;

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
    invoke-virtual {p0}, Li/d$k;->invoke()Lm6/n;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lm6/n;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm6/n<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Li/d$k;->e:Li/d;

    invoke-static {v0}, Li/d;->Z1(Li/d;)Lm2/a;

    move-result-object v0

    invoke-virtual {v0}, Lm2/a;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT2/l;

    if-eqz v0, :cond_0

    sget-object v1, Li/e;->m:Li/e$a;

    iget-object v2, p0, Li/d$k;->e:Li/d;

    invoke-static {v2}, Li/d;->b2(Li/d;)La3/c;

    move-result-object v2

    invoke-static {v0, v1, v2}, LT2/m;->a(LT2/l;La3/a;La3/c;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li/e;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    .line 3
    sget-object v0, Li/d$d$a;->a:Li/d$d$a;

    goto :goto_2

    .line 4
    :cond_1
    invoke-virtual {v0}, Li/e;->b()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-static {v1}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    .line 5
    :cond_2
    new-instance v1, Li/d$d$c;

    new-instance v2, Li/c;

    invoke-virtual {v0}, Li/e;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Li/e;->d()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Li/e;->b()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Li/e;->a()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v3, v4, v5, v0}, Li/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Li/d$d$c;-><init>(Li/c;)V

    move-object v0, v1

    goto :goto_2

    .line 6
    :cond_3
    :goto_1
    sget-object v0, Li/d$d$b;->a:Li/d$d$b;

    .line 7
    :goto_2
    new-instance v1, Li/d$b$a;

    invoke-direct {v1, v0}, Li/d$b$a;-><init>(Li/d$d;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    return-object v0
.end method
