.class public final LM7/r$a;
.super Lkotlin/jvm/internal/r;
.source "LazyPackageViewDescriptorImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/r;-><init>(LM7/x;Li8/c;Lz8/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/r;


# direct methods
.method public constructor <init>(LM7/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/r$a;->e:LM7/r;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, LM7/r$a;->e:LM7/r;

    invoke-virtual {v0}, LM7/r;->H0()LM7/x;

    move-result-object v0

    invoke-virtual {v0}, LM7/x;->N0()LJ7/M;

    move-result-object v0

    iget-object v1, p0, LM7/r$a;->e:LM7/r;

    invoke-virtual {v1}, LM7/r;->d()Li8/c;

    move-result-object v1

    invoke-static {v0, v1}, LJ7/O;->b(LJ7/M;Li8/c;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/r$a;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
