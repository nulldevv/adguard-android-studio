.class public abstract LU6/z;
.super LU6/k;
.source "PackageFragmentDescriptorImpl.kt"

# interfaces
.implements LR6/L;


# instance fields
.field public final l:Lq7/c;

.field public final m:Ljava/lang/String;


# direct methods
.method public constructor <init>(LR6/H;Lq7/c;)V
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LS6/g;->b:LS6/g$a;

    .line 12
    .line 13
    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p2}, Lq7/c;->h()Lq7/f;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, LR6/b0;->a:LR6/b0;

    .line 22
    .line 23
    invoke-direct {p0, p1, v0, v1, v2}, LU6/k;-><init>(LR6/m;LS6/g;Lq7/f;LR6/b0;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, LU6/z;->l:Lq7/c;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "package "

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p2, " of "

    .line 42
    .line 43
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, LU6/z;->m:Ljava/lang/String;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "visitor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0, p2}, LR6/o;->b(LR6/L;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public b()LR6/H;
    .locals 2

    .line 2
    invoke-super {p0}, LU6/k;->b()LR6/m;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LR6/H;

    return-object v0
.end method

.method public bridge synthetic b()LR6/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/z;->b()LR6/H;

    move-result-object v0

    return-object v0
.end method

.method public final d()Lq7/c;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/z;->l:Lq7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 2

    .line 1
    sget-object v0, LR6/b0;->a:LR6/b0;

    .line 2
    .line 3
    const-string v1, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/z;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
