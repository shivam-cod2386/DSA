class CountFreq:
    def hash(self):
        arr = [4, 5, 1, 2, 1, 4, 5]

        dict = {}
        for num in arr:
            dict[num] = dict.get(num, 0) + 1

        for num in arr:
            if dict[num] == 1:
                print(num)
                break

obj = CountFreq()
obj.hash()