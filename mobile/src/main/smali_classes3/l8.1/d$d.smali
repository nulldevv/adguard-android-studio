.class public final Ll8/d$d;
.super Lkotlin/jvm/internal/r;
.source "DescriptorRendererImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll8/d;-><init>(Ll8/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ll8/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ll8/d;


# direct methods
.method public constructor <init>(Ll8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll8/d$d;->e:Ll8/d;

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
.method public final a()Ll8/d;
    .locals 2

    .line 1
    iget-object v0, p0, Ll8/d$d;->e:Ll8/d;

    .line 2
    .line 3
    sget-object v1, Ll8/d$d$a;->e:Ll8/d$d$a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ll8/c;->y(Lkotlin/jvm/functions/Function1;)Ll8/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Ll8/d;

    .line 15
    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll8/d$d;->a()Ll8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
