.class public final Lb2/v$c$a;
.super Ljava/lang/Object;
.source "TvDnsProtectionViewModel.kt"

# interfaces
.implements Lb2/v$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/v$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lb2/v$c$a;",
        "Lb2/v$c;",
        "LL2/b;",
        "server",
        "<init>",
        "(LL2/b;)V",
        "a",
        "LL2/b;",
        "()LL2/b;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LL2/b;


# direct methods
.method public constructor <init>(LL2/b;)V
    .locals 1

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb2/v$c$a;->a:LL2/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LL2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lb2/v$c$a;->a:LL2/b;

    .line 2
    .line 3
    return-object v0
.end method
