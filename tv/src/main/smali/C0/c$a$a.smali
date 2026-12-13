.class public final synthetic LC0/c$a$a;
.super Ljava/lang/Object;
.source "OutboundProxy.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC0/c$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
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


# static fields
.field public static final synthetic a:Lu6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu6/a<",
            "Lcom/adguard/corelibs/network/OutboundProxyMode;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/adguard/corelibs/network/OutboundProxyMode;->values()[Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LC0/c$a$a;->a:Lu6/a;

    .line 10
    .line 11
    return-void
.end method
