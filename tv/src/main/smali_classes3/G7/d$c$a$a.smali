.class public final LG7/d$c$a$a;
.super Lkotlin/jvm/internal/r;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG7/d$c$a;->a(Lq7/f;)LR6/e;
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
        "LS6/c;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LG7/d;

.field public final synthetic i:Ll7/g;


# direct methods
.method public constructor <init>(LG7/d;Ll7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/d$c$a$a;->e:LG7/d;

    .line 2
    .line 3
    iput-object p2, p0, LG7/d$c$a$a;->i:Ll7/g;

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
    invoke-virtual {p0}, LG7/d$c$a$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LS6/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LG7/d$c$a$a;->e:LG7/d;

    invoke-virtual {v0}, LG7/d;->W0()LE7/m;

    move-result-object v0

    invoke-virtual {v0}, LE7/m;->c()LE7/k;

    move-result-object v0

    invoke-virtual {v0}, LE7/k;->d()LE7/c;

    move-result-object v0

    iget-object v1, p0, LG7/d$c$a$a;->e:LG7/d;

    invoke-virtual {v1}, LG7/d;->b1()LE7/A$a;

    move-result-object v1

    iget-object v2, p0, LG7/d$c$a$a;->i:Ll7/g;

    invoke-interface {v0, v1, v2}, LE7/f;->e(LE7/A;Ll7/g;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
