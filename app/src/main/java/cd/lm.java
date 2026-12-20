package cd;

/* loaded from: classes6.dex */
public final class lm implements g9 {
    public final g9 a;

    public lm(String str) {
        try {
            this.a = (g9) Class.forName(str).newInstance();
        } catch (ClassNotFoundException unused) {
            throw new IllegalArgumentException("Stringfog implementation class not found: " + str);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Stringfog implementation class access failed: " + e.getMessage());
        } catch (InstantiationException e2) {
            throw new IllegalArgumentException("Stringfog implementation class new instance failed: " + e2.getMessage());
        }
    }

    @Override // cd.g9
    public boolean a(String str) {
        g9 g9Var = this.a;
        return g9Var != null && g9Var.a(str);
    }

    @Override // cd.g9
    public byte[] b(String str, byte[] bArr) {
        g9 g9Var = this.a;
        return g9Var == null ? str.getBytes() : g9Var.b(str, bArr);
    }

    @Override // cd.g9
    public String c(byte[] bArr, byte[] bArr2) {
        g9 g9Var = this.a;
        return g9Var == null ? new String(bArr) : g9Var.c(bArr, bArr2);
    }
}
