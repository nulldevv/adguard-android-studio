.class public final Ld7/d$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaAnnotations.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld7/d;-><init>(Ld7/g;Lh7/d;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh7/a;",
        "LS6/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ld7/d;


# direct methods
.method public constructor <init>(Ld7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld7/d$a;->e:Ld7/d;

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
.method public final a(Lh7/a;)LS6/c;
    .locals 3

    .line 1
    const-string v0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lb7/c;->a:Lb7/c;

    .line 7
    .line 8
    iget-object v1, p0, Ld7/d$a;->e:Ld7/d;

    .line 9
    .line 10
    invoke-static {v1}, Ld7/d;->b(Ld7/d;)Ld7/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Ld7/d$a;->e:Ld7/d;

    .line 15
    .line 16
    invoke-static {v2}, Ld7/d;->a(Ld7/d;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0, p1, v1, v2}, Lb7/c;->e(Lh7/a;Ld7/g;Z)LS6/c;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld7/d$a;->a(Lh7/a;)LS6/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
