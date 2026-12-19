package com.cloudinject;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.Base64;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import cd.or;
import cd.pr;
import java.lang.reflect.Field;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public class CustomDialog extends AsyncTask<String, Exception, pr> implements DialogInterface.OnClickListener {
    public static CustomDialog a = new CustomDialog();
    public static SharedPreferences b;
    public static boolean c;
    public static Activity d;

    public static String d(String str) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec("qyma".toCharArray(), "$9s1{;1H".getBytes("UTF-8"), 5, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec("F-=5!2]/9G(<(=uY".getBytes("UTF-8")));
            bArr = cipher.doFinal(Base64.decode(str, 0));
        } catch (Exception unused) {
            bArr = null;
        }
        return bArr != null ? new String(bArr) : str;
    }

    public static String f(String str) {
        return str;
    }

    public static final void g(Activity activity, String str) {
        d = activity;
        b = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes("UTF-8"), 0), "UTF-8");
            if (str2.contains("ttp")) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        try {
            if (str.startsWith("Eh")) {
                c = true;
            } else {
                c = false;
            }
            a.execute(str.replace("Ehttp", "http"));
        } catch (Exception unused2) {
        }
    }

    public static final void h(Activity activity, String str) {
        d = activity;
        b = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes("UTF-8"), 0), "UTF-8");
            if (str2.contains("ttp")) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        try {
            if (str.startsWith("Eh")) {
                c = true;
            } else {
                c = false;
            }
            new CustomDialog().execute(str.replace("Ehttp", "http"));
        } catch (Exception unused2) {
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final pr doInBackground(String[] strArr) {
        String str = strArr[0];
        if (str == null || str.trim().isEmpty() || !str.contains("ttp")) {
            publishProgress(new Exception(d("QWJrEn1bge8ZMsWxf66kbs8LhqOASMd/reU+j+OFEKA=") + str));
            return null;
        }
        try {
            String f = f(str);
            if (f == null || f.trim().isEmpty()) {
                publishProgress(new Exception(d("yoV9BydWjHbXaVgn5XC9yNn20iDOtUExz7IiOH/nddytCanTZRKWLHsaELlaaC0X")));
                return null;
            }
            try {
                if (!f.contains(d("fQjidHAOPJqFHfngYLI3v1wPHRz8NgNqEUnEVN1Tho0=")) || !f.contains(d("bAL5WjbI1JyMNkbXljC1ijfLK/FERzZ8zXkzDIwMdR4="))) {
                    throw new Exception(d("WYOdLZ4Bd86/i8DZ3K9TW7zYIw3v2j+01nfCPWcPEmb/UazFNCTQqu3/v/emt38v"));
                }
                pr prVar = new pr();
                int lastIndexOf = f.lastIndexOf(d("fQjidHAOPJqFHfngYLI3v1wPHRz8NgNqEUnEVN1Tho0="));
                int lastIndexOf2 = f.lastIndexOf(d("bAL5WjbI1JyMNkbXljC1ijfLK/FERzZ8zXkzDIwMdR4="), lastIndexOf);
                if (lastIndexOf2 == -1) {
                    throw new Exception("糟糕 配置不完整");
                }
                pr.t = f.substring(lastIndexOf2, lastIndexOf).replace("\\\"", "\"").replace("&lt;", "<").replace("&gt;", ">").replace("<br  />", "<br>").replace("\\u003C", "<").replace("<p><br></p>", "<p></p>").replace("</div><div>", "<br>").replace("</p><p>", "<br>");
                prVar.j = e(d("VK2kF9OtXAgIb25z5BnYhQ=="));
                prVar.m = e(d("ouxl+IhS4IE7mUArEpJRLg=="));
                pr.w = e(d("2BJqH++xYpnn4doM1V5mbQ=="));
                String str2 = d.getPackageManager().getPackageInfo(d.getPackageName(), 0).versionName;
                SharedPreferences sharedPreferences = b;
                if (str2 == null || str2.isEmpty()) {
                    str2 = "";
                }
                pr.x = sharedPreferences.getString("dialogVer", str2);
                prVar.p = e(d("X/3ekiU6vxvA5Ru5yG4rhg=="));
                prVar.h = e(d("tkGM0jJ16AW5wwauWhI3S3wNjsy1OJLZGhmifJ/iGKM="));
                prVar.o = e(d("Dz++jdGW+FWlFi90eS4PfQ=="));
                prVar.r = e(d("+W2iea6BxkygPR5IclJ+rPRTlk6Wzb9FTCo/PWd/mRY="));
                prVar.e = e(d("5h734NuUBysnQfajDejRaw=="));
                prVar.d = e(d("Ap2kLC3wET/CUqmiRikA9g=="));
                prVar.g = e(d("ECtq4EekCzco7k289USJ0A=="));
                prVar.f = e(d("VR/2eD5Z/QXNr9m80uZDzg=="));
                prVar.b = e(d("UjcsfBHKo+Zt2EHb3APrbQ=="));
                prVar.i = e(d("0XHthsQb2Gz30O5jWu8xeDyMFvfdS2x2KS/mqA0K5Qg="));
                prVar.a = e(d("2x8oLGaQ9uzZyyed8ZBi2zJuXPHGmW6P0L5b/ooyjgk="));
                pr.y = e(d("rOra5OKPNR7ihKz2CKhRx+CbQfT8AWTqD64HZfjthFc="));
                prVar.c = e(d("f6RVqkzETVpW/7xv+inmNQ=="));
                prVar.n = e(d("Ek3/t9Su7Si4y23W05kxgHqxutY1AH4qhkxzPOAiG3E="));
                prVar.l = e(d("X0imWVJ1C6Cqr9BdkHmNXZaYCZnI49QlgX2s+pA013k="));
                pr.v = e(d("JGDp9BDOJj0zJe4h+lpf2J40qNt8CVGXPE+Kra0XX/M="));
                prVar.q = e(d("xqinNCBsymrb4aZJPsx7pg=="));
                prVar.k = e(d("XSgmDH6Id9jzp4VhdWSTy0QNAkKYDBKff94bJncMJUI="));
                prVar.s = e(d("TrQkJ+PxmCvCTo102I6A2l+8XZmcYEuZBBhZzvmLMR8="));
                pr.u = e(d("Bjv5dW1Ry+/jW91jDuQjZNljCb/zuovZnah7M8P2/+U="));
                return prVar;
            } catch (Exception e) {
                publishProgress(e);
                return null;
            }
        } catch (Exception e2) {
            publishProgress(e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x014b, code lost:
    
        if ((r9 instanceof android.content.ActivityNotFoundException) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r9 = android.widget.Toast.makeText(com.cloudinject.CustomDialog.d, r9.toString(), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007e, code lost:
    
        r9.show();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x014f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        r9 = android.widget.Toast.makeText(com.cloudinject.CustomDialog.d, d("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e6, code lost:
    
        if ((r9 instanceof android.content.ActivityNotFoundException) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0067, code lost:
    
        if ((r9 instanceof android.content.ActivityNotFoundException) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        
    }

    public final String e(String str) {
        if (str == null) {
            return "";
        }
        try {
            if (str.trim().isEmpty()) {
                return "";
            }
            String str2 = "〈" + str + "〉";
            String str3 = "〈/" + str + "〉";
            String str4 = pr.t;
            return str4.substring(str2.length() + str4.indexOf(str2), pr.t.indexOf(str3));
        } catch (Exception e) {
            publishProgress(e);
            return "";
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Toast makeText;
        String str;
        String trim = pr.y.trim();
        String trim2 = pr.v.trim();
        String trim3 = pr.u.trim();
        try {
            try {
                if (i == -3) {
                    trim = trim3;
                    if (trim.startsWith(d("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                        Field declaredField = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField.setAccessible(true);
                        declaredField.set(dialogInterface, Boolean.TRUE);
                        return;
                    }
                    if (trim.startsWith(d("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                        d.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    }
                    if (trim.startsWith(d("NgJerjRix2BLCFv3oVoFbg=="))) {
                        if (trim.contains(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(d, trim.substring(trim.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        b.edit().putString("dialogVer", pr.w).apply();
                        Field declaredField2 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField2.setAccessible(true);
                        declaredField2.set(dialogInterface, Boolean.TRUE);
                        return;
                    }
                    if (trim.startsWith(d("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                        if (trim.contains(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(d, trim.substring(trim.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            str = trim.substring(0, trim.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")));
                        } else {
                            str = trim;
                        }
                        d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!str.contains("href=") ? str.substring(2) : str.substring(str.lastIndexOf("\">") + 2, str.lastIndexOf("</a>")))));
                        return;
                    }
                    if (trim.startsWith(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                        Toast.makeText(d, trim.substring(2), 1).show();
                        return;
                    } else if (!trim.startsWith("QQ") && !trim.startsWith("qq")) {
                        return;
                    }
                } else {
                    if (i == -2) {
                        if (trim2.startsWith(d("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                            Field declaredField3 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                            declaredField3.setAccessible(true);
                            declaredField3.set(dialogInterface, Boolean.TRUE);
                            return;
                        }
                        if (trim2.startsWith(d("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                            d.finish();
                            Process.killProcess(Process.myPid());
                            System.exit(0);
                            return;
                        }
                        if (trim2.startsWith(d("NgJerjRix2BLCFv3oVoFbg=="))) {
                            if (trim2.contains(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                                Toast.makeText(d, trim2.substring(trim2.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            }
                            b.edit().putString("dialogVer", pr.w).apply();
                            Field declaredField4 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                            declaredField4.setAccessible(true);
                            declaredField4.set(dialogInterface, Boolean.TRUE);
                            return;
                        }
                        if (trim2.startsWith(d("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                            if (trim2.contains(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                                Toast.makeText(d, trim2.substring(trim2.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                                trim2 = trim2.substring(0, trim2.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")));
                            }
                            d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!trim2.contains("href=") ? trim2.substring(2) : trim2.substring(trim2.lastIndexOf("\">") + 2, trim2.lastIndexOf("</a>")))));
                            return;
                        }
                        if (trim2.startsWith(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(d, trim2.substring(2), 1).show();
                            return;
                        } else {
                            if (trim2.startsWith("QQ") || trim2.startsWith("qq")) {
                                c(trim2);
                                return;
                            }
                            return;
                        }
                    }
                    if (i != -1) {
                        return;
                    }
                    if (trim.startsWith(d("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                        Field declaredField5 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField5.setAccessible(true);
                        declaredField5.set(dialogInterface, Boolean.TRUE);
                        return;
                    }
                    if (trim.startsWith(d("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                        d.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    }
                    if (trim.startsWith(d("NgJerjRix2BLCFv3oVoFbg=="))) {
                        if (trim.contains(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(d, trim.substring(trim.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        b.edit().putString("dialogVer", pr.w).apply();
                        Field declaredField6 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField6.setAccessible(true);
                        declaredField6.set(dialogInterface, Boolean.TRUE);
                        return;
                    }
                    if (trim.startsWith(d("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                        if (trim.contains(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(d, trim.substring(trim.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            trim = trim.substring(0, trim.indexOf(d("aBK2OxI211VfDrrmSw3Pfg==")));
                        }
                        d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!trim.contains("href=") ? trim.substring(2) : trim.substring(trim.lastIndexOf("\">") + 2, trim.lastIndexOf("</a>")))));
                        return;
                    }
                    if (trim.startsWith(d("aBK2OxI211VfDrrmSw3Pfg=="))) {
                        Toast.makeText(d, trim.substring(2), 1).show();
                        return;
                    } else if (!trim.startsWith("QQ") && !trim.startsWith("qq")) {
                        return;
                    }
                }
                c(trim);
            } catch (Exception e) {
                makeText = Toast.makeText(d, e.toString(), 1);
                makeText.show();
            }
        } catch (Exception e2) {
            makeText = Toast.makeText(d, e2.toString(), 1);
            makeText.show();
        }
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ void onPostExecute(pr prVar) {
        pr prVar2 = prVar;
        super.onPostExecute(prVar2);
        if (prVar2 == null || prVar2.j.equals("关")) {
            return;
        }
        if (prVar2.m.startsWith("开") && pr.w.equals(pr.x)) {
            return;
        }
        String str = prVar2.o;
        Activity activity = d;
        AlertDialog.Builder builder = str.equals(d("pXT6My4gTj82NxGYm3VW2w==")) ? new AlertDialog.Builder(activity, 5) : str.equals(d("qqYqjpPJDuzNkTREGtjyLw==")) ? new AlertDialog.Builder(activity, 4) : str.equalsIgnoreCase(d("uH67aS+UuGLYpIqLEsFD/g==")) ? new AlertDialog.Builder(activity, 3) : str.equalsIgnoreCase(d("ExuTjIN13KU3QHCSgVZ5Pw==")) ? new AlertDialog.Builder(activity, 2) : str.equals(d("cgNoU3WYHfLgHQk8tA2CzQ==")) ? new AlertDialog.Builder(activity, 1) : new AlertDialog.Builder(activity);
        builder.setTitle(Html.fromHtml(prVar2.e)).setMessage(Html.fromHtml(prVar2.g));
        if (!prVar2.b.equals("关")) {
            builder.setPositiveButton(prVar2.i, this);
        }
        if (!prVar2.c.equals("关")) {
            builder.setNegativeButton(prVar2.n, this);
        }
        if (!prVar2.q.equals("关")) {
            builder.setNeutralButton(prVar2.k, this);
        }
        AlertDialog create = builder.create();
        if (prVar2.h.equals("关")) {
            create.setCanceledOnTouchOutside(false);
        }
        if (prVar2.r.equals("开")) {
            create.getWindow().setDimAmount(0.0f);
        }
        create.show();
        if (prVar2.p.equals("开")) {
            try {
                Field declaredField = create.getClass().getSuperclass().getDeclaredField("mShowing");
                declaredField.setAccessible(true);
                declaredField.set(create, Boolean.FALSE);
            } catch (Exception e) {
                publishProgress(e);
            }
        }
        try {
            Field declaredField2 = AlertDialog.class.getDeclaredField("mAlert");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(create);
            Field declaredField3 = obj.getClass().getDeclaredField("mTitleView");
            declaredField3.setAccessible(true);
            TextView textView = (TextView) declaredField3.get(obj);
            if (textView != null) {
                textView.setTextColor(Color.parseColor(prVar2.d));
            }
            Field declaredField4 = obj.getClass().getDeclaredField("mMessageView");
            declaredField4.setAccessible(true);
            TextView textView2 = (TextView) declaredField4.get(obj);
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(prVar2.f));
            }
        } catch (Exception e2) {
            publishProgress(e2);
        }
        try {
            create.getButton(-1).setTextColor(Color.parseColor(prVar2.a));
        } catch (Exception e3) {
            publishProgress(e3);
        }
        try {
            create.getButton(-2).setTextColor(Color.parseColor(prVar2.l));
        } catch (Exception e4) {
            publishProgress(e4);
        }
        try {
            create.getButton(-3).setTextColor(Color.parseColor(prVar2.s));
        } catch (Exception e5) {
            publishProgress(e5);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ void onProgressUpdate(Exception[] excArr) {
        Exception[] excArr2 = excArr;
        super.onProgressUpdate(excArr2);
        Exception exc = excArr2[0];
        String stackTraceString = Log.getStackTraceString(exc);
        if (!c || exc == null || stackTraceString.isEmpty()) {
            return;
        }
        new AlertDialog.Builder(d).setTitle(d("DMDohhFHQ94eW0MXxQBNmQ==")).setMessage(stackTraceString).setPositiveButton("复制", new or(this, stackTraceString)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create().show();
    }
}
