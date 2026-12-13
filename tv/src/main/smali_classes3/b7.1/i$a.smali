.class public final Lb7/i$a;
.super Lkotlin/jvm/internal/r;
.source "JavaAnnotationMapper.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb7/i;-><init>(Lh7/a;Ld7/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Map<",
        "Lq7/f;",
        "+",
        "Lw7/g<",
        "+",
        "Ljava/lang/Object;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lb7/i;


# direct methods
.method public constructor <init>(Lb7/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/i$a;->e:Lb7/i;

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
    invoke-virtual {p0}, Lb7/i$a;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Lw7/g<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lb7/i$a;->e:Lb7/i;

    invoke-virtual {v0}, Lb7/b;->b()Lh7/b;

    move-result-object v0

    .line 3
    instance-of v1, v0, Lh7/e;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    sget-object v0, Lb7/d;->a:Lb7/d;

    iget-object v1, p0, Lb7/i$a;->e:Lb7/i;

    invoke-virtual {v1}, Lb7/b;->b()Lh7/b;

    move-result-object v1

    check-cast v1, Lh7/e;

    invoke-interface {v1}, Lh7/e;->e()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb7/d;->c(Ljava/util/List;)Lw7/g;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, v0, Lh7/m;

    if-eqz v0, :cond_1

    sget-object v0, Lb7/d;->a:Lb7/d;

    iget-object v1, p0, Lb7/i$a;->e:Lb7/i;

    invoke-virtual {v1}, Lb7/b;->b()Lh7/b;

    move-result-object v1

    invoke-static {v1}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb7/d;->c(Ljava/util/List;)Lw7/g;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_2

    .line 5
    sget-object v1, Lb7/c;->a:Lb7/c;

    invoke-virtual {v1}, Lb7/c;->d()Lq7/f;

    move-result-object v1

    invoke-static {v1, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    invoke-static {v0}, Ln6/L;->e(Lm6/n;)Ljava/util/Map;

    move-result-object v2

    :cond_2
    if-nez v2, :cond_3

    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    move-result-object v2

    :cond_3
    return-object v2
.end method
