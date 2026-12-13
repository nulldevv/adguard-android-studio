.class public final LW7/j$g;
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
        "LW7/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/j;


# direct methods
.method public constructor <init>(LW7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/j$g;->e:LW7/j;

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
.method public final a()LW7/b;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/j$g;->e:LW7/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LW7/j;->p()LW7/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/j$g;->a()LW7/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
