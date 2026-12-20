package cd;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* loaded from: classes6.dex */
public class ij {
    public gb a;
    public String b;
    public String c;

    public ij(gb gbVar) {
        this.a = gbVar;
    }

    public int a(String str) {
        this.b = "drawable";
        this.c = str;
        return b();
    }

    public final int b() {
        return this.a.k().getIdentifier(this.c, this.b, this.a.j());
    }

    public int c(String str) {
        this.b = TtmlNode.ATTR_ID;
        this.c = str;
        return b();
    }

    public int d(String str) {
        this.b = "layout";
        this.c = str;
        return b();
    }

    public int e(String str) {
        this.b = "mipmap";
        this.c = str;
        return b();
    }
}
