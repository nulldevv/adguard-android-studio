.class public final Lt7/d$d;
.super Lkotlin/jvm/internal/r;
.source "DescriptorRendererImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt7/d;-><init>(Lt7/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lt7/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lt7/d;


# direct methods
.method public constructor <init>(Lt7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt7/d$d;->e:Lt7/d;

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
.method public final a()Lt7/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lt7/d$d;->e:Lt7/d;

    .line 2
    .line 3
    sget-object v1, Lt7/d$d$a;->e:Lt7/d$d$a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lt7/c;->y(Lkotlin/jvm/functions/Function1;)Lt7/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lt7/d;

    .line 15
    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lt7/d$d;->a()Lt7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
