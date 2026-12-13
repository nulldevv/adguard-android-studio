.class public final synthetic Lv2/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroid/webkit/WebView;

.field public final synthetic i:Lv2/g;


# direct methods
.method public synthetic constructor <init>(Landroid/webkit/WebView;Lv2/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv2/f;->e:Landroid/webkit/WebView;

    .line 5
    .line 6
    iput-object p2, p0, Lv2/f;->i:Lv2/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv2/f;->e:Landroid/webkit/WebView;

    .line 2
    .line 3
    iget-object v1, p0, Lv2/f;->i:Lv2/g;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lv2/g;->K(Landroid/webkit/WebView;Lv2/g;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
