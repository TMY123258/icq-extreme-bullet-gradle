package cd;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes6.dex */
public class uj {
    public static final String j = "Share2";
    public Activity a;
    public String b;
    public String c;
    public Uri d;
    public String e;
    public String f;
    public String g;
    public int h;
    public boolean i;

    public static class b {
        public Activity a;
        public String c;
        public String d;
        public String e;
        public Uri f;
        public String g;
        public String b = vj.h;
        public int h = -1;
        public boolean i = true;

        public b(Activity activity) {
            this.a = activity;
        }

        public uj j() {
            return new uj(this);
        }

        public b k(boolean z) {
            this.i = z;
            return this;
        }

        public b l(String str) {
            this.b = str;
            return this;
        }

        public b m(int i) {
            this.h = i;
            return this;
        }

        public b n(Uri uri) {
            this.f = uri;
            return this;
        }

        public b o(String str, String str2) {
            this.d = str;
            this.e = str2;
            return this;
        }

        public b p(String str) {
            this.g = str;
            return this;
        }

        public b q(@dd String str) {
            this.c = str;
            return this;
        }
    }

    public final boolean a() {
        if (this.a == null || TextUtils.isEmpty(this.b)) {
            return false;
        }
        return vj.d.equals(this.b) ? !TextUtils.isEmpty(this.e) : this.d != null;
    }

    public final Intent b() {
        Intent intent;
        intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        if (!TextUtils.isEmpty(this.f) && !TextUtils.isEmpty(this.g)) {
            intent.setComponent(new ComponentName(this.f, this.g));
        }
        String str = this.b;
        str.hashCode();
        switch (str) {
            case "audio/*":
            case "*/*":
            case "video/*":
            case "image/*":
                intent.setAction("android.intent.action.SEND");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setType(this.b);
                intent.putExtra("android.intent.extra.STREAM", this.d);
                intent.addFlags(268435456);
                intent.addFlags(1);
                StringBuilder sb = new StringBuilder();
                sb.append("Share uri: ");
                sb.append(this.d.toString());
                return intent;
            case "text/plain":
                intent.putExtra("android.intent.extra.TEXT", this.e);
                intent.setType(vj.d);
                return intent;
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.b);
                sb2.append(" is not support share type.");
                return null;
        }
    }

    public void c() {
        Intent b2;
        if (!a() || (b2 = b()) == null) {
            return;
        }
        if (this.c == null) {
            this.c = "";
        }
        if (this.i) {
            b2 = Intent.createChooser(b2, this.c);
        }
        if (b2.resolveActivity(this.a.getPackageManager()) != null) {
            try {
                int i = this.h;
                if (i != -1) {
                    this.a.startActivityForResult(b2, i);
                } else {
                    this.a.startActivity(b2);
                }
            } catch (Exception e) {
                Log.getStackTraceString(e);
            }
        }
    }

    public uj(@dd b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.f;
        this.e = bVar.g;
        this.f = bVar.d;
        this.g = bVar.e;
        this.h = bVar.h;
        this.i = bVar.i;
    }
}
