.class public final Lb7/h$a;
.super Lkotlin/jvm/internal/r;
.source "JavaAnnotationMapper.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb7/h;-><init>(Lh7/a;Ld7/g;)V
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
        "*>;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lb7/h;


# direct methods
.method public constructor <init>(Lb7/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/h$a;->e:Lb7/h;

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
    invoke-virtual {p0}, Lb7/h$a;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 2
    sget-object v0, Lb7/d;->a:Lb7/d;

    iget-object v1, p0, Lb7/h$a;->e:Lb7/h;

    invoke-virtual {v1}, Lb7/b;->b()Lh7/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb7/d;->a(Lh7/b;)Lw7/g;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    sget-object v1, Lb7/c;->a:Lb7/c;

    invoke-virtual {v1}, Lb7/c;->c()Lq7/f;

    move-result-object v1

    invoke-static {v1, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    invoke-static {v0}, Ln6/L;->e(Lm6/n;)Ljava/util/Map;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    move-result-object v0

    :cond_1
    return-object v0
.end method
