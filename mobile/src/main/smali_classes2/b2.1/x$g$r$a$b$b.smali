.class public final Lb2/x$g$r$a$b$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$r$a$b;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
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
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LO2/k$e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LN2/b;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;LN2/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LO2/k$e;",
            ">;",
            "LN2/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$r$a$b$b;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$r$a$b$b;->i:LN2/b;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lb2/x$g$r$a$b$b;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lb2/x$g$r$a$b$b;->e:Lkotlin/jvm/internal/G;

    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, LO2/k$e;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LO2/k$e;->d()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb2/x$g$r$a$b$b;->e:Lkotlin/jvm/internal/G;

    iget-object v2, p0, Lb2/x$g$r$a$b$b;->i:LN2/b;

    .line 3
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 5
    move-object v6, v4

    check-cast v6, LO2/a;

    .line 6
    sget v10, Le/l;->Ol:I

    .line 7
    new-instance v4, Lb2/o;

    .line 8
    new-instance v7, Lb2/x$g$r$a$b$b$a;

    invoke-direct {v7, v1, v6}, Lb2/x$g$r$a$b$b$a;-><init>(Lkotlin/jvm/internal/G;LO2/a;)V

    .line 9
    new-instance v8, Lb2/x$g$r$a$b$b$b;

    invoke-direct {v8, v1}, Lb2/x$g$r$a$b$b$b;-><init>(Lkotlin/jvm/internal/G;)V

    .line 10
    new-instance v9, Lb2/x$g$r$a$b$b$c;

    invoke-direct {v9, v1}, Lb2/x$g$r$a$b$b$c;-><init>(Lkotlin/jvm/internal/G;)V

    .line 11
    new-instance v11, Lb2/x$g$r$a$b$b$d;

    invoke-direct {v11, v2, v6}, Lb2/x$g$r$a$b$b$d;-><init>(LN2/b;LO2/a;)V

    move-object v5, v4

    .line 12
    invoke-direct/range {v5 .. v11}, Lb2/o;-><init>(LO2/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/functions/Function1;)V

    .line 13
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    move-result-object v3

    .line 15
    :cond_1
    invoke-interface {p1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
