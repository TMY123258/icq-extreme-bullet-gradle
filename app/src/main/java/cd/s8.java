package cd;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cd.t8;

/* loaded from: classes6.dex */
public interface s8 extends IInterface {

    public static class a implements s8 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // cd.s8
        public void c(t8 t8Var, String str) throws RemoteException {
        }

        @Override // cd.s8
        public void f(t8 t8Var, String str) throws RemoteException {
        }

        @Override // cd.s8
        public void k(t8 t8Var, Account account, String str, Bundle bundle) throws RemoteException {
        }

        @Override // cd.s8
        public void l(t8 t8Var, Account account, Bundle bundle) throws RemoteException {
        }

        @Override // cd.s8
        public void n(t8 t8Var, Account account, String[] strArr) throws RemoteException {
        }

        @Override // cd.s8
        public void p(t8 t8Var, Account account, String str, Bundle bundle) throws RemoteException {
        }

        @Override // cd.s8
        public void q(t8 t8Var, Account account, Bundle bundle) throws RemoteException {
        }

        @Override // cd.s8
        public void s(t8 t8Var, Account account) throws RemoteException {
        }

        @Override // cd.s8
        public void u(t8 t8Var, String str, String str2, String[] strArr, Bundle bundle) throws RemoteException {
        }

        @Override // cd.s8
        public void z(t8 t8Var, Account account) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements s8 {
        public static final String a = "cd.s8";
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
        public static final int i = 8;
        public static final int j = 9;
        public static final int k = 10;

        public static class a implements s8 {
            public static s8 b;
            public IBinder a;

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            public String A() {
                return b.a;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // cd.s8
            public void c(t8 t8Var, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    obtain.writeString(str);
                    if (this.a.transact(4, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().c(t8Var, str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void f(t8 t8Var, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    obtain.writeString(str);
                    if (this.a.transact(6, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().f(t8Var, str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void k(t8 t8Var, Account account, String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(3, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().k(t8Var, account, str, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void l(t8 t8Var, Account account, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(2, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().l(t8Var, account, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void n(t8 t8Var, Account account, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStringArray(strArr);
                    if (this.a.transact(7, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().n(t8Var, account, strArr);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void p(t8 t8Var, Account account, String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(5, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().p(t8Var, account, str, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void q(t8 t8Var, Account account, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(10, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().q(t8Var, account, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void s(t8 t8Var, Account account) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(9, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().s(t8Var, account);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void u(t8 t8Var, String str, String str2, String[] strArr, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStringArray(strArr);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(1, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().u(t8Var, str, str2, strArr, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.s8
            public void z(t8 t8Var, Account account) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeStrongBinder(t8Var != null ? t8Var.asBinder() : null);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(8, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().z(t8Var, account);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static s8 A(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof s8)) ? new a(iBinder) : (s8) queryLocalInterface;
        }

        public static s8 B() {
            return a.b;
        }

        public static boolean C(s8 s8Var) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (s8Var == null) {
                return false;
            }
            a.b = s8Var;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1598968902) {
                parcel2.writeString(a);
                return true;
            }
            switch (i2) {
                case 1:
                    parcel.enforceInterface(a);
                    u(t8.b.A(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.createStringArray(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(a);
                    l(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(a);
                    k(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(a);
                    c(t8.b.A(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(a);
                    p(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(a);
                    f(t8.b.A(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(a);
                    n(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null, parcel.createStringArray());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(a);
                    z(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(a);
                    s(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(a);
                    q(t8.b.A(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    void c(t8 t8Var, String str) throws RemoteException;

    void f(t8 t8Var, String str) throws RemoteException;

    void k(t8 t8Var, Account account, String str, Bundle bundle) throws RemoteException;

    void l(t8 t8Var, Account account, Bundle bundle) throws RemoteException;

    void n(t8 t8Var, Account account, String[] strArr) throws RemoteException;

    void p(t8 t8Var, Account account, String str, Bundle bundle) throws RemoteException;

    void q(t8 t8Var, Account account, Bundle bundle) throws RemoteException;

    void s(t8 t8Var, Account account) throws RemoteException;

    void u(t8 t8Var, String str, String str2, String[] strArr, Bundle bundle) throws RemoteException;

    void z(t8 t8Var, Account account) throws RemoteException;
}
