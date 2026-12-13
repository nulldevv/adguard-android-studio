.class public final LW7/e$b;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaAnnotationDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/e;-><init>(LV7/g;LZ7/a;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Li8/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/e;


# direct methods
.method public constructor <init>(LW7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/e$b;->e:LW7/e;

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
.method public final a()Li8/c;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/e$b;->e:LW7/e;

    .line 2
    .line 3
    invoke-static {v0}, LW7/e;->e(LW7/e;)LZ7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LZ7/a;->j()Li8/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Li8/b;->b()Li8/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/e$b;->a()Li8/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
