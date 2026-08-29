package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.profileinstaller.FileSectionType$EnumUnboxingLocalUtility;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class LongSparseArray implements Cloneable {
    public /* synthetic */ boolean garbage;
    public /* synthetic */ long[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ Object[] values;

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        LongSparseArray longSparseArray = (LongSparseArray) objClone;
        longSparseArray.keys = (long[]) this.keys.clone();
        longSparseArray.values = (Object[]) this.values.clone();
        return longSparseArray;
    }

    public final void put(long j, Object obj) {
        Object obj2 = ArraySetKt.DELETED;
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, j);
        if (iBinarySearch >= 0) {
            this.values[iBinarySearch] = obj;
            return;
        }
        int i = ~iBinarySearch;
        int i2 = this.size;
        if (i < i2) {
            Object[] objArr = this.values;
            if (objArr[i] == obj2) {
                this.keys[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.values;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.garbage = false;
                this.size = i3;
                i = ~ContainerHelpersKt.binarySearch(this.keys, i3, j);
            }
        }
        int i5 = this.size;
        if (i5 >= this.keys.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.keys = Arrays.copyOf(this.keys, i9);
            this.values = Arrays.copyOf(this.values, i9);
        }
        int i10 = this.size - i;
        if (i10 != 0) {
            long[] jArr2 = this.keys;
            int i11 = i + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.values;
            ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, i11, i, this.size);
        }
        this.keys[i] = j;
        this.values[i] = obj;
        this.size++;
    }

    public final String toString() {
        int i;
        int i2;
        if (this.garbage) {
            int i3 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != ArraySetKt.DELETED) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.garbage = false;
            this.size = i4;
        }
        if (this.size <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            if (i7 < 0 || i7 >= (i = this.size)) {
                throw new IllegalArgumentException(FileSectionType$EnumUnboxingLocalUtility.m("Expected index to be within 0..size()-1, but was ", i7).toString());
            }
            if (this.garbage) {
                long[] jArr2 = this.keys;
                Object[] objArr2 = this.values;
                int i8 = 0;
                for (int i9 = 0; i9 < i; i9++) {
                    Object obj2 = objArr2[i9];
                    if (obj2 != ArraySetKt.DELETED) {
                        if (i9 != i8) {
                            jArr2[i8] = jArr2[i9];
                            objArr2[i8] = obj2;
                            objArr2[i9] = null;
                        }
                        i8++;
                    }
                }
                this.garbage = false;
                this.size = i8;
            }
            sb.append(this.keys[i7]);
            sb.append('=');
            if (i7 < 0 || i7 >= (i2 = this.size)) {
                throw new IllegalArgumentException(FileSectionType$EnumUnboxingLocalUtility.m("Expected index to be within 0..size()-1, but was ", i7).toString());
            }
            if (this.garbage) {
                long[] jArr3 = this.keys;
                Object[] objArr3 = this.values;
                int i10 = 0;
                for (int i11 = 0; i11 < i2; i11++) {
                    Object obj3 = objArr3[i11];
                    if (obj3 != ArraySetKt.DELETED) {
                        if (i11 != i10) {
                            jArr3[i10] = jArr3[i11];
                            objArr3[i10] = obj3;
                            objArr3[i11] = null;
                        }
                        i10++;
                    }
                }
                this.garbage = false;
                this.size = i10;
            }
            Object obj4 = this.values[i7];
            if (obj4 != sb) {
                sb.append(obj4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
