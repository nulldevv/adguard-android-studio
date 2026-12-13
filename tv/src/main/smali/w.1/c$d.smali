.class public final Lw/c$d;
.super Ljava/lang/Object;
.source "DnsFilteringManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0006\u00a8\u0006\t"
    }
    d2 = {
        "Lw/c$d;",
        "",
        "<init>",
        "(Lw/c;)V",
        "Lm6/E;",
        "c",
        "()V",
        "a",
        "b",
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
.field public final synthetic a:Lw/c;


# direct methods
.method public constructor <init>(Lw/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw/c$d;->a:Lw/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lw/c$d;->a:Lw/c;

    .line 2
    .line 3
    invoke-static {v0}, Lw/c;->S1(Lw/c;)Lk/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lw/c$d$a;

    .line 8
    .line 9
    iget-object v2, p0, Lw/c$d;->a:Lw/c;

    .line 10
    .line 11
    invoke-direct {v1, v2}, Lw/c$d$a;-><init>(Lw/c;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "dns_filtering"

    .line 15
    .line 16
    invoke-interface {v0, v2, v1}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    iget-object v0, p0, Lw/c$d;->a:Lw/c;

    .line 2
    .line 3
    invoke-static {v0}, Lw/c;->U1(Lw/c;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, Le/j;->N:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "getString(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lw/c$d;->a:Lw/c;

    .line 19
    .line 20
    invoke-static {v1}, Lw/c;->S1(Lw/c;)Lk/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lw/c$d$b;

    .line 25
    .line 26
    iget-object v3, p0, Lw/c$d;->a:Lw/c;

    .line 27
    .line 28
    invoke-direct {v2, v3, v0}, Lw/c$d$b;-><init>(Lw/c;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "dns_server"

    .line 32
    .line 33
    invoke-interface {v1, v0, v2}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final c()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lw/c$d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lw/c$d;->b()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
