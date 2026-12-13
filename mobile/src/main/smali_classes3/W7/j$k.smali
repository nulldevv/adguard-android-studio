.class public final LW7/j$k;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaScope.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/j;-><init>(LV7/g;LW7/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Set<",
        "+",
        "Li8/f;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/j;


# direct methods
.method public constructor <init>(LW7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/j$k;->e:LW7/j;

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
.method public final a()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/j$k;->e:LW7/j;

    .line 2
    .line 3
    sget-object v1, Lt8/d;->w:Lt8/d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, LW7/j;->t(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/j$k;->a()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
