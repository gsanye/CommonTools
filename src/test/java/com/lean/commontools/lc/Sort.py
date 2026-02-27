bubbling(arr,i,j){
    if arr[i]>arr[j]:
        swap(arr,i,j)
}
insertSort(arr){
    int n = arr.len
    # 所有未排序区间元素依次插入到有序区间
    for i = 0 to n-1
        # 未排序区间的开始位置：i+1
        j = i + 1
        currentValue = arr[j]
        for j to 1
            # 比较找到未排序元素应该再已排序区间的位置
            if currentValue < arr[j-1]:
                # 将大于当前元素的有序区间数组向后移动一位，为元素插入腾出位置
                arr[j] = arr[j-1]
            else :
                # 当前元素已经找到合适位置，将元素插入，此轮插入结束
                arr[j] = currentValue
                break
}
selectionSort(arr){
    int n = arr.len
    # 所有未排序区间元素依次插入到有序区间
    for i = 0 to n-1
        # 未排序区间的开始位置：i
        j = i
        minValue = arr[j]
        minIndex = j
        for j to n
            # 比较寻找未排序元素中最小的元素
            if currentValue > arr[j]:
                # 记录最小元素和位置
                minIndex = j
                minValue = arr[j]
        # 将最小元素放置到对饮位置
        swap(arr,i,minIndex)
}

MergeSort(arr[], l,  r)
    If l > r
        # 已经无需再分，直接返回
        return

    # 如果还需要分
    1. Find the middle point to divide the array into two halves:
    # 寻找将数组分为两半的中点
    middle m = l+ (r-l)/2
    2. Call mergeSort for first half:
    # 递归调用排序第一部分
    Call mergeSort(arr, l, m)
    3. Call mergeSort for second half:
    # 递归调用排序第二部分
    Call mergeSort(arr, m+1, r)
    4. Merge the two halves sorted in step 2 and 3:
    # 合并在2，3步骤已经排序的两部分
    Call merge(arr, l, m, r)
merge(arr,l,mid,r)
    # 临时数组
    tmp = new arr[0,r-l]
    # 指针变量
    i = l j = mid + 1 k = 0
    # 比较并放入临时数组
    while i <= mid and j <= r :
        if arr[i] <= arr[j] :
            tmp[k++] = arr[i++]
        else :
            tmp[k++] = arr[j++]
    # 寻找未结束的数组，继续复制到临时数组
    while i <= mid :
        tmp[k++] = arr[i++]
    while j <= r :
        tmp[k++] = arr[j++]
     # tmp数组复制到原数组
    i=0
    while i <= r-l :
        arr[l+i] = tmp[i++]