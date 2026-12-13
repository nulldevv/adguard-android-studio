.class public final synthetic Lcom/adguard/corelibs/proxy/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/proxy/ProxyServer;

.field public final synthetic i:J

.field public final synthetic j:I

.field public final synthetic k:[B

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/corelibs/proxy/ProxyServer;JI[BII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/a;->e:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/adguard/corelibs/proxy/a;->i:J

    .line 7
    .line 8
    iput p4, p0, Lcom/adguard/corelibs/proxy/a;->j:I

    .line 9
    .line 10
    iput-object p5, p0, Lcom/adguard/corelibs/proxy/a;->k:[B

    .line 11
    .line 12
    iput p6, p0, Lcom/adguard/corelibs/proxy/a;->l:I

    .line 13
    .line 14
    iput p7, p0, Lcom/adguard/corelibs/proxy/a;->m:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/a;->e:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/a;->i:J

    .line 4
    .line 5
    iget v3, p0, Lcom/adguard/corelibs/proxy/a;->j:I

    .line 6
    .line 7
    iget-object v4, p0, Lcom/adguard/corelibs/proxy/a;->k:[B

    .line 8
    .line 9
    iget v5, p0, Lcom/adguard/corelibs/proxy/a;->l:I

    .line 10
    .line 11
    iget v6, p0, Lcom/adguard/corelibs/proxy/a;->m:I

    .line 12
    .line 13
    invoke-static/range {v0 .. v6}, Lcom/adguard/corelibs/proxy/ProxyServer;->f(Lcom/adguard/corelibs/proxy/ProxyServer;JI[BII)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
