.class public final LE7/E$b;
.super Lkotlin/jvm/internal/r;
.source "TypeDeserializer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/E;->l(Ll7/q;Z)LI7/O;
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
.field public final synthetic e:LE7/E;

.field public final synthetic i:Ll7/q;


# direct methods
.method public constructor <init>(LE7/E;Ll7/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/E$b;->e:LE7/E;

    .line 2
    .line 3
    iput-object p2, p0, LE7/E$b;->i:Ll7/q;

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
    invoke-virtual {p0}, LE7/E$b;->invoke()Ljava/util/List;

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
    iget-object v0, p0, LE7/E$b;->e:LE7/E;

    invoke-static {v0}, LE7/E;->c(LE7/E;)LE7/m;

    move-result-object v0

    invoke-virtual {v0}, LE7/m;->c()LE7/k;

    move-result-object v0

    invoke-virtual {v0}, LE7/k;->d()LE7/c;

    move-result-object v0

    iget-object v1, p0, LE7/E$b;->i:Ll7/q;

    iget-object v2, p0, LE7/E$b;->e:LE7/E;

    invoke-static {v2}, LE7/E;->c(LE7/E;)LE7/m;

    move-result-object v2

    invoke-virtual {v2}, LE7/m;->g()Ln7/c;

    move-result-object v2

    invoke-interface {v0, v1, v2}, LE7/f;->h(Ll7/q;Ln7/c;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
