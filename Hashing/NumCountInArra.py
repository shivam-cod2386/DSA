class NumCountInArray:
    def hash(self):
        arr = []
        print("Enter array size: ")
        n = int(input())
        print(f"Enter {5} elements in the array: ")
        freq = {}
        for i in range(n):
            arr.append(int(input()))
        # for i in arr:
        #     if i in freq:
        #         freq[i] += 1

        #     else:
        #         freq[i] = 1
        for i in arr:
            freq[i] = freq.get(i,0) +  1

        print(freq)

obj = NumCountInArray()
obj.hash() 