.class public final LL2/f$f$b;
.super Ljava/lang/Object;
.source "DnsServersViewModel.kt"

# interfaces
.implements LL2/f$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL2/f$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LL2/f$f$b;",
        "LL2/f$f;",
        "LI3/a;",
        "provider",
        "<init>",
        "(LI3/a;)V",
        "a",
        "LI3/a;",
        "()LI3/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LI3/a;


# direct methods
.method public constructor <init>(LI3/a;)V
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LL2/f$f$b;->a:LI3/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LI3/a;
    .locals 1

    .line 1
    iget-object v0, p0, LL2/f$f$b;->a:LI3/a;

    .line 2
    .line 3
    return-object v0
.end method
