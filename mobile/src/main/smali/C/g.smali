.class public final synthetic LC/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/corelibs/proxy/DownloadHelper;


# instance fields
.field public final synthetic a:LC/h;


# direct methods
.method public synthetic constructor <init>(LC/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC/g;->a:LC/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final download(Ljava/lang/String;Ljava/io/OutputStream;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC/g;->a:LC/h;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LC/h;->e2(LC/h;Ljava/lang/String;Ljava/io/OutputStream;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
