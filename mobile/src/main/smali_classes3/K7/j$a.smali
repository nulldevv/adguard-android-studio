.class public final LK7/j$a;
.super Lkotlin/jvm/internal/r;
.source "BuiltInAnnotationDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK7/j;-><init>(LG7/h;Li8/c;Ljava/util/Map;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LK7/j;


# direct methods
.method public constructor <init>(LK7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK7/j$a;->e:LK7/j;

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
.method public final a()LA8/O;
    .locals 2

    .line 1
    iget-object v0, p0, LK7/j$a;->e:LK7/j;

    .line 2
    .line 3
    invoke-static {v0}, LK7/j;->b(LK7/j;)LG7/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LK7/j$a;->e:LK7/j;

    .line 8
    .line 9
    invoke-virtual {v1}, LK7/j;->d()Li8/c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, LG7/h;->o(Li8/c;)LJ7/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, LJ7/e;->r()LA8/O;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK7/j$a;->a()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
