class  MergeSort:
    
    def mergeSort(self, arr, low=None, high=None):
        if low is None:
            low = 0
        if high is None:
            high = len(arr) - 1
        if low >= high:
            return
        mid  = (low + high)//2
        self.mergeSort(arr, low, mid)
        self.mergeSort(arr, mid+1, high)
        self.merge(arr, low, mid, high)

    def merge(self, arr, low, mid, high):
        temp = []
        left =  low
        right = mid +1
        while(left <= mid and right <= high):
            if arr[left]<=arr[right]:
                temp.append(arr[left])
                left+=1
            else:
                temp.append(arr[right])
                right+=1

        temp.extend(arr[left:mid + 1])
        temp.extend(arr[right:high + 1])

        for i in range(low, high + 1):
            arr[i] = temp[i-low]
        return arr
arr = []
print("Enter the length of array: ")
n = int(input())
print(f"Enter {n} elements in the  array: ")
for i in range(0, n):
    arr.append(int(input()))
obj = MergeSort()
obj.mergeSort(arr)
print(arr)

