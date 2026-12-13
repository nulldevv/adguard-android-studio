.class public final LN0/g$X;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/g;->H0(Lcom/adguard/android/service/vpn/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/g$X$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lr2/i;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lr2/i;",
        "it",
        "Lm6/E;",
        "a",
        "(Lr2/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/service/vpn/b;

.field public final synthetic i:LN0/g;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/vpn/b;LN0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/g$X;->e:Lcom/adguard/android/service/vpn/b;

    .line 2
    .line 3
    iput-object p2, p0, LN0/g$X;->i:LN0/g;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lr2/i;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LN0/g$X;->e:Lcom/adguard/android/service/vpn/b;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/adguard/android/service/vpn/b;->a()Lcom/adguard/android/service/vpn/b$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object v0, LN0/g$X$a;->a:[I

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    invoke-static {}, LN0/g;->v()LF2/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "Receive `Vpn revoked by system`, start pausing protection"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, LF2/a;->info(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LN0/g$X;->i:LN0/g;

    .line 33
    .line 34
    sget-object v0, LN0/i$b;->VpnServiceRevoked:LN0/i$b;

    .line 35
    .line 36
    invoke-static {p1, v0}, LN0/g;->N(LN0/g;LN0/i$b;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lr2/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/g$X;->a(Lr2/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
