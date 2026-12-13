.class public final synthetic LI0/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/corelibs/proxy/ProxyUtils$ProxySocketProtector;


# instance fields
.field public final synthetic a:LI0/f;


# direct methods
.method public synthetic constructor <init>(LI0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI0/e;->a:LI0/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final protect(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI0/e;->a:LI0/f;

    .line 2
    .line 3
    invoke-static {v0, p1}, LI0/f;->z(LI0/f;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
