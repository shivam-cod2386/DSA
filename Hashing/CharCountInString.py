class CharCountInStr:
    def hash(self):
        print("Enter the string: ")
        s = input()
        freq  = {}
        for ch in s:
            
            freq[ch] = freq.get(ch, 0) + 1

        print(freq)

obj = CharCountInStr()
obj.hash()
           
            
