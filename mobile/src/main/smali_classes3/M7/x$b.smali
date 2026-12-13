.class public final LM7/x$b;
.super Lkotlin/jvm/internal/r;
.source "ModuleDescriptorImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/x;-><init>(Li8/f;Lz8/n;LG7/h;Lj8/a;Ljava/util/Map;Li8/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Li8/c;",
        "LJ7/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/x;


# direct methods
.method public constructor <init>(LM7/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/x$b;->e:LM7/x;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Li8/c;)LJ7/Q;
    .locals 3

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM7/x$b;->e:LM7/x;

    .line 7
    .line 8
    invoke-static {v0}, LM7/x;->I0(LM7/x;)LM7/A;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LM7/x$b;->e:LM7/x;

    .line 13
    .line 14
    invoke-static {v1}, LM7/x;->J0(LM7/x;)Lz8/n;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v0, v1, p1, v2}, LM7/A;->a(LM7/x;Li8/c;Lz8/n;)LJ7/Q;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li8/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LM7/x$b;->a(Li8/c;)LJ7/Q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
