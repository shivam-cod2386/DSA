class CharArrayHashing:
    def hash(self):
        print("Enter a String: ")
        s = input()
        char_arr = [0]*26
        for chr in s:
            i = ord(chr) - ord('a')
            char_arr[i] += 1

        print(char_arr)

obj = CharArrayHashing()
obj.hash()

        