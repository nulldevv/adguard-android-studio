.class public abstract Lkotlin/jvm/internal/y;
.super Lkotlin/jvm/internal/C;
.source "PropertyReference0.java"

# interfaces
.implements LA7/l;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/C;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p5}, Lkotlin/jvm/internal/C;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public computeReflected()LA7/c;
    .locals 1

    .line 1
    invoke-static {p0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/y;)LA7/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getGetter()LA7/k$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/y;->getGetter()LA7/l$a;

    move-result-object v0

    return-object v0
.end method

.method public getGetter()LA7/l$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/C;->getReflected()LA7/k;

    move-result-object v0

    check-cast v0, LA7/l;

    invoke-interface {v0}, LA7/l;->getGetter()LA7/l$a;

    move-result-object v0

    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-interface {p0}, LA7/l;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
