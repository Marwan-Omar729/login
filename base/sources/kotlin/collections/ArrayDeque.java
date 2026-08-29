package kotlin.collections;

import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayDeque extends AbstractList implements List {
    public static final Object[] emptyElementData = new Object[0];
    public Object[] elementData = emptyElementData;
    public int head;
    public int size;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.size;
        if (i < 0 || i > i2) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("index: ", i, ", size: ", i2);
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        registerModification();
        ensureCapacity(this.size + 1);
        int iPositiveMod = positiveMod(this.head + i);
        int i3 = this.size;
        if (i < ((i3 + 1) >> 1)) {
            if (iPositiveMod == 0) {
                Object[] objArr = this.elementData;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iPositiveMod - 1;
            }
            int length2 = this.head;
            if (length2 == 0) {
                Object[] objArr2 = this.elementData;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.head;
            Object[] objArr3 = this.elementData;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, i5, i5 + 1, length + 1);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, i5 - 1, i5, objArr3.length);
                Object[] objArr4 = this.elementData;
                objArr4[objArr4.length - 1] = objArr4[0];
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, 0, 1, length + 1);
            }
            this.elementData[length] = obj;
            this.head = i4;
        } else {
            int iPositiveMod2 = positiveMod(this.head + i3);
            Object[] objArr5 = this.elementData;
            if (iPositiveMod < iPositiveMod2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, iPositiveMod + 1, iPositiveMod, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, 1, 0, iPositiveMod2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, iPositiveMod + 1, iPositiveMod, objArr6.length - 1);
            }
            this.elementData[iPositiveMod] = obj;
        }
        this.size++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.size;
        if (i < 0 || i > i2) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("index: ", i, ", size: ", i2);
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.size) {
            return addAll(collection);
        }
        registerModification();
        ensureCapacity(collection.size() + this.size);
        int iPositiveMod = positiveMod(this.head + this.size);
        int iPositiveMod2 = positiveMod(this.head + i);
        int size = collection.size();
        if (i >= ((this.size + 1) >> 1)) {
            int i3 = iPositiveMod2 + size;
            Object[] objArr = this.elementData;
            if (iPositiveMod2 < iPositiveMod) {
                int i4 = size + iPositiveMod;
                if (i4 <= objArr.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3, iPositiveMod2, iPositiveMod);
                } else if (i3 >= objArr.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3 - objArr.length, iPositiveMod2, iPositiveMod);
                } else {
                    int length = iPositiveMod - (i4 - objArr.length);
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, 0, length, iPositiveMod);
                    Object[] objArr2 = this.elementData;
                    ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i3, iPositiveMod2, length);
                }
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, size, 0, iPositiveMod);
                Object[] objArr3 = this.elementData;
                if (i3 >= objArr3.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, i3 - objArr3.length, iPositiveMod2, objArr3.length);
                } else {
                    ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, 0, objArr3.length - size, objArr3.length);
                    Object[] objArr4 = this.elementData;
                    ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, i3, iPositiveMod2, objArr4.length - size);
                }
            }
            copyCollectionElements(iPositiveMod2, collection);
            return true;
        }
        int i5 = this.head;
        int length2 = i5 - size;
        Object[] objArr5 = this.elementData;
        if (iPositiveMod2 < i5) {
            ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i5, objArr5.length);
            Object[] objArr6 = this.elementData;
            if (size >= iPositiveMod2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, objArr6.length - size, 0, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, objArr6.length - size, 0, size);
                Object[] objArr7 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr7, objArr7, 0, size, iPositiveMod2);
            }
        } else if (length2 >= 0) {
            ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i5, iPositiveMod2);
        } else {
            length2 += objArr5.length;
            int i6 = iPositiveMod2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i5, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i5, i5 + length3);
                Object[] objArr8 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr8, objArr8, 0, this.head + length3, iPositiveMod2);
            }
        }
        this.head = length2;
        copyCollectionElements(negativeMod(iPositiveMod2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        registerModification();
        ensureCapacity(this.size + 1);
        int length = this.head;
        if (length == 0) {
            Object[] objArr = this.elementData;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.head = i;
        this.elementData[i] = obj;
        this.size++;
    }

    public final void addLast(Object obj) {
        registerModification();
        ensureCapacity(this.size + 1);
        this.elementData[positiveMod(this.head + this.size)] = obj;
        this.size++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            nullifyNonEmpty(this.head, positiveMod(this.head + this.size));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void copyCollectionElements(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.elementData.length;
        while (i < length && it.hasNext()) {
            this.elementData[i] = it.next();
            i++;
        }
        int i2 = this.head;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.elementData[i3] = it.next();
        }
        this.size = collection.size() + this.size;
    }

    public final void ensureCapacity(int i) {
        if (i < 0) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Deque is too big.");
            return;
        }
        Object[] objArr = this.elementData;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == emptyElementData) {
            if (i < 10) {
                i = 10;
            }
            this.elementData = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        ArraysKt___ArraysJvmKt.copyInto(objArr, objArr2, 0, this.head, objArr.length);
        Object[] objArr3 = this.elementData;
        int length2 = objArr3.length;
        int i3 = this.head;
        ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr2, length2 - i3, 0, i3);
        this.head = 0;
        this.elementData = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.size;
        if (i >= 0 && i < i2) {
            return this.elementData[positiveMod(this.head + i)];
        }
        DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("index: ", i, ", size: ", i2);
        return null;
    }

    public final int incremented(int i) {
        this.elementData.getClass();
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iPositiveMod = positiveMod(this.head + this.size);
        int length = this.head;
        if (length < iPositiveMod) {
            while (length < iPositiveMod) {
                if (Intrinsics.areEqual(obj, this.elementData[length])) {
                    i = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iPositiveMod) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iPositiveMod; i2++) {
                    if (Intrinsics.areEqual(obj, this.elementData[i2])) {
                        length = i2 + this.elementData.length;
                        i = this.head;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(obj, this.elementData[length])) {
                i = this.head;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iPositiveMod = positiveMod(this.head + this.size);
        int i2 = this.head;
        if (i2 < iPositiveMod) {
            length = iPositiveMod - 1;
            if (i2 <= length) {
                while (!Intrinsics.areEqual(obj, this.elementData[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.head;
                return length - i;
            }
            return -1;
        }
        if (i2 > iPositiveMod) {
            while (true) {
                iPositiveMod--;
                Object[] objArr = this.elementData;
                if (-1 >= iPositiveMod) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.head;
                    if (i3 <= length) {
                        while (!Intrinsics.areEqual(obj, this.elementData[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.head;
                    }
                } else if (Intrinsics.areEqual(obj, objArr[iPositiveMod])) {
                    length = iPositiveMod + this.elementData.length;
                    i = this.head;
                    break;
                }
            }
            return length - i;
        }
        return -1;
    }

    public final int negativeMod(int i) {
        return i < 0 ? i + this.elementData.length : i;
    }

    public final void nullifyNonEmpty(int i, int i2) {
        Object[] objArr = this.elementData;
        if (i < i2) {
            objArr.getClass();
            Arrays.fill(objArr, i, i2, (Object) null);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            Object[] objArr2 = this.elementData;
            objArr2.getClass();
            Arrays.fill(objArr2, 0, i2, (Object) null);
        }
    }

    public final int positiveMod(int i) {
        Object[] objArr = this.elementData;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iPositiveMod;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iPositiveMod2 = positiveMod(this.head + this.size);
            int i = this.head;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (true) {
                    objArr = this.elementData;
                    if (i >= iPositiveMod2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.elementData[iPositiveMod] = obj;
                        iPositiveMod++;
                    }
                    i++;
                }
                objArr.getClass();
                Arrays.fill(objArr, iPositiveMod, iPositiveMod2, (Object) null);
            } else {
                int length = this.elementData.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.elementData;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.elementData[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr3 = this.elementData;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.elementData[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.size = negativeMod(iPositiveMod - this.head);
            }
        }
        return z;
    }

    public final Object removeAt(int i) {
        int i2 = this.size;
        if (i < 0 || i >= i2) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("index: ", i, ", size: ", i2);
            return null;
        }
        if (i == i2 - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        registerModification();
        int iPositiveMod = positiveMod(this.head + i);
        Object[] objArr = this.elementData;
        Object obj = objArr[iPositiveMod];
        int i3 = this.size;
        int i4 = i3 >> 1;
        int i5 = this.head;
        if (i < i4) {
            if (iPositiveMod >= i5) {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i5 + 1, i5, iPositiveMod);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, 1, 0, iPositiveMod);
                Object[] objArr2 = this.elementData;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.head;
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i6 + 1, i6, objArr2.length - 1);
            }
            Object[] objArr3 = this.elementData;
            int i7 = this.head;
            objArr3[i7] = null;
            this.head = incremented(i7);
        } else {
            int iPositiveMod2 = positiveMod((i3 - 1) + i5);
            Object[] objArr4 = this.elementData;
            if (iPositiveMod <= iPositiveMod2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, iPositiveMod, iPositiveMod + 1, iPositiveMod2 + 1);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, iPositiveMod, iPositiveMod + 1, objArr4.length);
                Object[] objArr5 = this.elementData;
                objArr5[objArr5.length - 1] = objArr5[0];
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, 0, 1, iPositiveMod2 + 1);
            }
            this.elementData[iPositiveMod2] = null;
        }
        this.size--;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.elementData;
        int i = this.head;
        Object obj = objArr[i];
        objArr[i] = null;
        this.head = incremented(i);
        this.size--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int iPositiveMod = positiveMod((size() - 1) + this.head);
        Object[] objArr = this.elementData;
        Object obj = objArr[iPositiveMod];
        objArr[iPositiveMod] = null;
        this.size--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        int i3 = this.size;
        if (i < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
        if (i > i2) {
            throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
        }
        int i4 = i2 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == i3) {
            clear();
            return;
        }
        if (i4 == 1) {
            removeAt(i);
            return;
        }
        registerModification();
        int i5 = this.size - i2;
        int i6 = this.head;
        if (i < i5) {
            int iPositiveMod = positiveMod((i - 1) + i6);
            int iPositiveMod2 = positiveMod(this.head + (i2 - 1));
            while (i > 0) {
                int i7 = iPositiveMod + 1;
                int iMin = Math.min(i, Math.min(i7, iPositiveMod2 + 1));
                Object[] objArr = this.elementData;
                int i8 = iPositiveMod2 - iMin;
                int i9 = iPositiveMod - iMin;
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i8 + 1, i9 + 1, i7);
                iPositiveMod = negativeMod(i9);
                iPositiveMod2 = negativeMod(i8);
                i -= iMin;
            }
            int iPositiveMod3 = positiveMod(this.head + i4);
            nullifyNonEmpty(this.head, iPositiveMod3);
            this.head = iPositiveMod3;
        } else {
            int iPositiveMod4 = positiveMod(i6 + i2);
            int iPositiveMod5 = positiveMod(this.head + i);
            int i10 = this.size;
            while (true) {
                i10 -= i2;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.elementData;
                i2 = Math.min(i10, Math.min(objArr2.length - iPositiveMod4, objArr2.length - iPositiveMod5));
                Object[] objArr3 = this.elementData;
                int i11 = iPositiveMod4 + i2;
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, iPositiveMod5, iPositiveMod4, i11);
                iPositiveMod4 = positiveMod(i11);
                iPositiveMod5 = positiveMod(iPositiveMod5 + i2);
            }
            int iPositiveMod6 = positiveMod(this.head + this.size);
            nullifyNonEmpty(negativeMod(iPositiveMod6 - i4), iPositiveMod6);
        }
        this.size -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iPositiveMod;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iPositiveMod2 = positiveMod(this.head + this.size);
            int i = this.head;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (true) {
                    objArr = this.elementData;
                    if (i >= iPositiveMod2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.elementData[iPositiveMod] = obj;
                        iPositiveMod++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                objArr.getClass();
                Arrays.fill(objArr, iPositiveMod, iPositiveMod2, (Object) null);
            } else {
                int length = this.elementData.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.elementData;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.elementData[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr3 = this.elementData;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.elementData[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.size = negativeMod(iPositiveMod - this.head);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.size;
        if (i < 0 || i >= i2) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("index: ", i, ", size: ", i2);
            return null;
        }
        int iPositiveMod = positiveMod(this.head + i);
        Object[] objArr = this.elementData;
        Object obj2 = objArr[iPositiveMod];
        objArr[iPositiveMod] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.size;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iPositiveMod = positiveMod(this.head + this.size);
        int i2 = this.head;
        if (i2 < iPositiveMod) {
            ArraysKt___ArraysJvmKt.copyInto$default(this.elementData, objArr, i2, iPositiveMod, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr, 0, this.head, objArr2.length);
            Object[] objArr3 = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr, objArr3.length - this.head, 0, iPositiveMod);
        }
        int i3 = this.size;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.size]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        registerModification();
        ensureCapacity(collection.size() + this.size);
        copyCollectionElements(positiveMod(this.head + this.size), collection);
        return true;
    }
}
