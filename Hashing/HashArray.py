#जब numbers की range छोटी और fixed हो, तब frequency array बहुत अच्छा approach है।

class HashArray:
    def hash(self):
        print("Enter array size: ")
        n = int(input())
        arr = []
        print(f"  Enter {n} elements in the array: ")
        for i in range(n):
            arr.append(int(input()))
        hash_arr = [0]*n
        for i in arr:
            hash_arr[i] += 1

        print(hash_arr)

obj = HashArray()
obj.hash()