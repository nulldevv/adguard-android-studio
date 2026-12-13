.class public final Lcom/skydoves/balloon/Balloon$j;
.super Ljava/lang/Object;
.source "Balloon.kt"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/skydoves/balloon/Balloon;->h0(Lz6/m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "onDismiss",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x4,
        0x2
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/skydoves/balloon/Balloon;


# direct methods
.method public constructor <init>(Lcom/skydoves/balloon/Balloon;Lz6/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/skydoves/balloon/Balloon$j;->e:Lcom/skydoves/balloon/Balloon;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDismiss()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$j;->e:Lcom/skydoves/balloon/Balloon;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->w(Lcom/skydoves/balloon/Balloon;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$j;->e:Lcom/skydoves/balloon/Balloon;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/skydoves/balloon/Balloon;->D()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
