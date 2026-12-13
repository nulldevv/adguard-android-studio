.class public final synthetic LT0/g$a;
.super Lkotlin/jvm/internal/n;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;-><init>(LF5/f;Landroid/content/Context;LD1/a;Lo0/a;Lcom/adguard/android/management/filtering/a;LJ/i;Ly/c;Lv/a;LI0/d;Lh/d;LG0/c;LG/n;Lc1/n;LH/x;LC/d;La1/a;LY0/c;Ll1/a;LK0/a;Lm/b;Ln0/b;Li1/h;Lp/a;Lr/a;Lm3/e;LT0/c;Ly1/l;Lq4/a;LX3/c;Lm3/N;Ly1/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/service/vpn/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    .line 1
    const-string v5, "onVpnStatusChanged(Lcom/adguard/android/service/vpn/StateInfo;)V"

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const-class v3, LT0/g;

    .line 6
    .line 7
    const-string v4, "onVpnStatusChanged"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/n;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/android/service/vpn/b;)V
    .locals 1

    .line 1
    const-string v0, "p0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lkotlin/jvm/internal/d;->receiver:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LT0/g;

    .line 9
    .line 10
    invoke-static {v0, p1}, LT0/g;->M(LT0/g;Lcom/adguard/android/service/vpn/b;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/service/vpn/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT0/g$a;->b(Lcom/adguard/android/service/vpn/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
