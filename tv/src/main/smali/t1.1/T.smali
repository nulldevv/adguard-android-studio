.class public final Lt1/T;
.super Ljava/lang/Object;
.source "SamsungPaySettingsStorageImpl.kt"

# interfaces
.implements Lt1/S;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Lt1/T;",
        "Lt1/S;",
        "Lr3/b;",
        "prefsAdapter",
        "<init>",
        "(Lr3/b;)V",
        "a",
        "Lr3/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Boolean;",
        "w",
        "()Ljava/lang/Boolean;",
        "setEnableSamsungPayDetection",
        "(Ljava/lang/Boolean;)V",
        "enableSamsungPayDetection",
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
.field public final a:Lr3/b;

.field public b:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lr3/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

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
    iput-object p1, p0, Lt1/T;->a:Lr3/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public w()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/T;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->EnableSamsungPayDetection:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/T;->b:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
