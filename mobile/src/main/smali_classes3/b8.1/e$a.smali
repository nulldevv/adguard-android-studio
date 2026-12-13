.class public abstract Lb8/e$a;
.super Ljava/lang/Object;
.source "BinaryClassAnnotationAndConstantLoaderImpl.kt"

# interfaces
.implements Lb8/t$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb8/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lb8/e;


# direct methods
.method public constructor <init>(Lb8/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb8/e$a;->a:Lb8/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Li8/f;Li8/b;Li8/f;)V
    .locals 1

    .line 1
    const-string v0, "enumClassId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enumEntryName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lo8/j;

    .line 12
    .line 13
    invoke-direct {v0, p2, p3}, Lo8/j;-><init>(Li8/b;Li8/f;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lb8/e$a;->h(Li8/f;Lo8/g;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public c(Li8/f;Li8/b;)Lb8/t$a;
    .locals 4

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lb8/e$a;->a:Lb8/e;

    .line 12
    .line 13
    sget-object v2, LJ7/b0;->a:LJ7/b0;

    .line 14
    .line 15
    const-string v3, "NO_SOURCE"

    .line 16
    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p2, v2, v0}, Lb8/e;->w(Li8/b;LJ7/b0;Ljava/util/List;)Lb8/t$a;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lb8/e$a$a;

    .line 28
    .line 29
    invoke-direct {v1, p2, p0, p1, v0}, Lb8/e$a$a;-><init>(Lb8/t$a;Lb8/e$a;Li8/f;Ljava/util/ArrayList;)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public d(Li8/f;Lo8/f;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo8/q;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Lo8/q;-><init>(Lo8/f;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lb8/e$a;->h(Li8/f;Lo8/g;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public e(Li8/f;)Lb8/t$b;
    .locals 2

    .line 1
    new-instance v0, Lb8/e$a$b;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/e$a;->a:Lb8/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p0}, Lb8/e$a$b;-><init>(Lb8/e;Li8/f;Lb8/e$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public f(Li8/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/e$a;->a:Lb8/e;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lb8/e;->I(Lb8/e;Li8/f;Ljava/lang/Object;)Lo8/g;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, Lb8/e$a;->h(Li8/f;Lo8/g;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public abstract g(Li8/f;Ljava/util/ArrayList;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/f;",
            "Ljava/util/ArrayList<",
            "Lo8/g<",
            "*>;>;)V"
        }
    .end annotation
.end method

.method public abstract h(Li8/f;Lo8/g;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/f;",
            "Lo8/g<",
            "*>;)V"
        }
    .end annotation
.end method
